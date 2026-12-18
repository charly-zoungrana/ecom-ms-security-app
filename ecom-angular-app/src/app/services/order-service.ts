import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Service()
export class OrderService {
  private readonly baseUrl:string="http://localhost:8082/api"
  private readonly httpClient:HttpClient = inject(HttpClient);

  getAllOrders(){
    return this.httpClient.get(`${this.baseUrl}/orders`)
  }

  getOrderById(id:string){
    return this.httpClient.get(`${this.baseUrl}/orders/${id}`)
  }
}
