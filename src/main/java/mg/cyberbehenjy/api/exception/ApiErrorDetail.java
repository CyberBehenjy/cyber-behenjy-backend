package mg.cyberbehenjy.api.exception;

public record ApiErrorDetail(
        String field,
        String message
) {
}
