package org.example.prudwi_ceo_ecommerce_website.Service;

import org.example.prudwi_ceo_ecommerce_website.Model.Product;
import org.example.prudwi_ceo_ecommerce_website.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> productsList()
    {
        return repo.findAll();
    }

    public Product getProductById(int id)
    {
        return repo.findById(id).get();
    }

    public Product addAndUpdate(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getName());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return repo.save(product);

    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> search(String keyword) {

        return repo.searchProduct(keyword);
    }

//    public Product updateProduct(Product product, MultipartFile imageFile) throws Exception {
//
//        product.setImageName(imageFile.getName());
//        product.setImageType(imageFile.getContentType());
//        product.setImageData(imageFile.getBytes());
//
//        return repo.save(product);
//
//    }
}
