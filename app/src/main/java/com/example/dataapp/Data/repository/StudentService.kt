package com.example.dataapp.Data.repository

import com.example.dataapp.Data.models.StudentModel

interface StudentService {
    suspend fun createStudent(student: StudentModel): StudentModel? // create student
    suspend fun getAllStudents(): List<StudentModel> // read all students
    suspend fun getStudent(id: String): StudentModel? // read one student
    suspend fun updateStudent(student: StudentModel): StudentModel? // update student
    suspend fun deleteStudent(id: String): Boolean // delete student and return true or false based on success
    suspend fun searchStudents(query: String): List<StudentModel> // search students
}
