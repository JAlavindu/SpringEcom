package com.lavindu.SpringEcom.service;

import com.lavindu.SpringEcom.model.Product;
import com.lavindu.SpringEcom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(int id) {
        return productRepo.findById(id).orElse(null); // Return null if product not found
    }

    public Product addProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename()); // Set the image name from the uploaded file
        product.setImageType(image.getContentType()); // Set the image type from the uploaded file
        product.setImageData(image.getBytes()); // Set the image data from the uploaded file

        return productRepo.save(product); // Save the product and return the saved entity
    }

    public Product updateProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename()); // Set the image name from the uploaded file
        product.setImageType(imageFile.getContentType()); // Set the image type from the uploaded file
        product.setImageData(imageFile.getBytes()); // Set the image data from the uploaded file

        return productRepo.save(product); // Save the product and return the saved entity
    }

    public void deleteProduct(int id) {
        Product product = getProductById(id);
        if (product != null) {
            productRepo.delete(product); // Delete the product if it exists
        }
    }

    public List<Product> searchProduct(String keyword) {
        return productRepo.findByNameContaining(keyword);
    }
}
