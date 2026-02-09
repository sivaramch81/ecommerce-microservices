import { Component, OnInit } from '@angular/core';
import { ProductService } from '../../services/product.service';
import { Product } from '../../models/product.model';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.css']
})
export class ProductListComponent implements OnInit {
  products: Product[] = [];
  filteredProducts: Product[] = [];
  searchKeyword: string = '';
  selectedCategory: string = 'all';
  categories: string[] = ['all', 'Electronics', 'Clothing', 'Books', 'Home'];
  loading: boolean = false;
  error: string = '';

  constructor(private productService: ProductService) {}

  ngOnInit(): void {
    this.loadProducts();
  }

  loadProducts(): void {
    this.loading = true;
    this.error = '';
    
    this.productService.getAllProducts().subscribe({
      next: (data) => {
        this.products = data;
        this.filteredProducts = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to load products';
        this.loading = false;
        console.error('Error loading products:', err);
      }
    });
  }

  searchProducts(): void {
    if (this.searchKeyword.trim()) {
      this.productService.searchProducts(this.searchKeyword).subscribe({
        next: (data) => {
          this.filteredProducts = data;
        },
        error: (err) => {
          console.error('Error searching products:', err);
        }
      });
    } else {
      this.filterByCategory();
    }
  }

  filterByCategory(): void {
    if (this.selectedCategory === 'all') {
      this.filteredProducts = this.products;
    } else {
      this.productService.getProductsByCategory(this.selectedCategory).subscribe({
        next: (data) => {
          this.filteredProducts = data;
        },
        error: (err) => {
          console.error('Error filtering products:', err);
        }
      });
    }
  }

  addToCart(product: Product): void {
    // TODO: Implement cart functionality
    console.log('Added to cart:', product);
    alert(`${product.name} added to cart!`);
  }
}
