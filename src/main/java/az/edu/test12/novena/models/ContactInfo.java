package az.edu.test12.novena.models;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "contactinfos")
public class ContactInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;    // Ünvan
    private String phone;      // Telefon
    private String email;      // Email
    private String workHours;  // İş saatları
    private String mapUrl;     // Google Maps linki
}