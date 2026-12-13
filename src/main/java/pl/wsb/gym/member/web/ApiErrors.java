package pl.wsb.gym.member.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.gym.member.application.MemberNotFoundException;
import pl.wsb.gym.member.application.MembershipNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(MemberNotFoundException.class)
    public ProblemDetail memberNotFound(MemberNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(MembershipNotFoundException.class)
    public ProblemDetail membershipNotFound(MembershipNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}