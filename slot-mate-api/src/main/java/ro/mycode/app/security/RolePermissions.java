package ro.mycode.app.security;

import ro.mycode.app.user.model.Role;

import java.util.*;

public class RolePermissions {
    private static final Map<Role, Set<Permission>> PERMISSIONS_BY_ROLE;

    static {
        Map<Role, Set<Permission>> map = new EnumMap<>(Role.class);
        map.put(Role.CLIENT, Collections.emptySet());
        map.put(Role.PROVIDER, Collections.emptySet());
        map.put(Role.AGENT, Collections.emptySet());
        map.put(Role.ADMIN, EnumSet.of(Permission.CATEGORY_MANAGE));
        PERMISSIONS_BY_ROLE = Collections.unmodifiableMap(map);
    }

    private RolePermissions() {
    }

    public static Set<Permission> getPermissions(Role role) {
        return PERMISSIONS_BY_ROLE.getOrDefault(role, Collections.emptySet());
    }

    public static List<String> getPermissionNames(Role role) {
        return getPermissions(role).stream()
                .map(Enum::name)
                .toList();
    }
}

