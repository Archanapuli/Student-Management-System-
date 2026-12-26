import { Component, OnInit } from '@angular/core';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {

  totalStudents: number = 0;

  constructor(
    private studentService: StudentService
  ) { }

  ngOnInit(): void {
    this.totalStudents =
      this.studentService.getStudents().length;
  }
}