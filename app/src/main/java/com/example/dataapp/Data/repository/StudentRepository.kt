package com.example.dataapp.Data.repository

import com.example.dataapp.Data.models.StudentModel
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.user.UserInfo
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.Storage

// Singleton to prevent multiple client initializations and speed up network calls
object SupabaseClientProvider {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://fbqmjkdyjtjynwyyhvlc.supabase.co",
        supabaseKey = "sb_publishable_TkUqwCCVm05ckc38lwru4Q_3_U0ZhQU"
    ) {
        install(Postgrest)
        install(Storage)
        install(Auth)
    }
}

class StudentRepository : StudentService {
    private val supabase = SupabaseClientProvider.supabase

    // Authentication methods
    suspend fun signUp(email: String, pass: String, name: String, age: Int, course: String) {
        // Capturing the user object directly from signUpWith for better reliability
        val user = supabase.auth.signUpWith(Email) {
            this.email = email
            password = pass
        }
        
        val userId = user?.id
        if (userId != null) {
            val student = StudentModel(
                id = userId,
                name = name,
                email = email,
                course = course,
                age = age
            )
            createStudent(student)
        }
    }

    suspend fun signIn(email: String, pass: String) {
        supabase.auth.signInWith(Email) {
            this.email = email
            password = pass
        }
    }

    fun getCurrentUser(): UserInfo? {
        return supabase.auth.currentUserOrNull()
    }

    override suspend fun createStudent(student: StudentModel): StudentModel? {
        return supabase.from("students").insert(student) {
            select()
        }.decodeSingle<StudentModel>()
    }

    override suspend fun getAllStudents(): List<StudentModel> {
        return supabase.from("students").select().decodeList<StudentModel>()
    }

    override suspend fun getStudent(id: String): StudentModel? {
        return supabase.from("students").select {
            filter {
                eq("id", id)
            }
        }.decodeAsOrNull<StudentModel>()
    }

    override suspend fun updateStudent(student: StudentModel): StudentModel? {
        return supabase.from("students").update(student) {
            select()
            filter {
                eq("id", student.id!!)
            }
        }.decodeSingle<StudentModel>()
    }

    override suspend fun deleteStudent(id: String): Boolean {
        return try {
            supabase.from("students").delete {
                filter {
                    eq("id", id)
                }
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun searchStudents(query: String): List<StudentModel> {
        return supabase.from("students")
            .select {
                filter {
                    ilike("name", "%$query%")
                }
            }.decodeList<StudentModel>()
    }
}
