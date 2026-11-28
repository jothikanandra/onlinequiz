
package com.eexample.onlinequiz.dto;

import com.eexample.onlinequiz.entity.UserRole;

public record UserResponseDTO(

    Long id,
    String name,
    String email,
    UserRole role

) {
}
