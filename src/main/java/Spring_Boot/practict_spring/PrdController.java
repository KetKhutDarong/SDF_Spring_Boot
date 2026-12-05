package Spring_Boot.practict_spring;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
public class PrdController {
    @GetMapping
    public void selectAllProducts() {
        log.info("Select All Products");
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<?> insertProduct(@RequestBody PrdRequest prdRequest) {
        log.info("Insert new Product: {}", prdRequest);

        if (prdRequest.getPrice() > 10000) {
            return new ResponseEntity<>("Price cannot greater than 10000", HttpStatus.INTERNAL_SERVER_ERROR);
        } else if (prdRequest.getPrice() < 0) {
            return new ResponseEntity<>("Price cannot less than 0",HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>("You created a new product", HttpStatus.CREATED);
        }
    }
    @PutMapping("/{id}")
    public void updateProduct(@PathVariable int id) {
        log.info("Update Product by id :{}", id);
    }

    @PatchMapping("/{id}")
    public void patchProduct(@PathVariable int id) {
        log.info("Update partially Product by id :{}", id);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable int id){
        log.info("Delete Product by id :{}", id);
    }
}
