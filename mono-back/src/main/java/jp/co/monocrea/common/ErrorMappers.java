package jp.co.monocrea.common;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.exc.MismatchedInputException;

public class ErrorMappers {

  private static final String INVALID_BODY = "Body must be a JSON object";

  public record ErrorResponse(String error) {}

  @ServerExceptionMapper
  public Response notFound(NotFoundException e) {
    return Response.status(Response.Status.NOT_FOUND).entity(new ErrorResponse("Not Found")).build();
  }

  @ServerExceptionMapper
  public Response mismatchedJson(MismatchedInputException e) {
    return badRequest(INVALID_BODY);
  }

  @ServerExceptionMapper
  public Response invalidJson(JacksonException e) {
    return badRequest(INVALID_BODY);
  }

  @ServerExceptionMapper
  public Response webApplication(WebApplicationException e) {
    if (e.getCause() instanceof JacksonException) {
      return badRequest(INVALID_BODY);
    }
    return e.getResponse();
  }

  @ServerExceptionMapper
  public Response validation(ConstraintViolationException e) {
    List<String> messages = new ArrayList<>();
    for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
      messages.add(violation.getMessage());
    }
    Collections.sort(messages);
    return badRequest(String.join(", ", messages));
  }

  private static Response badRequest(String message) {
    return Response.status(Response.Status.BAD_REQUEST).entity(new ErrorResponse(message)).build();
  }
}
