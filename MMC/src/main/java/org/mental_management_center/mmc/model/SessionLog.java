package org.mental_management_center.mmc.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "session_logs")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionLog {

    // Унікальний ідентифікатор сесії (UUID для безпеки, щоб ніхто не підібрав посилання)
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // ЗВ'ЯЗОК З КЛІЄНТОМ (Використовуємо твій існуючий клас User)
    // FetchType.LAZY - економить пам'ять сервера при масштабуванні
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    // ЗВ'ЯЗОК З ПСИХОЛОГОМ (Також використовуємо клас User)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "therapist_id", nullable = false)
    private User therapist;

    // ЧАС СТВОРЕННЯ (Hibernate сам запише точний час)
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // НОТАТКИ (TEXT дозволяє зберігати великі об'єми тексту. База даних сама їх стисне)
    @Column(columnDefinition = "TEXT")
    private String notes;

    // ТИП СЕСІЇ (Індивідуальна чи Групова)
    // ORDINAL означає, що в базу запишеться цифра (0, 1 або 2) для максимальної економії місця
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "session_type", nullable = false)
    private SessionType sessionType;
}