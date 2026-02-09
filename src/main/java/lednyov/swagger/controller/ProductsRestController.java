package lednyov.swagger.controller;

import lednyov.swagger.domain.NewProductPayloadV1;
import lednyov.swagger.domain.ProductV1Presentation;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/catalogue/products")
public class ProductsRestController {

    @GetMapping
    public ResponseEntity<List<ProductV1Presentation>> getProducts() {
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf("application/vnd.eselpo.catalogue.products.v1+json"))
                .body(List.of(
                        new ProductV1Presentation("a7e36205-6956-4553-ac48-6478291056cf",
                                "Молоко 3,2% 1 литр","Молоко с жирностью 3,2% в упаковке 1 литр"),
                        new ProductV1Presentation("a7e36205-6956-4553-ac48-6478291056ce","Кефир 3,2% 0,5 литра","Кефир с жирностью 3,2% в упаковке 0,5 литра")
                ));
    }

    @PostMapping
    public ResponseEntity<ProductV1Presentation> createProduct(
            @RequestBody NewProductPayloadV1 payload,
            UriComponentsBuilder uriComponentsBuilder) {
        if (payload.title() == null) {
            return ResponseEntity.badRequest().build();
        }

        var id = UUID.randomUUID();
        return ResponseEntity.created(uriComponentsBuilder.pathSegment(id.toString())
                .build(Map.of()))
                .contentType(MediaType.valueOf("application/vnd.eselpo.catalogue.new-product-payload.v1+json"))
                .body(new ProductV1Presentation(id.toString(), payload.title(), payload.details()));
    }
}