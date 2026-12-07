package OOP;

abstract class ApiResponse {
    private int statusCode;
    private String message;

    public ApiResponse(int statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getMessage() {
        return message;
    }

    public abstract boolean isSuccessful();

    public abstract String getResponseType();

    public void displayInfo() {
        System.out.println("Status Code: " + statusCode);
        System.out.println("Message: " + message);
        System.out.println("Response Type: " + getResponseType());
        System.out.println("Successful: " + isSuccessful());
    }
}

interface ResponseRetryable {
    boolean shouldRetry();
}

class SuccessfulApiResponse extends ApiResponse {

    public SuccessfulApiResponse(int statusCode, String message) {
        super(statusCode, message);
    }

    @Override
    public boolean isSuccessful() {
        return getStatusCode() >= 200
                && getStatusCode() < 300;
    }

    @Override
    public String getResponseType() {
        return "SUCCESS";
    }
}

class FailedApiResponse extends ApiResponse
        implements ResponseRetryable {

    public FailedApiResponse(int statusCode, String message) {
        super(statusCode, message);
    }

    @Override
    public boolean isSuccessful() {
        return false;
    }

    @Override
    public String getResponseType() {

        if (getStatusCode() >= 400 && getStatusCode() < 500) {
            return "CLIENT ERROR";
        } else if (getStatusCode() >= 500 && getStatusCode() < 600) {
            return "SERVER ERROR";
        }

        return "UNKNOWN ERROR";
    }

    @Override
    public boolean shouldRetry() {
        return getStatusCode() == 429
                || getStatusCode() == 502
                || getStatusCode() == 503
                || getStatusCode() == 504;
    }
}

public class ApiResponseDemo {
    public static void main(String[] args) {

        ApiResponse[] responses = {
                new SuccessfulApiResponse(200, "Request successful"),
                new SuccessfulApiResponse(201, "Resource created"),
                new FailedApiResponse(404, "Resource not found"),
                new FailedApiResponse(429, "Too many requests"),
                new FailedApiResponse(503, "Service unavailable")
        };

        for (ApiResponse response : responses) {

            response.displayInfo();

            if (response instanceof ResponseRetryable) {

                ResponseRetryable retryable =
                        (ResponseRetryable) response;

                System.out.println("Should Retry: "
                        + retryable.shouldRetry());
            }

            System.out.println();
        }
    }
}