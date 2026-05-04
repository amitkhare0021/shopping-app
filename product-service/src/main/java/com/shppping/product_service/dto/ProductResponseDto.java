package com.shppping.product_service.dto;

import com.shppping.product_service.entity.ProductEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductResponseDto {

   private List<ProductEntity> productList;
   private Long totalCounts;

}
