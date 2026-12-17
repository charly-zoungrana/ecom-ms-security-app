import { Component, OnInit, signal } from '@angular/core';
import { ProductsService } from '../../services/products-service';

@Component({
  selector: 'app-products',
  standalone: false,
  styleUrl: './products.css',
  templateUrl: './products.html',
})
export class Products implements OnInit {

  products = signal<any[]>([]);
  constructor(private productsService:ProductsService){}

  ngOnInit() {
    this.productsService.getAllProducts().subscribe(
      {
        next:(data:any)=>{
          this.products.set(Array.isArray(data) ? data : []);
        },
        error:(err:any)=>{
          console.log(err)
        }
      }
    )
  }
}
