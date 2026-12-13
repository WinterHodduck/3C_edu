package com.english.project.exception;

// RuntimeException을 상속: 호출하는 곳에서  try/catch나 throws를 강제하지 않는 예외
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);     // 부모(RuntimeException)에 메세지를 전달 -> e.getMessage()로 꺼낼 수 있음
    }
}
