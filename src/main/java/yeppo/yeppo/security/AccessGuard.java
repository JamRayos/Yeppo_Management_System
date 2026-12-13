package yeppo.yeppo.security;

import yeppo.yeppo.domain.Permission;
import java.time.LocalDateTime;

public final class AccessGuard {

    public enum Action {CREATE, VIEW, EDIT, APPROVE}

    private AccessGuard() {}

    public static boolean authorized (SessionContext session, String moduleName, Action action) {
        if (session == null || session.user() == null || !session.user().isActive()) {
            return false;
        }
        if (session.isExpired(LocalDateTime.now())) {
            return false;
        }
        Permission perm = session.permissions().get(moduleName);
        if(perm == null){
            return false;
        }
        return switch (action) {
            case CREATE -> perm.canCreate();
            case VIEW -> perm.canView();
            case EDIT -> perm.canEdit();
            case APPROVE -> perm.canApprove();
        };
    }
}
