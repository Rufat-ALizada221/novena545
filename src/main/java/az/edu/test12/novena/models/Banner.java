package az.edu.test12.novena.models;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "banners")
public class Banner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;       // Başlıq
    private String subtitle;    // Alt başlıq
    @Column(length = 2000)
    private String description; // Daha uzun mətni saxlayır
    private String imageUrl;    // Şəkil linki və ya fayl yolu
    private String buttonText;  // Button mətni
    private String buttonLink;  // Button linki
}
