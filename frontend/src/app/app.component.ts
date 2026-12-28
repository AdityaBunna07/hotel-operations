import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  template: `<main><h1>Hotel Operations</h1><p>Reservation and housekeeping dashboard</p><section><article><b>{{rooms}}</b><span> Rooms</span></article><article><b>{{reservations}}</b><span> Reservations</span></article><article><b>{{tasks}}</b><span> Housekeeping tasks</span></article></section><p class="hint">API: {{apiUrl}}</p></main>`,
  styles: [`main{font-family:Arial;max-width:900px;margin:70px auto;color:#172033}section{display:flex;gap:20px;margin-top:30px}article{background:#edf5ff;padding:24px;border-radius:12px;min-width:160px}b{font-size:2rem;display:block}.hint{color:#566}`]
})
export class AppComponent implements OnInit {
  rooms = 0;
  reservations = 0;
  tasks = 0;
  readonly apiUrl = location.hostname === 'adityabunna07.github.io'
    ? 'https://hotel-operations-api-adityabunna07.onrender.com/api'
    : 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.count('rooms', 'rooms');
    this.count('reservations', 'reservations');
    this.count('housekeeping-tasks', 'tasks');
  }

  count(path: string, key: 'rooms' | 'reservations' | 'tasks') {
    this.http.get<unknown[]>(`${this.apiUrl}/${path}`).subscribe({ next: value => this[key] = value.length });
  }
}
