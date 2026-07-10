package com.app.order.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.order.dto.CartItemRequest;
import com.app.order.model.CartItem;
import com.app.order.repository.CartItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
    // private final ProductRepository productRepository;
    // private final StudentRepository studentRepository;
    private final CartItemRepository cartItemRepository;

    public Boolean addToCart(String studentId, CartItemRequest cartItemRequest) {
        // Optional<Product> productOpt = productRepository.findById(cartItemRequest.getProductId());

        // if (productOpt.isEmpty()){
        //     return false;
        // }
        // Product product = productOpt.get();
        // if(product.getStockQuantity() < cartItemRequest.getQuantity()) {
        //     return false;
        // }

        // Optional<Student> studentOpt = studentRepository.findById(Long.valueOf(studentId));
        // if (studentOpt.isEmpty()) {
        //     return false;
        // }
        // Student student = studentOpt.get();
        CartItem existingCartItem = cartItemRepository.findByStudentIdAndProductId(studentId, cartItemRequest.getProductId()); 
        if(existingCartItem != null) {
            existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItemRequest.getQuantity());
            // existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setStudentId(studentId);
            cartItem.setProductId(cartItemRequest.getProductId());
            cartItem.setQuantity(cartItemRequest.getQuantity());
            // cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())));
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
        return true;
    }
    public boolean deleteItemFromCart(String studentId,String productId){
        // Optional<Product> productOpt=productRepository.findById(productId);
        // Optional<Student> studentOpt=studentRepository.findById(Long.valueOf(studentId));
        // if(productOpt.isPresent() && studentOpt.isPresent()){
        //     cartItemRepository.deleteByStudentIdAndProductId(studentOpt.get(),productOpt.get());
        //     return true;
        // }
        // return false;
        CartItem cartItem=cartItemRepository.findByStudentIdAndProductId(studentId, productId);
        if(cartItem!=null){
            cartItemRepository.delete(cartItem);
            return true;
        }
        return false;
    }

    public List<CartItem> getCart(String studentId){
        // return studentRepository.findById(Long.valueOf(studentId)).map(cartItemRepository::findByStudent)
        // .orElseGet(List::of);
        return cartItemRepository.findByStudentId(studentId);
    }

    public void clearCart(String studentId) {
        // studentRepository.findById(Long.valueOf(studentId)).ifPresent(cartItemRepository::deleteByStudentId);
        cartItemRepository.deleteByStudentId(studentId);
    }
}