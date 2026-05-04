package com.shppping.product_service.dto;

import com.shppping.product_service.enums.GenderType;
import com.shppping.product_service.enums.ProductType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProductSearchDto {


    private double fromPrice;
    private double toPrice;
    private String name;
    private GenderType gender;
    private Sort sort;
    private Page page;
    private ProductType type;

}
