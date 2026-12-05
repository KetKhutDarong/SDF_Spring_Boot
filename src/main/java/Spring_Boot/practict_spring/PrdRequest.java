package Spring_Boot.practict_spring;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PrdRequest {
    private String desc;
    private String name;
    private double price;
    private int qty;
}