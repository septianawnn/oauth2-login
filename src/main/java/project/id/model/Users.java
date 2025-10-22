package project.id.model;

import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * @author pi
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "auth_m_users")
@Entity
public class Users extends AuditEntity{
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Id
    private String id;

    @NotBlank(message = "Username is required")
    private String username;

    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Column(name = "is_delete")
    private Boolean isDeleted = false;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @ToString.Exclude // biar ga infinite loop
    @EqualsAndHashCode.Exclude
    @ManyToMany(cascade = {CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(name = "auth_user_roles",
            uniqueConstraints = {
                    @UniqueConstraint(name = "uk_auth_user_roles", columnNames = {"user_id", "role_id"})
            },
            joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
    private List<Roles> roles = new ArrayList<>();
}
