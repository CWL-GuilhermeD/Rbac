package br.com.gdev.Rbac.dto.user;

import java.time.LocalDateTime;
import java.util.UUID;


public record UserResponsePublicDTO(UUID id, String userName, String email, LocalDateTime createdAt) {

}
