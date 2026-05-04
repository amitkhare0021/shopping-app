package com.shppping.product_service.service;


import com.shppping.product_service.dto.ProductResponseDto;
import com.shppping.product_service.dto.ProductSearchDto;
import com.shppping.product_service.entity.ProductEntity;
import com.shppping.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.persistence.criteria.*;

@Service
public class ProductService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ProductRepository productRepository;


    public ProductEntity saveProduct(ProductEntity user) {
        user.setId(UUID.randomUUID().toString());
        user.setCreatedBy("ADMIN");
        user.setModifiedBy("ADMIN");
        user.setModifiedOn(Instant.now());
        user.setCreatedOn(Instant.now());
        return productRepository.save(user);
    }


    public ProductEntity getProductById(String id) {
        Optional<ProductEntity> response = productRepository.findById(id);
        if (response.isPresent()) {
            return response.get();
        } else {
            throw new RuntimeException("Id not exist: " + id);
        }
    }


    public void deleteProductById(String id) {
        productRepository.deleteById(id);

    }

    public ProductEntity updateProduct(ProductEntity product) {
        Optional<ProductEntity> optionalProduct = productRepository.findById(product.getId());
        if (optionalProduct.isPresent()) {
            ProductEntity existProduct = optionalProduct.get();
            existProduct.setGender(product.getGender());
            existProduct.setName(product.getName());
            existProduct.setPrice(product.getPrice());
            existProduct.setModifiedBy("ADMIN");
            existProduct.setModifiedOn(Instant.now());
            return productRepository.save(product);

        } else {
            throw new RuntimeException("Product does not exist:" + product.getId());
        }


    }

    public ProductResponseDto search(ProductSearchDto productSearchDto) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<ProductEntity> cq = cb.createQuery(ProductEntity.class);
        Root<ProductEntity> productTable = cq.from(ProductEntity.class);

        List<Predicate> filters = new ArrayList<>();

        if (productSearchDto.getName() != null && !productSearchDto.getName().isEmpty()) {
            filters.add(cb.equal(productTable.get("name"), productSearchDto.getName()));
        }

        if (productSearchDto.getGender() != null) {
            filters.add(cb.equal(productTable.get("gender"), productSearchDto.getGender()));
        }

        if(productSearchDto.getType() != null){
            filters.add(cb.equal(productTable.get("type"),productSearchDto.getType()));
        }

        if (productSearchDto.getFromPrice() > 0) {
            filters.add(cb.greaterThanOrEqualTo(productTable.get("price"), productSearchDto.getFromPrice()));
        }

        if (productSearchDto.getToPrice() > 0) {
            filters.add(cb.lessThanOrEqualTo(productTable.get("price"), productSearchDto.getToPrice()));
        }

        if (productSearchDto.getSort() != null) {
            String sortingField = productSearchDto.getSort().getFieldName() == null ? "price" : productSearchDto.getSort().getFieldName();
            String sortingOrder = productSearchDto.getSort().getOrder() == null ? "asc" : productSearchDto.getSort().getOrder();

            if ("desc".equalsIgnoreCase(sortingOrder)) {
                cq.orderBy(cb.desc(productTable.get(sortingField)));
            } else {
                cq.orderBy(cb.asc(productTable.get(sortingField)));
            }
        }

        cq.select(productTable).where(cb.and(filters.toArray(new Predicate[0])));

        TypedQuery<ProductEntity> query = entityManager.createQuery(cq);
        if (productSearchDto.getPage() != null) {
            int pageNumber = productSearchDto.getPage().getPageNumber() < 0 ? 0 : productSearchDto.getPage().getPageNumber();
            int pageSize = productSearchDto.getPage().getPageSize() <= 0 ? 25 : productSearchDto.getPage().getPageSize();

            query.setFirstResult(pageNumber * pageSize);
            query.setMaxResults(pageSize);
        }

        List<ProductEntity> productEntities = query.getResultList();
        ProductResponseDto productResponseDto = new ProductResponseDto();
        productResponseDto.setProductList(productEntities);
        Long count = getProductCount(productSearchDto);
        productResponseDto.setTotalCounts(count);


        return productResponseDto;
    }

    public Long getProductCount(ProductSearchDto productSearchDto) {

        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<ProductEntity> productTable = cq.from(ProductEntity.class);

        List<Predicate> filters = new ArrayList<>();

        if (productSearchDto.getName() != null) {
            filters.add(cb.equal(productTable.get("name"), productSearchDto.getName()));
        }

        if (productSearchDto.getGender() != null) {
            filters.add(cb.equal(productTable.get("gender"), productSearchDto.getGender()));
        }

        if(productSearchDto.getType() != null){
            filters.add(cb.equal(productTable.get("type"),productSearchDto.getType()));
        }

        if (productSearchDto.getFromPrice() > 0) {
            filters.add(cb.greaterThanOrEqualTo(productTable.get("price"), productSearchDto.getFromPrice()));
        }

        if (productSearchDto.getToPrice() > 0) {
            filters.add(cb.lessThanOrEqualTo(productTable.get("price"), productSearchDto.getToPrice()));
        }

        // COUNT instead of entity select
        cq.select(cb.count(productTable));

        if (!filters.isEmpty()) {
            cq.where(cb.and(filters.toArray(new Predicate[0])));
        }

        TypedQuery<Long> query = entityManager.createQuery(cq);

        return query.getSingleResult();
    }
}


