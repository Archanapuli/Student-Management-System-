import { Injectable } from '@angular/core';
import { Student } from '../models/student';

@Injectable({
  providedIn: 'root'
})
export class StudentService {

  private students: Student[] = [];
  private nextId = 1;

  constructor() {
    this.loadStudents();
  }

  // Load students from localStorage
  private loadStudents(): void {
    const storedStudents = localStorage.getItem('students');
    const storedNextId = localStorage.getItem('nextStudentId');

    if (storedStudents) {
      this.students = JSON.parse(storedStudents);
    }

    this.nextId = Math.max(
      Number(storedNextId) || 1,
      ...this.students.map(student => student.id + 1)
    );
  }

  // Save students to localStorage
  private saveStudents(): void {
    localStorage.setItem(
      'students',
      JSON.stringify(this.students)
    );

    localStorage.setItem(
      'nextStudentId',
      this.nextId.toString()
    );
  }

  // Get all students
  getStudents(): Student[] {
    return this.students.map(student => ({ ...student }));
  }

  // Get student by ID
  getStudentById(id: number): Student | undefined {
    const student = this.students.find(s => s.id === id);

    return student ? { ...student } : undefined;
  }

  // Add student
  addStudent(student: Student): void {
    this.students.push({
      ...student,
      id: this.nextId++
    });

    this.saveStudents();
  }

  // Update student
  updateStudent(student: Student): boolean {
    const index = this.students.findIndex(
      s => s.id === student.id
    );

    if (index !== -1) {
      this.students[index] = { ...student };

      this.saveStudents();

      return true;
    }

    return false;
  }

  // Delete student
  deleteStudent(id: number): boolean {
    const index = this.students.findIndex(
      s => s.id === id
    );

    if (index !== -1) {
      this.students.splice(index, 1);

      this.saveStudents();

      return true;
    }

    return false;
  }

  // Search students
  searchStudents(keyword: string): Student[] {
    keyword = keyword.trim().toLowerCase();

    return this.getStudents().filter(student =>
      student.fullName.toLowerCase().includes(keyword) ||
      student.email.toLowerCase().includes(keyword) ||
      student.course.toLowerCase().includes(keyword)
    );
  }
}