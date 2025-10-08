package com.dp.vstore_cartservice.security;

import java.io.Serializable;

public record UserPrincipal(String id, String email) implements Serializable {
}
