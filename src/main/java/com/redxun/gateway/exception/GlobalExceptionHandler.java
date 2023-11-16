//package com.redxun.gateway.exception;
//
//import com.redxun.common.base.entity.JsonResult;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.validation.BindException;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//
///**
// * 统一处理异常
// */
//@ControllerAdvice
//@Slf4j
//public class GlobalExceptionHandler {
//
//    /**
//     * 自定义异常处理
//     */
//    @ExceptionHandler(Throwable.class)
//    @ResponseBody
//    public JsonResult handleStandardResponseErrorThrowable(HttpServletRequest request, HttpServletResponse response, Throwable e) {
//        String path = "";
//        if (request.getRequestURI() != null) {
//            path = request.getRequestURI();
//        }
//        log.error("GlobalExceptionHandler path : " + path, e);
//
//        //新增参数校验异常处理
//        if (e instanceof MethodArgumentNotValidException) {
//            String msg = ((MethodArgumentNotValidException) e).getBindingResult().getFieldError().getDefaultMessage();
//            if (null == msg || "".equals(msg)) {
//                return JsonResult.getFailResult("参数错误");
//            }
//            return JsonResult.getFailResult("参数错误");
//        }
//        if (e instanceof BindException) {
//            String msg = ((BindException) e).getBindingResult().getFieldError().getDefaultMessage();
//            if (null == msg || "".equals(msg)) {
//                return RespResult.validateFailed();
//            }
//            return RespResult.validateFailed(msg);
//        }
//        return RespResult.failed(e.getMessage());
//    }
//
//}
