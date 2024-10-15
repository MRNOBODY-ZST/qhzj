package cn.edu.shmtu.qhzj.aspect;

import cn.edu.shmtu.qhzj.annotation.Permission;
import cn.edu.shmtu.qhzj.enumerate.Role;
import cn.edu.shmtu.qhzj.utils.ThreadUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.nio.file.AccessDeniedException;
import java.util.Arrays;
import java.util.Map;

@Aspect
public class PermissionAspect {

    @Around("@annotation(permission)")
    public Object checkPermission(ProceedingJoinPoint joinPoint, Permission permission) throws Throwable {
        Map<String, Object> claims = ThreadUtils.get();
        String userRoleString = (String) claims.get("role");

        if (userRoleString == null) {
            throw new AccessDeniedException("Role Not Found");
        }

        Role userRole = Role.valueOf(userRoleString.toUpperCase());

        boolean hasRequiredRole = permission.roles().length == 0 || Arrays.asList(permission.roles()).contains(userRole);

        boolean hasRequiredLevel = userRole.getLevel() >= permission.minimum().getLevel();

        if (hasRequiredRole && hasRequiredLevel) {
            return joinPoint.proceed();
        }

        throw new AccessDeniedException("Permission Denied");
    }
}