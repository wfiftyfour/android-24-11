package com.example.myapplication

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// ============== App Adapter (for horizontal scroll) ==============
class AppAdapter(private val apps: List<AppModel>) : RecyclerView.Adapter<AppAdapter.AppViewHolder>() {

    class AppViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val appIcon: TextView = view.findViewById(R.id.appIcon)
        val appName: TextView = view.findViewById(R.id.appName)
        val appRating: TextView = view.findViewById(R.id.appRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val app = apps[position]

        val firstLetter = app.name.firstOrNull()?.toString()?.uppercase() ?: "A"
        holder.appIcon.text = firstLetter

        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.RECTANGLE
        drawable.cornerRadius = 20f
        drawable.setColor(app.color)
        holder.appIcon.background = drawable

        holder.appName.text = app.name
        holder.appRating.text = holder.itemView.context.getString(R.string.rating_format, app.rating)
    }

    override fun getItemCount() = apps.size
}

// ============== Suggested App Adapter (for vertical list in columns) ==============
class SuggestedAppAdapter(private val apps: List<SuggestedAppModel>) : RecyclerView.Adapter<SuggestedAppAdapter.SuggestedAppViewHolder>() {

    class SuggestedAppViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val appIcon: TextView = view.findViewById(R.id.appIcon)
        val appName: TextView = view.findViewById(R.id.appName)
        val appCategory: TextView = view.findViewById(R.id.appCategory)
        val appRating: TextView = view.findViewById(R.id.appRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SuggestedAppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_suggested_app, parent, false)
        return SuggestedAppViewHolder(view)
    }

    override fun onBindViewHolder(holder: SuggestedAppViewHolder, position: Int) {
        val app = apps[position]

        val firstLetter = app.name.firstOrNull()?.toString()?.uppercase() ?: "A"
        holder.appIcon.text = firstLetter

        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.RECTANGLE
        drawable.cornerRadius = 12f
        drawable.setColor(app.color)
        holder.appIcon.background = drawable

        holder.appName.text = app.name
        holder.appCategory.text = app.subcategory
        holder.appRating.text = holder.itemView.context.getString(R.string.rating_format, app.rating)
    }

    override fun getItemCount() = apps.size
}

// ============== Column Adapter (contains 3 apps vertically) ==============
class SuggestedColumnAdapter(private val columns: List<List<SuggestedAppModel>>) : RecyclerView.Adapter<SuggestedColumnAdapter.ColumnViewHolder>() {

    class ColumnViewHolder(val recyclerView: RecyclerView) : RecyclerView.ViewHolder(recyclerView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColumnViewHolder {
        val recyclerView = RecyclerView(parent.context).apply {
            layoutParams = ViewGroup.MarginLayoutParams(
                (280 * parent.context.resources.displayMetrics.density).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                marginEnd = (8 * parent.context.resources.displayMetrics.density).toInt()
            }
        }
        return ColumnViewHolder(recyclerView)
    }

    override fun onBindViewHolder(holder: ColumnViewHolder, position: Int) {
        val columnApps = columns[position]

        holder.recyclerView.layoutManager = LinearLayoutManager(
            holder.itemView.context,
            LinearLayoutManager.VERTICAL,
            false
        )
        holder.recyclerView.adapter = SuggestedAppAdapter(columnApps)
    }

    override fun getItemCount() = columns.size
}

class MixedCategoryAdapter(private val items: List<CategoryItem>) : RecyclerView.Adapter<MixedCategoryAdapter.CategoryViewHolder>() {

    companion object {
        private const val TYPE_NORMAL = 0
        private const val TYPE_SUGGESTED = 1
    }

    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val categoryTitle: TextView = view.findViewById(R.id.categoryTitle)
        val sponsoredLabel: TextView = view.findViewById(R.id.sponsoredLabel)
        val categoryIcon: TextView = view.findViewById(R.id.categoryIcon)
        val appsRecyclerView: RecyclerView = view.findViewById(R.id.appsRecyclerView)
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is CategoryItem.NormalCategory -> TYPE_NORMAL
            is CategoryItem.SuggestedCategory -> TYPE_SUGGESTED
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        when (val item = items[position]) {
            is CategoryItem.NormalCategory -> {
                holder.sponsoredLabel.visibility = View.GONE
                holder.categoryTitle.text = item.categoryModel.title
                holder.categoryIcon.text = holder.itemView.context.getString(R.string.arrow)

                holder.appsRecyclerView.layoutManager = LinearLayoutManager(
                    holder.itemView.context,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                holder.appsRecyclerView.adapter = AppAdapter(item.categoryModel.apps)
            }
            is CategoryItem.SuggestedCategory -> {
                holder.sponsoredLabel.visibility = View.VISIBLE
                holder.categoryTitle.text = holder.itemView.context.getString(R.string.suggested_for_you)
                holder.categoryIcon.text = holder.itemView.context.getString(R.string.menu_icon)

                holder.appsRecyclerView.layoutManager = LinearLayoutManager(
                    holder.itemView.context,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                holder.appsRecyclerView.adapter = SuggestedColumnAdapter(item.columns)
            }
        }
    }

    override fun getItemCount() = items.size
}

// ============== Student Adapter (for Bài 1) ==============
class StudentAdapter(
    private val students: MutableList<Student>,
    private val onDeleteClick: (Int) -> Unit,
    private val onItemClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val studentName: TextView = view.findViewById(R.id.studentName)
        val studentId: TextView = view.findViewById(R.id.studentId)
        val deleteButton: ImageButton = view.findViewById(R.id.deleteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.studentName.text = student.fullName
        holder.studentId.text = student.studentId

        holder.deleteButton.setOnClickListener {
            onDeleteClick(holder.adapterPosition)
        }

        holder.itemView.setOnClickListener {
            onItemClick(student)
        }
    }

    override fun getItemCount() = students.size

    fun addStudent(student: Student) {
        students.add(student)
        notifyItemInserted(students.size - 1)
    }

    fun removeStudent(position: Int) {
        students.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, students.size)
    }

    fun updateStudent(position: Int, student: Student) {
        students[position] = student
        notifyItemChanged(position)
    }

    fun findStudentPosition(studentId: String): Int {
        return students.indexOfFirst { it.studentId == studentId }
    }
}

// ============== Email Adapter (for Bài 2) ==============
class EmailAdapter(private val emails: List<Email>) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    class EmailViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatarText: TextView = view.findViewById(R.id.avatarText)
        val senderName: TextView = view.findViewById(R.id.senderName)
        val emailSubject: TextView = view.findViewById(R.id.emailSubject)
        val emailPreview: TextView = view.findViewById(R.id.emailPreview)
        val emailTime: TextView = view.findViewById(R.id.emailTime)
        val starIcon: TextView = view.findViewById(R.id.starIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        val firstLetter = email.sender.firstOrNull()?.toString()?.uppercase() ?: "?"
        holder.avatarText.text = firstLetter

        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.OVAL
        drawable.setColor(email.avatarColor)
        holder.avatarText.background = drawable

        holder.senderName.text = email.sender
        holder.emailSubject.text = email.subject
        holder.emailPreview.text = email.preview
        holder.emailTime.text = email.time

        holder.starIcon.visibility = if (email.isStarred) View.VISIBLE else View.GONE
    }

    override fun getItemCount() = emails.size
}

