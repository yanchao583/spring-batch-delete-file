package com.yc.spring.boot.bctch.exceptions;

/**
 * @author yanchao
 * @date 2025/11/3 00:46
 */

public class PortalRuntimeException extends RuntimeException {
    private static final int INTERNAL_SERVER_ERROR = 500;
    private static final long serialVersionUID = 1L;
    private int statusCode = 500;
    private ExceptionDetail<?> detail;

    public PortalRuntimeException(String msg) {
        super(msg);
    }

    public PortalRuntimeException(int statusCode, String msg) {
        super(msg);
        this.statusCode = statusCode;
    }

    public PortalRuntimeException(int statusCode, String msg, ExceptionDetail<?> detail) {
        super(msg);
        this.statusCode = statusCode;
        this.detail = detail;
    }

    public PortalRuntimeException(int statusCode, String msg, Exception e) {
        super(msg, e);
        this.statusCode = statusCode;
    }

    public PortalRuntimeException(int statusCode, String msg, ExceptionDetail<?> detail, Exception e) {
        super(msg, e);
        this.statusCode = statusCode;
        this.detail = detail;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public static PortalRuntimeException instance(int statusCode, String msg, Exception e) {
        return new PortalRuntimeException(statusCode, msg, e);
    }

    public static PortalRuntimeException instance(int statusCode, String msg, ExceptionDetail<?> detail) {
        return new PortalRuntimeException(statusCode, msg, detail);
    }

    public static PortalRuntimeException instance(int statusCode, String msg, ExceptionDetail<?> detail, Exception e) {
        return new PortalRuntimeException(statusCode, msg, detail, e);
    }

    public static PortalRuntimeException badRequest(String msg) {
        return new PortalRuntimeException(400, msg);
    }

    public static PortalRuntimeException unauthorized(String msg) {
        return new PortalRuntimeException(401, msg);
    }

    public static PortalRuntimeException paymentRequired(String msg) {
        return new PortalRuntimeException(402, msg);
    }

    public static PortalRuntimeException forbiden(String msg) {
        return new PortalRuntimeException(403, msg);
    }

    public static PortalRuntimeException notFound(String msg) {
        return new PortalRuntimeException(404, msg);
    }

    public static PortalRuntimeException methodNotAllowed(String msg) {
        return new PortalRuntimeException(405, msg);
    }

    public static PortalRuntimeException notAcceptable(String msg) {
        return new PortalRuntimeException(406, msg);
    }

    public static PortalRuntimeException proxyAuthenticationRequired(String msg) {
        return new PortalRuntimeException(407, msg);
    }

    public static PortalRuntimeException requestTimeout(String msg) {
        return new PortalRuntimeException(408, msg);
    }

    public static PortalRuntimeException conflict(String msg) {
        return new PortalRuntimeException(409, msg);
    }

    public static PortalRuntimeException gone(String msg) {
        return new PortalRuntimeException(410, msg);
    }

    public static PortalRuntimeException lengthRequired(String msg) {
        return new PortalRuntimeException(411, msg);
    }

    public static PortalRuntimeException preconditionFailed(String msg) {
        return new PortalRuntimeException(412, msg);
    }

    public static PortalRuntimeException requestEntityTooLarge(String msg) {
        return new PortalRuntimeException(413, msg);
    }

    public static PortalRuntimeException requestUriTooLong(String msg) {
        return new PortalRuntimeException(414, msg);
    }

    public static PortalRuntimeException unsupportedMediaType(String msg) {
        return new PortalRuntimeException(415, msg);
    }

    public static PortalRuntimeException requestedRangeNotSatisfiable(String msg) {
        return new PortalRuntimeException(416, msg);
    }

    public static PortalRuntimeException exceptionFailed(String msg) {
        return new PortalRuntimeException(417, msg);
    }

    public static PortalRuntimeException internalServerError(String msg) {
        return new PortalRuntimeException(500, msg);
    }

    public static PortalRuntimeException notImplemented(String msg) {
        return new PortalRuntimeException(501, msg);
    }

    public static PortalRuntimeException badGateway(String msg) {
        return new PortalRuntimeException(502, msg);
    }

    public static PortalRuntimeException serviceUnavailable(String msg) {
        return new PortalRuntimeException(503, msg);
    }

    public static PortalRuntimeException gatewayTimeout(String msg) {
        return new PortalRuntimeException(504, msg);
    }

    public static PortalRuntimeException httpVersionNotSupported(String msg) {
        return new PortalRuntimeException(505, msg);
    }

    public ExceptionDetail<?> getDetail() {
        return this.detail;
    }
}
