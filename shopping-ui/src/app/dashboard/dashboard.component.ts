import { Component } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  template: `
  <div class="dashboard">
  <h1>🛒 Shopping Dashboard</h1>
  <p>
    Manage products, orders, users, payments and notifications
    from one unified platform.
  </p>

  <button routerLink="/products">
    🚀 Explore Products
  </button>
</div>
  `
})
export class DashboardComponent {}
