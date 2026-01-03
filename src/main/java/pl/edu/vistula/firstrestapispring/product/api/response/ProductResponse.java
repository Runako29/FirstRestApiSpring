package pl.edu.vistula.firstrestapispring.product.api.response;

import pl.edu.vistula.firstrestapispring.product.domain.Product;
import pl.edu.vistula.firstrestapispring.product.repository.ProductRepository;

public class ProductResponse {

    private final long id;
    private final String name;

    public ProductResponse(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName(){return name;}
}