package project.id.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRolesDto implements Serializable {
    private String userId;
    private String roleId;
}
