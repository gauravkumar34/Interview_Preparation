package LLD.PaymentProcessSystem.models;

import java.util.Objects;
import java.util.UUID;

public class User {

    private final String userId;
    private final String name;
    private final String email;

    public User(String name, String email) {
        this.userId = UUID.randomUUID().toString(); // system-generated
        this.name   = Objects.requireNonNull(name);
        this.email  = Objects.requireNonNull(email);
    }

    public String getUserId() { return userId; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
}