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
@Table(name = "auth_m_roles")
@Entity
public class Roles extends AuditEntity{
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Id
    private String id;

    @Column(name = "description")
    private String descr;

    @NotBlank(message = "Role Name is required")
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "is_delete", columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean isDeleted = false;

    @ToString.Exclude // biar ga infinite loop
    @EqualsAndHashCode.Exclude
    @ManyToMany(cascade = {CascadeType.MERGE})
    @JoinTable(name = "auth_user_roles",
            uniqueConstraints = {
                    @UniqueConstraint(name = "uk_auth_user_roles", columnNames = {"user_id", "role_id"})
            },
            joinColumns = @JoinColumn(name = "role_id"), inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<Users> users = new ArrayList<>();
}
