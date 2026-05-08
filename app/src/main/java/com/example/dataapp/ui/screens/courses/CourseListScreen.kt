package com.example.dataapp.ui.screens.courses

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dataapp.ui.theme.DarkGradientEnd
import com.example.dataapp.ui.theme.DarkGradientStart
import com.example.dataapp.ui.theme.BluePrimary

data class Course(
    val name: String,
    val description: String,
    val duration: String,
    val fees: String,
    val requirements: String,
    val careerOpportunities: String
)

val availableCourses = listOf(
    Course(
        name = "Computer Science",
        description = "Comprehensive study of computation, information theory, and automation systems.",
        duration = "4 Years",
        fees = "KES 1,560,000 per Year",
        requirements = "B+ in Mathematics, B in Physics",
        careerOpportunities = "Software Engineer, Data Scientist, AI Specialist"
    ),
    Course(
        name = "Mechatronics",
        description = "Multidisciplinary field that combines mechanical, electronic, and computer engineering.",
        duration = "5 Years",
        fees = "KES 1,755,000 per Year",
        requirements = "B+ in Physics and Mathematics",
        careerOpportunities = "Robotics Engineer, Control Systems Engineer"
    ),
    Course(
        name = "Interior Design",
        description = "The art and science of enhancing the interior of a building for a healthier environment.",
        duration = "3 Years",
        fees = "KES 1,040,000 per Year",
        requirements = "C+ Mean Grade, Portfolio of creative work",
        careerOpportunities = "Residential Designer, Commercial Designer"
    ),
    Course(
        name = "Teaching",
        description = "Professional training for educators focused on pedagogy and subject expertise.",
        duration = "4 Years",
        fees = "KES 845,000 per Year",
        requirements = "C+ in English and relevant subjects",
        careerOpportunities = "High School Teacher, Education Consultant"
    ),
    Course(
        name = "Automotive Engineering",
        description = "Design, manufacture, and operation of ground-based vehicles.",
        duration = "4 Years",
        fees = "KES 1,430,000 per Year",
        requirements = "B in Mathematics and Physics",
        careerOpportunities = "Vehicle Designer, Maintenance Manager"
    ),
    Course(
        name = "Literature",
        description = "Study of written works exploring culture, language, and imagination.",
        duration = "4 Years",
        fees = "KES 910,000 per Year",
        requirements = "C+ in English and Literature",
        careerOpportunities = "Author, Editor, Journalist"
    ),
    Course(
        name = "History",
        description = "Study of past events and their impact on human affairs.",
        duration = "4 Years",
        fees = "KES 780,000 per Year",
        requirements = "C+ Mean Grade",
        careerOpportunities = "Historian, Archivist, Researcher"
    ),
    Course(
        name = "Art",
        description = "Expression of human creative skill and imagination in visual forms.",
        duration = "3 Years",
        fees = "KES 975,000 per Year",
        requirements = "Portfolio and C+ Mean Grade",
        careerOpportunities = "Fine Artist, Illustrator, Creative Director"
    ),
    Course(
        name = "Engineering",
        description = "Application of science and math to design structures and machines.",
        duration = "5 Years",
        fees = "KES 1,820,000 per Year",
        requirements = "B+ in Physics and Mathematics",
        careerOpportunities = "Civil Engineer, Project Manager"
    ),
    Course(
        name = "Nursing",
        description = "Profession of providing care for the sick and clinical excellence.",
        duration = "4 Years",
        fees = "KES 1,300,000 per Year",
        requirements = "B in Biology and Chemistry",
        careerOpportunities = "Registered Nurse, Healthcare Administrator"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseListScreen(onBack: () -> Unit, onApply: (String) -> Unit) {
    var selectedCourse by remember { mutableStateOf<Course?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Available Courses", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color.Transparent,
        modifier = Modifier.background(
            Brush.verticalGradient(colors = listOf(DarkGradientStart, DarkGradientEnd))
        )
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(availableCourses) { course ->
                    CourseItem(
                        course = course,
                        onClick = { selectedCourse = course },
                        onApply = { onApply(course.name) }
                    )
                }
            }
        }
    }

    if (selectedCourse != null) {
        CourseDetailsDialog(
            course = selectedCourse!!,
            onDismiss = { selectedCourse = null },
            onApply = { 
                onApply(selectedCourse!!.name)
                selectedCourse = null
            }
        )
    }
}

@Composable
fun CourseItem(course: Course, onClick: () -> Unit, onApply: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(BluePrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.School, contentDescription = null, tint = BluePrimary)
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = course.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = course.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.LightGray,
                    maxLines = 2
                )
            }
            
            Button(
                onClick = onApply,
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
            ) {
                Text("Apply", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun CourseDetailsDialog(course: Course, onDismiss: () -> Unit, onApply: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = course.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DetailSection("Description", course.description)
                DetailSection("Duration", course.duration)
                DetailSection("Tuition Fees", course.fees)
                DetailSection("Entry Requirements", course.requirements)
                DetailSection("Career Opportunities", course.careerOpportunities)
            }
        },
        confirmButton = {
            Button(onClick = onApply, colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)) {
                Text("Apply Now")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun DetailSection(label: String, content: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = BluePrimary,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
