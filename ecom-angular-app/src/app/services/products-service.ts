import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';


@Service()
export class ProductsService {

  private readonly baseUrl:string="http://localhost:8081/api"
  private readonly httpClient:HttpClient = inject(HttpClient);

  getAllProducts(){
    return this.httpClient.get(`${this.baseUrl}/products`)
  }

  getProductById(id:string){
    return this.httpClient.get(`${this.baseUrl}/products/${id}`)
  }

}
