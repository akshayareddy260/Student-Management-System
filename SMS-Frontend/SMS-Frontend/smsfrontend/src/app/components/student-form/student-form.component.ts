import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { StudentService } from '../../services/student.service';
import { Student } from '../../models/student';

@Component({
  selector: 'app-student-form',
  templateUrl: './student-form.component.html',
  styleUrls: ['./student-form.component.css']
})
export class StudentFormComponent implements OnInit {
  form!: FormGroup;
  id?: number;
  saving = false;
  error = '';

  constructor(
    private fb: FormBuilder,
    private ss: StudentService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      name: ['', Validators.required],
      age: [null],
      className: [null],
      mobile: [''],
      email: ['', Validators.email],
      marks: [null],
      attendance: [null]
    });

    this.route.params.subscribe(p => {
      if (p['id']) {
        this.id = +p['id'];
        this.ss.getById(this.id).subscribe({
          next: s => this.form.patchValue(s),
          error: () => this.error = 'Load failed'
        });
      }
    });
  }

  save(): void {
    if (this.form.invalid) { this.form.markAllAsTouched(); return; }
    this.saving = true;
    const payload: Student = this.form.value;
    if (this.id) {
      this.ss.update(this.id, payload).subscribe(() => this.router.navigate(['/students']), () => { this.error = 'Save failed'; this.saving = false; });
    } else {
      this.ss.create(payload).subscribe(() => this.router.navigate(['/students']), () => { this.error = 'Create failed'; this.saving = false; });
    }
  }
}
