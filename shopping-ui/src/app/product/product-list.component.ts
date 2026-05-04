import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html'
})
export class ProductListComponent {

  products: any[] = [];

  searchName = null;
  gender = null;
  minPrice = 0.0;
  maxPrice = 20000.0;

  // Pagination state
  pageNumber = 0;
  pageSize = 6;
  totalPages = 0;
  totalCounts =0;

  constructor(private http: HttpClient) {}

  loadProducts() {
    const payload = {
      name: this.searchName,
      gender: this.gender,
      fromPrice: this.minPrice,
      toPrice: this.maxPrice,
      sort: {
        fieldName: "price",
        order: "desc"
      },
      page: {
        pageNumber: this.pageNumber,
        pageSize: this.pageSize
      }
    };

    this.http.post('http://localhost:8085/product-service/product/search', payload)
      .subscribe((res: any) => {
        this.products = res.productList || [];
        this.totalCounts = res.totalCounts;
         this.totalPages = Math.ceil(res.totalCounts / this.pageSize);

      });
  }

  nextPage() {
    if (this.pageNumber < this.totalPages - 1) {
      this.pageNumber++;
      this.loadProducts();
    }
  }

  prevPage() {
    if (this.pageNumber > 0) {
      this.pageNumber--;
      this.loadProducts();
    }
  }

  search() {
    this.pageNumber = 0;
    this.loadProducts();
  }

  // optional: auto load on init
  ngOnInit() {
    this.loadProducts();
  }
}