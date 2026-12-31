import { Component, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import {AsyncPipe, JsonPipe} from '@angular/common';
import { Observable, of } from 'rxjs';
import { map, catchError } from 'rxjs/operators';

import {
  Account,
  AccountListState,
  RequestStatus
} from '../model/account.model';
import {LoadingService} from '../services/loading';

@Component({
  selector: 'app-accounts',
  standalone: true,
  imports: [AsyncPipe, JsonPipe],
  templateUrl: './accounts.html',
  styleUrl: './accounts.css'
})
export class Accounts {
 public  loadService=inject(LoadingService)
  private http = inject(HttpClient);

  public RequestStatus = RequestStatus;

  accounts$: Observable<AccountListState> = this.http
    .get<Account[]>('http://localhost:9999/EBANK-SERVICE/accounts')
    .pipe(
      map((accounts: Account[]) => {
        return {
          accounts: accounts,
          status: RequestStatus.SUCCESS
        };
      }),

      catchError((error) => {
        return of({
          status: RequestStatus.ERROR,
          errorMessage: error.statusText || 'Erreur de chargement'
        });
      })
    );

}
