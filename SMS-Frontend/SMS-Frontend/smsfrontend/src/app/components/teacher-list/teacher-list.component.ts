import { Component, OnInit } from '@angular/core';
import { TeacherService } from '../../services/teacher.service';
import { Teacher } from '../../models/teacher';

@Component({
  selector: 'app-teacher-list',
  templateUrl: './teacher-list.component.html',
  styleUrls: ['./teacher-list.component.css']
})
export class TeacherListComponent implements OnInit {
  teachers: Teacher[] = [];
  loading = false;
  error = '';

  constructor(private ts: TeacherService) {}

  ngOnInit(): void { this.load(); }

  load(): void {
    this.loading = true;
    this.ts.getAll().subscribe({
      next: d => { this.teachers = d; this.loading = false; },
      error: () => { this.error = 'Load failed'; this.loading = false; }
    });
  }

  delete(id?: number): void {
    if (!id) return;
    if (!confirm('Delete teacher?')) return;
    this.ts.delete(id).subscribe(() => this.load());
  }
}
