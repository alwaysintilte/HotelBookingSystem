let addedRooms = [];

function showSection(sectionName) {
    document.querySelectorAll('.section').forEach(section => {
        section.classList.remove('active');
    });
    document.getElementById(`${sectionName}-section`).classList.add('active');

    if (sectionName === 'rooms') {
        loadRooms();
    } else if (sectionName === 'statistics') {
        loadStatistics();
    }
}

async function addRoom() {
    const roomNumber = document.getElementById('roomNumber').value.trim();
    const roomType = document.getElementById('roomType').value;

    if (!roomNumber) {
        return;
    }

    // Проверяем есть ли уже комната с таким номером
    const existingRoom = addedRooms.find(room => room.roomNumber === roomNumber);
    if (existingRoom) {
        return; // Не добавляем если уже есть
    }

    try {
        await fetch(`http://localhost:8080/admin/addroom?roomNumber=${roomNumber}&roomType=${roomType}`, {
            method: 'POST'
        });
        document.getElementById('roomNumber').value = '';
        loadRooms(); // Перезагружаем список после добавления
    } catch (error) {
        // Ошибки не показываем
    }
}

async function loadRooms() {
    try {
        const response = await fetch(`http://localhost:8080/hotel/rooms`);
        addedRooms = await response.json();
        displayRoomsTable();
    } catch (error) {
        // Ошибки не показываем
    }
}

async function loadStatistics() {
    try {
        const response = await fetch(`http://localhost:8080/admin/statistics`);
        const stats = await response.json();
        displayStatistics(stats);
    } catch (error) {
        // Ошибки не показываем
    }
}

function displayRoomsTable() {
    const tbody = document.getElementById('rooms-table-body');

    if (!addedRooms || addedRooms.length === 0) {
        tbody.innerHTML = '<tr><td colspan="5" style="text-align: center;">Нет номеров</td></tr>';
        return;
    }

    tbody.innerHTML = addedRooms.map(room => `
        <tr>
            <td>${room.roomNumber}</td>
            <td>${room.type}</td>
            <td>${room.basePrice} руб.</td>
            <td>${room.capacity}</td>
            <td>${room.available ? 'Свободен' : 'Занят'}</td>
        </tr>
    `).join('');
}

function displayStatistics(stats) {
    document.getElementById('total-rooms').textContent = stats.totalRooms || 0;
    document.getElementById('available-rooms').textContent = stats.availableRooms || 0;
    document.getElementById('occupied-rooms').textContent = stats.occupiedRooms || 0;

    const typeStatsDiv = document.getElementById('type-stats');

    if (!stats.typeStats || Object.keys(stats.typeStats).length === 0) {
        typeStatsDiv.innerHTML = '<div class="type-stat-item"><span>Нет данных</span></div>';
    } else {
        typeStatsDiv.innerHTML = Object.entries(stats.typeStats).map(([type, count]) => `
            <div class="type-stat-item">
                <span>${type}</span>
                <strong>${count} номеров</strong>
            </div>
        `).join('');
    }
}

// Инициализация
document.addEventListener('DOMContentLoaded', function() {
    loadRooms();
});