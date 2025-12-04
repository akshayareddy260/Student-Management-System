import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { StudentService } from '../../services/student.service';
import { Student } from '../../models/student';

@Component({
  selector: 'app-student-list',
  templateUrl: './student-list.component.html',
  styleUrls: ['./student-list.component.css']
})
export class StudentListComponent implements OnInit {
  students: Student[] = [];
  loading = false;
  error = '';

  constructor(private ss: StudentService, private router: Router) {}

  ngOnInit(): void { this.load(); }

  load(): void {
    this.loading = true;
    this.ss.getAll().subscribe({
      next: data => { this.students = data; this.loading = false; },
      error: e => { this.error = e?.message || 'Load failed'; this.loading = false; }
    });
  }

  add(): void { this.router.navigate(['/students/new']); }
  edit(id?: number): void { if (id) this.router.navigate(['/students/edit', id]); }
  delete(id?: number): void {
    if (!id) return;
    if (!confirm('Delete this student?')) return;
    this.ss.delete(id).subscribe(() => this.load(), err => alert('Delete failed'));
  }
}
