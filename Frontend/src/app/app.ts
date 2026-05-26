import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [FormsModule],
    templateUrl: './app.html',
    styleUrl: './app.css'
})
export class App {

    valor: number = 0;
    saldo: number = 0;

    depositar() {
        this.saldo += this.valor;
        this.valor = 0;
    }

    sacar() {
        this.saldo -= this.valor;
        this.valor = 0;
    }

    pagarBoleto() {
        this.saldo -= this.valor;
        this.valor = 0;
    }

    consultarSaldo() {
        alert('Saldo atual: R$ ' + this.saldo);
    }
}