import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Teacher } from '../models/teacher';
import { environment } from './../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class TeacherService {
  private API = environment.apiBase;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Teacher[]> {
    return this.http.get<Teacher[]>(`${this.API}/teacher`);
  }

  getById(id: number): Observable<Teacher> {
    return this.http.get<Teacher>(`${this.API}/teacher/${id}`);
  }

  create(t: Teacher): Observable<Teacher> {
    return this.http.post<Teacher>(`${this.API}/teacher`, t);
  }

  update(id: number, t: Teacher): Observable<Teacher> {
    return this.http.put<Teacher>(`${this.API}/teacher/${id}`, t);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.API}/teacher/${id}`);
  }
}
