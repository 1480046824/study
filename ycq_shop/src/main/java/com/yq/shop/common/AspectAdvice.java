package com.yq.shop.common;

import com.yq.shop.pojo.*;
import com.yq.shop.service.UserAuthService;
import com.yq.shop.utils.AutoLogout;
import com.yq.shop.utils.UnauthorizedException;
import com.yq.shop.utils.logs.LogsLevel;
import com.yq.shop.utils.logs.LogsRecord;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Aop定义通知类
 */
@Component
@Aspect
public class AspectAdvice {
    @Autowired
    private LogsRecord logsRecord;
    @Autowired
    private UserAuthService userAuthService;

    //定义切入点
    @Pointcut("execution(* com.yq.shop.controller.*Controller.select*(..))")
    private void select() {
    }

    @Pointcut("execution(* com.yq.shop.controller.*Controller.update*(..))")
    private void update() {
    }

    @Pointcut("execution(* com.yq.shop.controller.*Controller.delete*(..))")
    private void delete() {
    }

    @Pointcut("execution(* com.yq.shop.controller.*Controller.add*(..))")
    private void add() {
    }

    @Pointcut("execution(* com.yq.shop.controller.*Controller.*Valid*(..))")
    public void valid() {
    }
    @Pointcut("execution(* com.yq.shop.controller.*Controller.*File*(..))")
    public void file() {
    }

    //定义通知、切面
    @Around("select()")
    public Object aroundSelect(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_SELECT, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }
        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }

    @Around("update()")
    public Object aroundUpdate(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_UPDATE, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }
        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }

    @Around("delete()")
    public Object aroundDelete(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);

        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_DELETE, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }

        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }

    @Around("add()")
    public Object aroundAdd(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_ADD, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }
        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }

    @Around("valid()")
    public Object aroundValid(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_SELECT, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }
        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }
    @Around("file()")
    public Object aroundFile(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        // 定义一个标志变量用于判断是否已经记录用户操作
        boolean hasUserOperation = false;
        //获取请求参数
        Object[] args = proceedingJoinPoint.getArgs();
        //获取方法名称
        String methodName = proceedingJoinPoint.getSignature().getName();
        //获取方法
        MethodSignature signature = (MethodSignature) proceedingJoinPoint.getSignature();
        Method method = signature.getMethod();
        //判断是否添加@RequirePermission注解
        RequirePermission annotation = method.getAnnotation(RequirePermission.class);
        for (Object arg : args) {
            PerformedOperationAndLogsRecord(arg, methodName, LogsLevel.LOG_LEVEL_SELECT, hasUserOperation, annotation);
            hasUserOperation = true;  // 标记已经记录用户操作
        }
        //执行原方法
        Object result = proceedingJoinPoint.proceed();
        return result;
    }

    /**
     * 记录用户和记录日志
     *
     * @param arg        请求参数
     * @param methodName 方法名称
     * @param logsLevel  日志级别
     * @Param hasUserOperation  标志变量:用于判断是否已经记录用户操作
     */
    private void PerformedOperationAndLogsRecord(Object arg, String methodName, String logsLevel, boolean hasUserOperation, RequirePermission annotation) {
        if (arg instanceof User) {
            User user = (User) arg;
            //记录用户操作
            if (!hasUserOperation) {
                AutoLogout.userPerformedOperation(user.getUserAccount());
            }
            //权限校验
            if (annotation != null) {
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(user.getUserAccount(), authId));
                }
                // 进行权限校验
                String hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission.equals("权限验证通过")) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException(hasPermission);
                }
            }
            //记录日志
            String msg = null;
            if (methodName.contains("select")) {
                msg = user.getUserAccount() + "查询信息: " + user.toString();
            } else if (methodName.contains("update")) {
                msg = user.getUserAccount() + "修改信息: " + user.toString();
            } else if (methodName.contains("delete")) {
                msg = user.getUserAccount() + "删除信息: " + user.toString();
            } else if (methodName.contains("add")) {
                msg = user.getUserAccount() + "添加信息: " + user.toString();
            } else if (methodName.contains("Valid")) {
                msg = user.getUserAccount() + "检验信息: " + user.toString();
            }else if (methodName.contains("File")){
                msg = user.getUserAccount() + "操作日志: " + user.toString();
            }
            logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), logsLevel, msg));
        } else if (arg instanceof UserAuth) {
            UserAuth user = (UserAuth) arg;
            //记录用户操作
            if (!hasUserOperation) {
                AutoLogout.userPerformedOperation(user.getUserAccount());
            }
            //权限校验
            if (annotation != null) {
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(user.getUserAccount(), authId));
                }
                // 进行权限校验
                String hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission.equals("权限验证通过")) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException(hasPermission);
                }
            }
            //记录日志
            String msg = null;
            if (methodName.contains("select")) {
                msg = user.getUserAccount() + "查询信息: " + user.toString();
            } else if (methodName.contains("update")) {
                msg = user.getUserAccount() + "修改信息: " + user.toString();
            } else if (methodName.contains("delete")) {
                msg = user.getUserAccount() + "删除信息: " + user.toString();
            } else if (methodName.contains("add")) {
                msg = user.getUserAccount() + "添加信息: " + user.toString();
            } else if (methodName.contains("Valid")) {
                msg = user.getUserAccount() + "检验信息: " + user.toString();
            }else if (methodName.contains("File")){
                msg = user.getUserAccount() + "操作日志: " + user.toString();
            }
            logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), logsLevel, msg));

        } else if (arg instanceof Task) {
            Task user = (Task) arg;
            //记录用户操作
            if (!hasUserOperation) {
                AutoLogout.userPerformedOperation(user.getUserAccount());
            }
            //权限校验
            if (annotation != null) {
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(user.getUserAccount(), authId));
                }
                // 进行权限校验
                String hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission.equals("权限验证通过")) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException(hasPermission);
                }
            }
            //记录日志
            String msg = null;
            if (methodName.contains("select")) {
                msg = user.getUserAccount() + "查询信息: " + user.toString();
            } else if (methodName.contains("update")) {
                msg = user.getUserAccount() + "修改信息: " + user.toString();
            } else if (methodName.contains("delete")) {
                msg = user.getUserAccount() + "删除信息: " + user.toString();
            } else if (methodName.contains("add")) {
                msg = user.getUserAccount() + "添加信息: " + user.toString();
            } else if (methodName.contains("Valid")) {
                msg = user.getUserAccount() + "检验信息: " + user.toString();
            }else if (methodName.contains("File")){
                msg = user.getUserAccount() + "操作日志: " + user.toString();
            }
            logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), logsLevel, msg));


        } else if (arg instanceof UserDepartment) {
            UserDepartment user = (UserDepartment) arg;
            //记录用户操作
            if (!hasUserOperation) {
                AutoLogout.userPerformedOperation(user.getUserAccount());
            }
            //权限校验
            if (annotation != null) {
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(user.getUserAccount(), authId));
                }
                // 进行权限校验
                String hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission.equals("权限验证通过")) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException(hasPermission);
                }
            }
            //记录日志
            String msg = null;
            if (methodName.contains("select")) {
                msg = user.getUserAccount() + "查询信息: " + user.toString();
            } else if (methodName.contains("update")) {
                msg = user.getUserAccount() + "修改信息: " + user.toString();
            } else if (methodName.contains("delete")) {
                msg = user.getUserAccount() + "删除信息: " + user.toString();
            } else if (methodName.contains("add")) {
                msg = user.getUserAccount() + "添加信息: " + user.toString();
            } else if (methodName.contains("Valid")) {
                msg = user.getUserAccount() + "检验信息: " + user.toString();
            }else if (methodName.contains("File")){
                msg = user.getUserAccount() + "操作日志: " + user.toString();
            }
            logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), logsLevel, msg));
        }else if( arg instanceof Logs){
            Logs user = (Logs) arg;
            //记录用户操作
            if (!hasUserOperation) {
                AutoLogout.userPerformedOperation(user.getUserAccount());
            }
            //权限校验
            if (annotation != null) {
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(user.getUserAccount(), authId));
                }
                // 进行权限校验
                String hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission.equals("权限验证通过")) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException(hasPermission);
                }
            }
            //记录日志
            String msg = null;
            if (methodName.contains("select")) {
                msg = user.getUserAccount() + "查询信息: " + user.toString();
            } else if (methodName.contains("update")) {
                msg = user.getUserAccount() + "修改信息: " + user.toString();
            } else if (methodName.contains("delete")) {
                msg = user.getUserAccount() + "删除信息: " + user.toString();
            } else if (methodName.contains("add")) {
                msg = user.getUserAccount() + "添加信息: " + user.toString();
            } else if (methodName.contains("Valid")) {
                msg = user.getUserAccount() + "检验信息: " + user.toString();
            }else if (methodName.contains("File")){
                msg = user.getUserAccount() + "操作日志: " + user.toString();
            }
            logsRecord.addLogs(new Logs(null, LocalDateTime.now().toString(), logsLevel, msg));
        }
    }

}
