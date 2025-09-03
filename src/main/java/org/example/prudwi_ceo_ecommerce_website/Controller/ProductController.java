package org.example.prudwi_ceo_ecommerce_website.Controller;

import org.example.prudwi_ceo_ecommerce_website.Model.Product;
import org.example.prudwi_ceo_ecommerce_website.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService productService;

@GetMapping("/products")
public ResponseEntity<List<Product>> productlist()
{
    return new ResponseEntity<>(productService.productsList(), HttpStatus.OK);
}

@GetMapping("/product/{id}")
public ResponseEntity<Product>getProductById(@PathVariable int id)
{
    Product product=productService.getProductById(id);

    if(product !=null) return new ResponseEntity<>(product,HttpStatus.OK);
    else
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}

@PostMapping("/product")
public ResponseEntity<Product> addImage(@RequestPart Product product, @RequestPart MultipartFile imageFile)
{
    try {
        Product product1=productService.addAndUpdate(product,imageFile);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    if(product !=null) {
     return new ResponseEntity<>(product, HttpStatus.CREATED);
 }
     else
         return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

}


@GetMapping("/product/{productId}/image")
public ResponseEntity<byte[]> getimage(@PathVariable int productId)
{

    Product product=productService.getProductById(productId);

    return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
}

@PutMapping("/product/{id}")
public ResponseEntity<String> update(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile)
{

    try {
        Product updatedproduct=productService.addAndUpdate(product,imageFile);
    } catch (Exception e) {
        throw new RuntimeException(e);
    }

    return new ResponseEntity<>("updated",HttpStatus.OK);
}

@DeleteMapping("/product/{id}")
public ResponseEntity<String> deleteProduct(@PathVariable int id)
{
Product p=productService.getProductById(id);
if(p !=null)
{
    productService.deleteProduct(id);
    return new ResponseEntity<>("Product has been deleted by Prudwi ceo",HttpStatus.OK);
}
else
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}


@GetMapping("/products/search")
public ResponseEntity<List<Product>> search(@RequestParam String keyword)
{
    List<Product>products=productService.search(keyword);

    return new ResponseEntity<>(products,HttpStatus.OK);
}

}
