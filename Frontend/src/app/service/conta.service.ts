import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
    providedIn: 'root'
    })
export class ContaService {

    api = 'http://localhost:8080/conta';

    constructor(private http: HttpClient) {}

    saldo() {
    return this.http.get(`${this.api}/saldo`);
    }

    chequeEspecial() {
    return this.http.get(`${this.api}/cheque-especial`);
    }

    depositar(valor:number) {
    return this.http.post(`${this.api}/depositar`, {valor});
    }

    sacar(valor:number) {
    return this.http.post(`${this.api}/sacar`, {valor});
    }

    boleto(valor:number) {
    return this.http.post(`${this.api}/boleto`, {valor});
    }
}