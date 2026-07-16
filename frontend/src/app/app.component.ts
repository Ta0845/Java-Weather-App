import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <main class="app-shell">
      <section class="card">
        <h1>Weather App</h1>
        <p class="subtitle">Search for current weather conditions by city.</p>

        <form (ngSubmit)="search()" class="search-form">
          <label for="city">City</label>
          <input id="city" name="city" [(ngModel)]="city" placeholder="Enter city" />
          <button type="submit">Search</button>
        </form>

        <div *ngIf="loading" class="status">Loading…</div>
        <div *ngIf="error" class="error">{{ error }}</div>

        <div *ngIf="weather" class="weather-card">
          <h2>{{ weather.city }}, {{ weather.country }}</h2>
          <p class="temp">{{ weather.temperature }}°{{ weather.unit === 'metric' ? 'C' : 'F' }}</p>
          <p>{{ weather.description }}</p>
          <p>Feels like {{ weather.feelsLike }}°</p>
          <p>Humidity: {{ weather.humidity }}%</p>
          <p>Wind: {{ weather.windSpeed }} m/s</p>
        </div>
      </section>
    </main>
  `,
  styles: [
    `:host { display: block; min-height: 100vh; font-family: Arial, sans-serif; background: linear-gradient(135deg, #4f46e5, #0ea5e9); }`,
    `.app-shell { display: flex; justify-content: center; align-items: center; min-height: 100vh; padding: 2rem; }`,
    `.card { width: min(100%, 540px); background: white; border-radius: 16px; padding: 2rem; box-shadow: 0 15px 40px rgba(0,0,0,0.2); }`,
    `.subtitle { color: #64748b; }`,
    `.search-form { display: grid; gap: 0.75rem; margin-top: 1rem; }`,
    `input, button { padding: 0.8rem; font-size: 1rem; border-radius: 8px; border: 1px solid #cbd5e1; }`,
    `button { background: #2563eb; color: white; cursor: pointer; }`,
    `.status { margin-top: 1rem; color: #0f766e; }`,
    `.error { margin-top: 1rem; color: #dc2626; }`,
    `.weather-card { margin-top: 1.5rem; padding: 1rem; background: #f8fafc; border-radius: 12px; }`,
    `.temp { font-size: 2rem; font-weight: bold; }`
  ]
})
export class AppComponent {
  city = 'London';
  weather: any;
  loading = false;
  error = '';

  constructor(private http: HttpClient) {
    this.search();
  }

  search() {
    this.loading = true;
    this.error = '';
    this.http.get<any>(`http://localhost:8080/api/v1/weather/current?city=${encodeURIComponent(this.city)}&unit=metric`).subscribe({
      next: (data) => {
        this.weather = data;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.error = 'Unable to load weather data. Check that the backend is running.';
      }
    });
  }
}
