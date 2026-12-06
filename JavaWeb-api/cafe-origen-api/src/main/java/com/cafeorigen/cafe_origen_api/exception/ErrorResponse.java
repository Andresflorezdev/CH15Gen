package com.cafeorigen.cafe_origen_api.exception;

import java.util.Map;

public record ErrorResponse(int status, String mensaje, Map<String, String> campos) {
}