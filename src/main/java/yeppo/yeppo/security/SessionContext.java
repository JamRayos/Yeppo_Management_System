package yeppo.yeppo.security;

import yeppo.yeppo.domain.Permission;
import yeppo.yeppo.domain.User;
import java.time.LocalDateTime;
import java.util.Map;

public record SessionContext (
        User user,
        Map<String, Permission> permissions,
        LocalDateTime expireAt
) {
    public SessionContext {
        permissions = Map.copyOf(permissions);
    }

    public boolean isExpired(LocalDateTime now) {
        return now.isAfter(expireAt);
    }
}