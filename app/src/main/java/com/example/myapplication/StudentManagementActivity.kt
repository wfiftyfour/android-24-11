package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class StudentManagementActivity : AppCompatActivity() {

    private lateinit var editStudentId: TextInputEditText
    private lateinit var editStudentName: TextInputEditText
    private lateinit var btnAdd: MaterialButton
    private lateinit var btnUpdate: MaterialButton
    private lateinit var recyclerView: RecyclerView
    private lateinit var studentAdapter: StudentAdapter

    private val studentList = mutableListOf<Student>(
        Student("20200001", "Nguyễn Văn A"),
        Student("20200002", "Trần Thị B"),
        Student("20200003", "Lê Văn C"),
        Student("20200004", "Phạm Thị D"),
        Student("20200005", "Hoàng Văn E"),
        Student("20200006", "Vũ Thị F"),
        Student("20200007", "Đặng Văn G"),
        Student("20200008", "Bùi Thị H"),
        Student("20200009", "Hồ Văn I")
    )

    private var selectedStudentPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_management)

        initViews()
        setupRecyclerView()
        setupListeners()
    }

    private fun initViews() {
        editStudentId = findViewById(R.id.editStudentId)
        editStudentName = findViewById(R.id.editStudentName)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        recyclerView = findViewById(R.id.recyclerViewStudents)
    }

    private fun setupRecyclerView() {
        studentAdapter = StudentAdapter(
            studentList,
            onDeleteClick = { position ->
                if (position >= 0 && position < studentList.size) {
                    studentAdapter.removeStudent(position)
                    Toast.makeText(this, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show()
                    clearInputFields()
                    selectedStudentPosition = -1
                }
            },
            onItemClick = { student ->
                selectStudent(student)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = studentAdapter
    }

    private fun setupListeners() {
        btnAdd.setOnClickListener {
            addStudent()
        }

        btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    private fun addStudent() {
        val studentId = editStudentId.text.toString().trim()
        val studentName = editStudentName.text.toString().trim()

        if (studentId.isEmpty() || studentName.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val existingPosition = studentAdapter.findStudentPosition(studentId)
        if (existingPosition != -1) {
            Toast.makeText(this, "Mã sinh viên đã tồn tại", Toast.LENGTH_SHORT).show()
            return
        }

        val newStudent = Student(studentId, studentName)
        studentAdapter.addStudent(newStudent)
        Toast.makeText(this, "Đã thêm sinh viên", Toast.LENGTH_SHORT).show()
        clearInputFields()
    }

    private fun updateStudent() {
        if (selectedStudentPosition == -1) {
            Toast.makeText(this, "Vui lòng chọn sinh viên cần cập nhật", Toast.LENGTH_SHORT).show()
            return
        }

        val studentId = editStudentId.text.toString().trim()
        val studentName = editStudentName.text.toString().trim()

        if (studentId.isEmpty() || studentName.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedStudent = Student(studentId, studentName)
        studentAdapter.updateStudent(selectedStudentPosition, updatedStudent)
        Toast.makeText(this, "Đã cập nhật sinh viên", Toast.LENGTH_SHORT).show()
        clearInputFields()
    }

    private fun selectStudent(student: Student) {
        selectedStudentPosition = studentAdapter.findStudentPosition(student.studentId)
        editStudentId.setText(student.studentId)
        editStudentName.setText(student.fullName)
    }

    private fun clearInputFields() {
        editStudentId.text?.clear()
        editStudentName.text?.clear()
        selectedStudentPosition = -1
    }
}
