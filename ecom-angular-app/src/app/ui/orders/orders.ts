import { Component, OnInit, signal } from '@angular/core';
import { OrderService } from '../../services/order-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-orders',
  standalone: false,
  styleUrl: './orders.css',
  templateUrl: './orders.html',
})
export class Orders implements OnInit{
  orders = signal<any[]>([]);
  constructor(private orderService:OrderService,private router:Router){}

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

  getOrderDetails(o: any) {
    this.router.navigate(['/order-details', o.id]);
  }
}
