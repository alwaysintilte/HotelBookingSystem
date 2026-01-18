package com.example.HotelBookingSystem;

import com.example.HotelBookingSystem.Models.*;
import com.example.HotelBookingSystem.Notifications.EmailNotification;
import com.example.HotelBookingSystem.Notifications.NotificationManager;
import com.example.HotelBookingSystem.Notifications.NotificationType;
import com.example.HotelBookingSystem.Notifications.SMSNotification;
import com.example.HotelBookingSystem.Services.HotelManager;
import com.example.HotelBookingSystem.Strategies.RegularPriceStrategy;
import com.example.HotelBookingSystem.Strategies.SeasonalPriceStrategy;
import com.example.HotelBookingSystem.Strategies.WeekendPriceStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class HotelBookingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelBookingSystemApplication.class, args);
		/*System.out.println("=== СИСТЕМА БРОНИРОВАНИЯ ОТЕЛЯ ===\n");

		// Инициализация менеджера уведомлений
		NotificationManager notificationManager = new NotificationManager();
		notificationManager.addNotification(new EmailNotification());
		notificationManager.addNotification(new SMSNotification());

		// Инициализация менеджера отеля
		HotelManager hotelManager = new HotelManager(notificationManager);

		// Запуск тестов
		runTests(hotelManager, notificationManager);

		System.out.println("\n=== ТЕСТИРОВАНИЕ ЗАВЕРШЕНО ===");*/
	}
	public static void runTests(HotelManager hotelManager, NotificationManager notificationManager) {
		/*test1_BasicRoomOperations(hotelManager);
		test2_PriceStrategies();
		test3_NotificationSystem(notificationManager);
		test4_BookingSystem(hotelManager);
		test5_HotelStatistics(hotelManager);*/
	}
	public static void test1_BasicRoomOperations(HotelManager hotelManager) {
		System.out.println("--- ТЕСТ 1: Базовые операции с номерами ---");

		try {
			// Создание номеров разных типов
			StandardRoom standardRoom = new StandardRoom("101");
			DeluxeRoom deluxeRoom = new DeluxeRoom("201");
			Suite suiteRoom = new Suite("301");

			System.out.println("Создан номер: " + standardRoom.getDescription());
			System.out.println("Создан номер: " + deluxeRoom.getDescription());
			System.out.println("Создан номер: " + suiteRoom.getDescription());

			// Добавление номеров в отель
			hotelManager.addRoom(standardRoom);
			hotelManager.addRoom(deluxeRoom);
			hotelManager.addRoom(suiteRoom);

			System.out.println("✅ Базовые операции с номерами выполнены успешно");
		} catch (Exception ex) {
			System.out.println("❌ Ошибка: " + ex.getMessage());
		}
	}
	public static void test2_PriceStrategies() {
		System.out.println("\n--- ТЕСТ 2: Стратегии ценообразования ---");

		try {
			double basePrice = 3000.0;
			int days = 3;
			Date checkInDate = new Date(); // Используем текущую дату

			RegularPriceStrategy regularStrategy = new RegularPriceStrategy();
			WeekendPriceStrategy weekendStrategy = new WeekendPriceStrategy();
			SeasonalPriceStrategy seasonalStrategy = new SeasonalPriceStrategy();

			System.out.println("Базовая цена: " + basePrice + " руб./ночь");
			System.out.println("Период: " + days + " ночей");
			System.out.println("Заезд: " + checkInDate);

            System.out.println("Обычный тариф: " + regularStrategy.calculatePrice(basePrice, days, checkInDate) + " руб.");
            System.out.println("Выходной тариф: " + weekendStrategy.calculatePrice(basePrice, days, checkInDate) + " руб.");
            System.out.println("Сезонный тариф: " + seasonalStrategy.calculatePrice(basePrice, days, checkInDate) + " руб.");

			System.out.println("✅ Методы calculatePrice в стратегиях успешно реализованы");
		} catch (Exception ex) {
			System.out.println("❌ Ошибка: " + ex.getMessage());
		}
	}

	public static void test3_NotificationSystem(NotificationManager notificationManager) {
		System.out.println("\n--- ТЕСТ 3: Система уведомлений ---");

		try {
			String testMessage = "Тестовое уведомление от системы бронирования";
			Recipient recipient = new Recipient("Ilya", "pozdnykov_dm_23@mf.grsu.by", "375298861055", List.of(NotificationType.Email, NotificationType.SMS));
			System.out.println("Отправка тестовых уведомлений...");
			notificationManager.broadcastToRecipient(testMessage, recipient);

			System.out.println("✅ Система уведомлений работает");
		} catch (Exception ex) {
			System.out.println("❌ Ошибка: " + ex.getMessage());
		}
	}

	public static void test4_BookingSystem(HotelManager hotelManager) {
		System.out.println("\n--- ТЕСТ 4: Система бронирования ---");

		try {
			Date checkIn = new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000L);
			Date checkOut = new Date(System.currentTimeMillis() + 10 * 24 * 60 * 60 * 1000L);

			List<IRoom> availableRooms = hotelManager.findAvailableRooms();
			System.out.println("Найдено доступных номеров: " + availableRooms.size());
			Recipient recipient = new Recipient("Ilya", "pozdnykov_dm_23@mf.grsu.by", "375298861055", List.of(NotificationType.Email, NotificationType.SMS));
			if (availableRooms.size() > 0) {
                Booking booking = hotelManager.createBooking(
                    availableRooms.get(0).getRoomNumber(),
					recipient,
                    checkIn,
                    checkOut,
                    new RegularPriceStrategy()
                );

                System.out.println("Создано бронирование #" + booking.getId());
                System.out.println("Гость: " + booking.getRecipient().getName());
                System.out.println("Стоимость: " + booking.getTotalPrice() + " руб.");

                booking.confirm();

				System.out.println("✅ Система бронирования работает");
			}
		} catch (Exception ex) {
			System.out.println("❌ Ошибка: " + ex.getMessage());
		}
	}

	public static void test5_HotelStatistics(HotelManager hotelManager) {
		System.out.println("\n--- ТЕСТ 5: Статистика отеля ---");
		try {
            hotelManager.showHotelStatus();
            Map<RoomType, Integer> statistics = hotelManager.getRoomStatistics();
            System.out.println("\nСтатистика по типам номеров:");
            for (Map.Entry<RoomType, Integer> stat : statistics.entrySet()) {
                System.out.println("  " + stat.getKey() + ": " + stat.getValue() + " номеров");
            }
			System.out.println("✅ Методы статистики в HotelManager работают");
		} catch (Exception ex) {
			System.out.println("❌ Ошибка: " + ex.getMessage());
		}
	}
}
