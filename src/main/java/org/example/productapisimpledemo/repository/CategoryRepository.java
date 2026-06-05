package org.example.productapisimpledemo.repository;

import org.example.productapisimpledemo.entity.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class CategoryRepository {
    private final List<Category> categories = new ArrayList<>(){{
        add(new Category(1, "Electronics", "Smartphones, laptops, accessories, and other consumer electronic devices.",true));
        add(new Category(2,"Clothing & Apparel","Men, women, and children fashion wear, shoes, and seasonal clothing line items.",false));
        add(new Category(3,"Home & Kitchen", "Furniture, cooking appliances, decorative accents, and organizational storage options.",true));
    }};
    public List<Category> getAllCategory(){
        return categories;
    }

    //find by id
    public Category findCategoryById(Integer id){
        return categories.stream()
                .filter(p -> p.getId()==id)
                .findFirst()
                .orElseThrow(()-> new NoSuchElementException("Category not Found with id = "+id)); //NoSuchElement Exception
    }
    //delete
    public boolean delete(Integer id){
        return categories
                .removeIf(c -> c.getId().equals(id));
    }
    //update
//    public Product updateProduct(Product product
//    ,Integer id){
//        Product product1 = products.stream()
//                .filter(p -> p.getId() == id)
//                .findFirst()
//                .orElse(null);
//        product1.setName(product.getName());
//        product1.setDescription(product.getDescription());
//        product1.setPrice(product.getPrice());
//
//    }
    public Category updateCategory(Category updateCategory){
        for(int i=0;i<categories.size();i++){
            var category = categories.get(i);
            if(category.getId().equals(updateCategory.getId()) ){
                categories.set(i,updateCategory);
                return updateCategory;
            }
        }
        return null;
    }
    //create
    public Category createCategory(Category category){
        categories.add(category);
        return category;
    }

}
