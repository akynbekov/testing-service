package com.itm.space.testingservice.model.response;

public record HttpErrorResponse(int code, String type, String message) {
}
