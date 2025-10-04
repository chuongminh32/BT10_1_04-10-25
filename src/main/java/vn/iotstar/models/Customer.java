package vn.iotstar.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Customer {
    private String id;
    private String name;
    private String phoneNumber;
    private String email;
}
