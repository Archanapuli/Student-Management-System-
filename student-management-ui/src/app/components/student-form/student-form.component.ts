import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgForm } from '@angular/forms';
import { Student } from '../../models/student';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-student-form',
  templateUrl: './student-form.component.html',
  styleUrls: ['./student-form.component.css']
})
export class StudentFormComponent implements OnInit {

  student: Student = {
    id: 0,
    fullName: '',
    email: '',
    course: '',
    age: 18
  };

  courses: string[] = [
    'Java',
    'Python',
    'Angular',
    'Data Engineering'
  ];

  isEdit: boolean = false;
  message: string = '';
  errorMessage: string = '';

  constructor(
    private studentService: StudentService,
    private route: ActivatedRoute,
    private router: Router
  ) { }

  ngOnInit(): void {

    const id = this.route.snapshot.paramMap.get('id');

    if (id !== null) {

      const existingStudent =
        this.studentService.getStudentById(Number(id));

      if (existingStudent) {
        this.student = { ...existingStudent };
        this.isEdit = true;
      } else {
        alert('Student not found!');
        this.router.navigate(['/students']);
      }
    }
  }

  saveStudent(form: NgForm): void {

    this.message = '';
    this.errorMessage = '';

    if (form.invalid) {
      form.control.markAllAsTouched();
      return;
    }

    this.student.fullName = this.student.fullName.trim();
    this.student.email = this.student.email.trim();

    if (this.student.fullName.length < 2) {
      this.errorMessage = 'Enter a valid full name.';
      return;
    }

    if (!Number.isInteger(this.student.age)) {
      this.errorMessage = 'Age must be a whole number.';
      return;
    }

    if (this.isEdit) {

      const updated =
        this.studentService.updateStudent(this.student);

      if (updated) {
        this.message = 'Student updated successfully!';
      } else {
        this.errorMessage = 'Student not found!';
      }

    } else {

      this.studentService.addStudent(this.student);

      this.message = 'Student added successfully!';

      this.student = {
        id: 0,
        fullName: '',
        email: '',
        course: '',
        age: 18
      };

      form.resetForm(this.student);
    }
  }

  cancel(): void {
    this.router.navigate(['/students']);
  }
}