package yeppo.yeppo.domain;

public record Permission(
        String moduleName,
        boolean canCreate,
        boolean canView,
        boolean canEdit,
        boolean canApprove
) {}

