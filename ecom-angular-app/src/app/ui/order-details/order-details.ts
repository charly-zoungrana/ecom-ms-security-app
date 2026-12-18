import { Component, OnInit, signal } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { OrderDetailsService } from '../../services/order-details-service';

@Component({
  selector: 'app-order-details',
  standalone: false,
  styleUrl: './order-details.css',
  templateUrl: './order-details.html',
})
export class OrderDetails implements OnInit {
  orderId : string;
  orderDetails = signal<any>(null);
  constructor(private route : ActivatedRoute, private orderDetailsService:OrderDetailsService) {
    this.orderId = this.route.snapshot.params['id'];
  }
  ngOnInit() {
    this.orderDetailsService.getOrderById(this.orderId).subscribe({
      next : order => {
        this.orderDetails.set(order);
      },
      error : err => {
        console.log(err);
      }
    })
  }

  getTotal(orderDetails: any) {
    let total : number = 0;
    for (const pi of orderDetails?.productItems ?? []) {
      total = total + (pi.price * pi.quantity);
    }
    return total;
  }
}
