// import {Component, OnInit} from '@angular/core';
// import {HttpClient} from '@angular/common/http';
// import {environment} from '../../environments/environment';
// import {FormsModule} from '@angular/forms';
// import {AccountChartComponent} from '../account-chart/account-chart.component';
//
// @Component({
//   selector: 'app-account-statement',
//   standalone: true,
//   imports: [
//     FormsModule,
//     AccountChartComponent
//   ],
//   templateUrl: './account-statement.component.html',
//   styleUrl: './account-statement.component.css'
// })
// export class AccountStatementComponent implements OnInit {
//   accountId: any = "1968e813-fe2a-41e1-b82b-ee1c7d50c077";
//   accountStatement : any;
//   typeOperation: any;
//   currency: any;
//   amount: number=0;
//
//   constructor(private http : HttpClient) {
//   }
//
//   ngOnInit(): void {
//   }
//
//   getAccountStatement() {
//     if (!this.accountId) {
//       this.accountId = '1968e813-fe2a-41e1-b82b-ee1c7d50c077';
//     }
//
//     this.http.get(
//       environment.backendHost + `/query/accounts/accountStatement/${this.accountId}`
//     ).subscribe({
//       next: resp => this.accountStatement = resp,
//       error: err => console.error(err)
//     });
//   }
//
//
//   addNewOperation() {
//     let data = { accountId : this.accountId, amount : this.amount, currency : this.currency}
//     let operationPath = "/commands/accounts";
//     console.log("++++++++++++++++++++ "+this.typeOperation);
//     if(this.typeOperation === 'DEBIT'){
//       console.log("--------- DEBIT -------------");
//       operationPath = operationPath + "/debit";
//     } else {
//       console.log("--------- CREDIT -------------");
//       operationPath = operationPath + "/credit";
//     }
//     this.http.post(environment.backendHost+operationPath, data).subscribe({
//       next: value => {
//         this.getAccountStatement();
//         console.log("**************************");
//       },
//       error: err => {
//         console.log(err);
//       }
//     })
//   }
//
// }
import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {environment} from '../../environments/environment';
import {FormsModule} from '@angular/forms';
import {AccountChartComponent} from '../account-chart/account-chart.component';

@Component({
  selector: 'app-account-statement',
  standalone: true,
  imports: [
    FormsModule,
    AccountChartComponent
  ],
  templateUrl: './account-statement.component.html',
  styleUrl: './account-statement.component.css'
})
export class AccountStatementComponent implements OnInit {
  accountId: any = "1968e813-fe2a-41e1-b82b-ee1c7d50c077";
  accountStatement : any;
  typeOperation: any;
  currency: any;
  amount: number=0;

  constructor(private http : HttpClient) {
  }

  ngOnInit(): void {
  }

  getAccountStatement() {
    this.http.get(environment.backendHost+ `/query/accounts/accountStatement/${this.accountId}`)
      .subscribe({
        next : resp => {
          this.accountStatement = resp;

        } , error : err => {
          console.error('Backend error:', err.status, err.message);
          alert('Failed to fetch account statement. Please try again.');
          console.log(err);
        }
      })
  }

  addNewOperation() {
    let data = { accountId : this.accountId, amount : this.amount, currency : this.currency}
    let operationPath = "/commands/accounts";
    console.log("++++++++++++++++++++ "+this.typeOperation);
    if(this.typeOperation === 'DEBIT'){
      console.log("--------- DEBIT -------------");
      operationPath = operationPath + "/debit";
    } else {
      console.log("--------- CREDIT -------------");
      operationPath = operationPath + "/credit";
    }
    this.http.post(environment.backendHost+operationPath, data).subscribe({
      next: value => {
        this.getAccountStatement();
        console.log("**************************");
      },
      error: err => {
        console.log(err);
      }
    })
  }

}
