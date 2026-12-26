import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';

import { DashboardComponent }
  from './components/dashboard/dashboard.component';

import { StudentListComponent }
  from './components/student-list/student-list.component';

import { StudentFormComponent }
  from './components/student-form/student-form.component';

@NgModule({

  declarations: [
    AppComponent,
    DashboardComponent,
    StudentListComponent,
    StudentFormComponent
  ],

  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule
  ],

  providers: [],

  bootstrap: [AppComponent]

})
export class AppModule { }