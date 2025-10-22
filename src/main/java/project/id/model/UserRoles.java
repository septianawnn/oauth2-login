package project.id.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import project.id.dto.UserRolesDto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@IdClass(UserRolesDto.class)
@Entity(name = "auth_user_roles")
public class UserRoles {
    @Id
    @Column(name = "user_id")
    private String userId;

    @Id
    @Column(name = "role_id")
    private String roleId;
}
