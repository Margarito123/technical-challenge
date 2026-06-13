import { Routes } from '@angular/router';

import { Login } from './pages/login/login';
import { Transaction } from './pages/transaction/transaction';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    component: Login
  },
  {
    path: 'transaction',
    component: Transaction
  },
  {
    path: '**',
    redirectTo: 'login'
  }
];