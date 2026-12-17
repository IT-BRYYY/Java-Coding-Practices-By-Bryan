
package OOP;

import java.util.ArrayList;
import java.util.List;

interface RequestValidatable {
    List<String> validate();
}

abstract class ApiRequest implements RequestValidatable {

    private final String requestId;

    public ApiRequest(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestId() {
        return requestId;
    }

    public abstract String getRequestType();
}

class RegistrationRequest extends ApiRequest {

    private final String username;
    private final String email;
    private final String password;

    public RegistrationRequest(
            String requestId,
            String username,
            String email,
            String password) {

        super(requestId);
        this.username = username;
        this.email = email;
        this.password = password;
    }

    @Override
    public String getRequestType() {
        return "USER REGISTRATION";
    }

    @Override
    public List<String> validate() {

        List<String> errors = new ArrayList<>();

        if (username == null || username.trim().length() < 5) {
            errors.add("Username must contain at least 5 characters.");
        }

        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            errors.add("Email address is invalid.");
        }

        if (password == null || password.length() < 8) {
            errors.add("Password must contain at least 8 characters.");
        }

        return errors;
    }
}

class ApiRequestProcessor {

    public void process(ApiRequest request) {

        System.out.println("\nProcessing: " + request.getRequestType());
        System.out.println("Request ID: " + request.getRequestId());

        List<String> errors = request.validate();

        if (errors.isEmpty()) {
            System.out.println("Status: ACCEPTED");
            System.out.println("Request passed all validation rules.");
        } else {
            System.out.println("Status: REJECTED");
            System.out.println("Validation errors:");

            for (String error : errors) {
                System.out.println("- " + error);
            }
        }
    }
}

public class ApiRequestValidationDemo {

    public static void main(String[] args) {

        ApiRequestProcessor processor = new ApiRequestProcessor();

        RegistrationRequest request1 =
                new RegistrationRequest(
                        "REQ-001",
                        "buscuit123",
                        "biscuit@gmail.com",
                        "Password123"
                );

        RegistrationRequest request2 =
                new RegistrationRequest(
                        "REQ-002",
                        "Bisdak",
                        "invalid-email",
                        "123"
                );

        RegistrationRequest request3 =
                new RegistrationRequest(
                        "REQ-003",
                        "mararaya",
                        "mararaya@gmail.com",
                        "SecurePass123"
                );

        processor.process(request1);
        processor.process(request2);
        processor.process(request3);
    }
}
