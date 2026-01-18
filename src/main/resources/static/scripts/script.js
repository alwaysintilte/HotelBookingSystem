let currentBookingData = null;
let stompClient = null;
let currentSessionId = null;
let isWebSocketConnected = false;

document.addEventListener('DOMContentLoaded', function() {
    setupDefaultDates();
    showAllRooms();
});

function setupDefaultDates() {
    const today = new Date().toISOString().split('T')[0];
    const tomorrow = new Date();
    tomorrow.setDate(tomorrow.getDate() + 1);
    const dayAfterTomorrow = new Date();
    dayAfterTomorrow.setDate(dayAfterTomorrow.getDate() + 2);

    document.getElementById('checkIn').min = today;
    document.getElementById('checkOut').min = today;

    document.getElementById('checkIn').value = tomorrow.toISOString().split('T')[0];
    document.getElementById('checkOut').value = dayAfterTomorrow.toISOString().split('T')[0];
}

function connectWebSocket() {
    if (isWebSocketConnected) return;

    const socket = new SockJS('http://localhost:8080/ws');
    stompClient = Stomp.over(socket);

    stompClient.connect({}, function(frame) {
        console.log('WebSocket подключен: ' + frame);
        isWebSocketConnected = true;

        stompClient.subscribe('/frontend/notifications-' + currentSessionId, function(message) {
            const notificationData = message.body;
            showPushNotification(notificationData);
        });

        console.log('Подписан на канал: /frontend/notifications-' + currentSessionId);

    }, function(error) {
        console.error('Ошибка WebSocket:', error);
        isWebSocketConnected = false;
        setTimeout(connectWebSocket, 5000);
    });
}

function showPushNotification(message) {
    console.log('Получено push уведомление:', message);

    const notification = document.createElement('div');
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        background: #3498db;
        color: white;
        padding: 15px 20px;
        border-radius: 5px;
        box-shadow: 0 4px 8px rgba(0,0,0,0.2);
        z-index: 1001;
        max-width: 300px;
        animation: slideIn 0.3s ease;
    `;
    notification.innerHTML = `
        <strong>Уведомление</strong>
        <p style="margin: 5px 0 0 0;">${message}</p>
    `;
    document.body.appendChild(notification);
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => {
            if (notification.parentNode) {
                notification.parentNode.removeChild(notification);
            }
        }, 300);
    }, 5000);
}

function showSection(sectionName) {
    document.querySelectorAll('.section').forEach(section => {
        section.classList.remove('active');
    });
    document.getElementById(`${sectionName}-section`).classList.add('active');

    if (sectionName === 'search') {
        showAllRooms();
    } else if (sectionName === 'bookings') {
        loadBookings();
    }
}

async function showAllRooms() {
    try {
        const response = await fetch('http://localhost:8080/hotel/rooms');
        if (!response.ok) {
            throw new Error(`Ошибка загрузки: ${response.status}`);
        }
        const rooms = await response.json();
        displayRooms(rooms);
    } catch (error) {
        console.error('Ошибка загрузки всех номеров:', error);
        alert('Ошибка загрузки номеров: ' + error.message);
    }
}

async function showAvailableRooms() {
    try {
        const response = await fetch('http://localhost:8080/hotel/rooms/available');
        if (!response.ok) {
            throw new Error(`Ошибка загрузки: ${response.status}`);
        }
        const rooms = await response.json();
        displayRooms(rooms);
    } catch (error) {
        console.error('Ошибка загрузки свободных номеров:', error);
        alert('Ошибка загрузки свободных номеров: ' + error.message);
    }
}

async function searchRooms() {
    const ifAvailable = document.getElementById('ifAvailable').checked;
    const type = document.getElementById('search-roomType').value;
    const minPrice = document.getElementById('search-minPrice').value;
    const maxPrice = document.getElementById('search-maxPrice').value;
    const capacity = document.getElementById('search-capacity').value;

    try {
        const params = new URLSearchParams({
            ifAvailable: ifAvailable.toString()
        });

        // Только если есть значение - добавляем параметр
        if (type) {
            params.append('type', type);
        }
        if (minPrice) {
            params.append('minPrice', minPrice);
        }
        if (maxPrice) {
            params.append('maxPrice', maxPrice);
        }
        if (capacity) {
            params.append('minCapacity', capacity);
        }

        console.log('Поиск с параметрами:', params.toString());

        const response = await fetch(`http://localhost:8080/hotel/rooms/search?${params}`);

        if (!response.ok) {
            throw new Error(`Ошибка сервера: ${response.status}`);
        }

        const rooms = await response.json();
        console.log('Найдено номеров:', rooms.length);
        displayRooms(rooms);

    } catch (error) {
        console.error('Ошибка поиска:', error);
        alert('Ошибка при поиске номеров: ' + error.message);
    }
}

function displayRooms(rooms) {
    const resultsDiv = document.getElementById('search-results');

    if (!rooms || rooms.length === 0) {
        resultsDiv.innerHTML = '<div class="no-data">Нет номеров по заданным критериям</div>';
        return;
    }

    resultsDiv.innerHTML = rooms.map(room => `
        <div class="room-card">
            <div class="room-info">
                <h3>Номер ${room.roomNumber} - ${room.type}</h3>
                <p>${room.description}</p>
                <p>Вместимость: до ${room.capacity} гостей</p>
                <div class="room-price">${room.basePrice} руб./ночь</div>
                <span class="room-status ${room.available ? 'status-available' : 'status-booked'}">
                    ${room.available ? 'Свободен' : 'Занят'}
                </span>
            </div>
            ${room.available ? `
                <button class="book-btn" onclick="fillBookingForm('${room.roomNumber}')">
                    Забронировать
                </button>
            ` : '<button class="book-btn" disabled>Занят</button>'}
        </div>
    `).join('');
}

function fillBookingForm(roomNumber) {
    document.getElementById('roomNumber').value = roomNumber;
    showSection('booking');
}

async function createBooking() {
    const form = document.getElementById('booking-form');
    if (!form.checkValidity()) {
        form.reportValidity();
        return;
    }

    const name = document.getElementById('name').value;
    const phone = document.getElementById('phone').value;

    currentSessionId = name.trim().toLowerCase().replace(" ", "_") + phone.trim().toLowerCase();
    connectWebSocket();

    const bookingData = {
        roomNumber: document.getElementById('roomNumber').value,
        checkIn: document.getElementById('checkIn').value,
        checkOut: document.getElementById('checkOut').value,
        priceStrategy: document.getElementById('priceStrategy').value,
        name: name,
        email: document.getElementById('email').value,
        phone: phone,
        notifications: Array.from(document.querySelectorAll('input[name="notifications"]:checked'))
            .map(cb => cb.value),
        sessionId: currentSessionId
    };

    try {
        console.log('Отправка бронирования с sessionId:', currentSessionId);

        const response = await fetch('http://localhost:8080/user/createbooking', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(bookingData)
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(`HTTP error! status: ${response.status}, details: ${errorText}`);
        }

        const data = await response.json();
        currentBookingData = data;

        if (currentBookingData) {
            showConfirmationModal(currentBookingData);
        }

    } catch (error) {
        console.error('Ошибка создания брони:', error);
        alert('Ошибка создания брони: ' + error.message);
    }
}

async function confirmBooking() {
    if (!currentBookingData) return;

    try {
        currentBookingData.sessionId = currentSessionId;

        console.log('Подтверждение брони с sessionId:', currentSessionId);

        const response = await fetch('http://localhost:8080/user/confirmbooking', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(currentBookingData)
        });

        if (response.ok) {
            closeConfirmationModal();

            currentBookingData = null;
            document.getElementById('booking-form').reset();
            setupDefaultDates();

            alert('Бронь успешно подтверждена!');
            showSection('bookings');

        } else {
            throw new Error('Ошибка подтверждения брони');
        }

    } catch (error) {
        console.error('Ошибка подтверждения брони:', error);
        alert('Ошибка подтверждения: ' + error.message);
    }
}

function cancelBooking() {
    closeConfirmationModal();
    currentBookingData = null;
}

function showConfirmationModal(bookingData) {
    const modal = document.getElementById('confirmation-modal');
    const details = document.getElementById('booking-details');

    details.innerHTML = `
        <p><strong>Номер:</strong> ${bookingData.roomNumber}</p>
        <p><strong>Даты:</strong> ${bookingData.checkIn} - ${bookingData.checkOut}</p>
        <p><strong>Гость:</strong> ${bookingData.name}</p>
        <p><strong>Email:</strong> ${bookingData.email}</p>
        <p><strong>Телефон:</strong> ${bookingData.phone}</p>
        <p><strong>Уведомления:</strong> ${bookingData.notifications.join(', ')}</p>
        <p><strong>Стратегия цены:</strong> ${bookingData.priceStrategy}</p>
        <p><strong>Стоимость:</strong> ${bookingData.totalPrice} руб.</p>
    `;

    modal.style.display = 'flex';
}

function closeConfirmationModal() {
    const modal = document.getElementById('confirmation-modal');
    modal.style.display = 'none';
}

async function loadBookings() {
    try {
        const response = await fetch('http://localhost:8080/user/bookings');

        if (!response.ok) {
            throw new Error(`Ошибка загрузки: ${response.status}`);
        }

        const bookings = await response.json();
        console.log('Загружено бронирований:', bookings);
        displayBookings(bookings);
    } catch (error) {
        console.error('Ошибка загрузки бронирований:', error);
        alert('Ошибка загрузки бронирований: ' + error.message);
    }
}

function displayBookings(bookings) {
    const listDiv = document.getElementById('bookings-list');

    if (!bookings || bookings.length === 0) {
        listDiv.innerHTML = '<div class="no-data">У вас нет активных бронирований</div>';
        return;
    }

    listDiv.innerHTML = bookings.map(booking => {
        const roomNumber = booking.roomNumber || 'Неизвестно';
        const roomType = booking.roomType || 'Неизвестно';
        const guestName = booking.name || 'Неизвестно';
        const totalPrice = booking.totalPrice || 'N/A';
        const checkIn = booking.checkIn ? formatDate(booking.checkIn) : 'Неизвестно';
        const checkOut = booking.checkOut ? formatDate(booking.checkOut) : 'Неизвестно';
        const bookingId = booking.id || '';

        return `
        <div class="booking-item">
            <div class="booking-header">
                <span class="booking-id">Бронь #${bookingId.substring(0, 8)}...</span>
                <span class="booking-status status-confirmed">Подтверждена</span>
            </div>
            <div class="booking-details-grid">
                <div>
                    <strong>Номер:</strong> ${roomNumber}<br>
                    <strong>Тип:</strong> ${roomType}
                </div>
                <div>
                    <strong>Заезд:</strong> ${checkIn}<br>
                    <strong>Выезд:</strong> ${checkOut}
                </div>
                <div>
                    <strong>Стоимость:</strong> ${totalPrice} руб.<br>
                    <strong>Гость:</strong> ${guestName}
                </div>
            </div>
            <button class="cancel-booking-btn" onclick="cancelExistingBooking('${bookingId}')">
                Отменить бронь
            </button>
        </div>
        `;
    }).join('');
}

async function cancelExistingBooking(bookingId) {
    if (!confirm('Вы уверены, что хотите отменить бронирование?')) {
        return;
    }

    try {
        const response = await fetch(`http://localhost:8080/user/cancelbooking?id=${bookingId}`, {
            method: 'GET'
        });

        if (response.ok) {
            alert('Бронь успешно отменена');
            loadBookings();
        } else {
            throw new Error('Ошибка отмены брони');
        }

    } catch (error) {
        console.error('Ошибка отмены брони:', error);
        alert('Ошибка отмены: ' + error.message);
    }
}

function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString('ru-RU');
}