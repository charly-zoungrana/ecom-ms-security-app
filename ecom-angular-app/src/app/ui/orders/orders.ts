import { Component, OnInit, signal } from '@angular/core';
import { OrderService } from '../../services/order-service';

@Component({
  selector: 'app-orders',
  standalone: false,
  styleUrl: './orders.css',
  templateUrl: './orders.html',
})
export class Orders implements OnInit{
  orders = signal<any[]>([]);
  constructor(private orderService:OrderService){}

  ngOnInit() {
    this.orderService.getAllOrders().subscribe(
      {
        next:(data:any)=>{
          this.orders.set(Array.isArray(data) ? data : []);
        },
        error:(err:any)=>{
          console.log(err)
        }
      }
    )
  }
}
