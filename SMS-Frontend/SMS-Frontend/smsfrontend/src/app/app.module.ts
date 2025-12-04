import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule } from '@angular/router';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { AppComponent } from './app.component';
import { routes } from './app.routes';

import { StudentListComponent } from './components/student-list/student-list.component';
import { StudentFormComponent } from './components/student-form/student-form.component';
import { TeacherListComponent } from './components/teacher-list/teacher-list.component';

@NgModule({
  declarations: [
    AppComponent,
    StudentListComponent,
    StudentFormComponent,
    TeacherListComponent
  ],
  imports: [
    BrowserModule,                 // provides CommonModule / NgIf / NgFor
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,           // provides formGroup / reactive forms directives
    RouterModule.forRoot(routes)   // provides router-outlet
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule {}
