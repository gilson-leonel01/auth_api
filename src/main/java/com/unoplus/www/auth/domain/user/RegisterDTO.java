package com.unoplus.www.auth.domain.user;

public record RegisterDTO(String login, String password, UserRole role) {
}
