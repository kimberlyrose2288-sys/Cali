package com.example.cali.data

import com.example.cali.model.Course
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object CourseRepository {

    private val _courses = MutableStateFlow(
        listOf(
            Course(
                id = "1",
                title = "Android Jetpack Compose Masterclass",
                instructor = "Philipp Lackner",
                description = "Master the latest Android UI toolkit with hands-on projects on Thinkific.",
                category = "Coding",
                duration = "12h 30m",
                url = "https://pl-coding.com/jetpack-compose-masterclass"
            ),
            Course(
                id = "2",
                title = "Modern UI/UX Design Essentials",
                instructor = "Gary Simon",
                description = "Learn Figma and advanced design principles on Teachable.",
                category = "Design",
                duration = "8h 45m",
                url = "https://www.designcourse.com" 
            ),
            Course(
                id = "3",
                title = "Full-Stack Web Dev with Next.js",
                instructor = "The Net Ninja",
                description = "Build high-performance web applications using React and Next.js on Kajabi.",
                category = "Development",
                duration = "15h 20m",
                url = "https://netninja.dev"
            ),
            Course(
                id = "4",
                title = "Digital Marketing Strategy 2024",
                instructor = "Neil Patel",
                description = "Scale your business with SEO and social media marketing on LearnWorlds.",
                category = "Marketing",
                duration = "6h 15m",
                url = "https://neilpatel.com/training/"
            ),
            Course(
                id = "5",
                title = "Python for Data Science",
                instructor = "Jose Portilla",
                description = "Learn NumPy, Pandas, and Matplotlib for data analysis on Thinkific.",
                category = "Coding",
                duration = "22h 10m",
                url = "https://www.udemy.com/user/joseportilla/"
            ),
            Course(
                id = "6",
                title = "Advanced iOS Development with Swift",
                instructor = "Sean Allen",
                description = "Deep dive into SwiftUI and UIKit transitions on Teachable.",
                category = "Coding",
                duration = "10h 05m",
                url = "https://seanallen.teachable.com"
            ),
            Course(
                id = "7",
                title = "Freelance Graphic Design Business",
                instructor = "Chris Do",
                description = "Turn your design skills into a profitable business on Kajabi.",
                category = "Design",
                duration = "5h 50m",
                url = "https://thefutur.com/courses"
            ),
            Course(
                id = "8",
                title = "Cloud Computing with AWS",
                instructor = "Stephane Maarek",
                description = "Get certified and master AWS services on LearnWorlds.",
                category = "Development",
                duration = "18h 30m",
                url = "https://courses.datacumulus.com"
            ),
            Course(
                id = "9",
                title = "Machine Learning A-Z",
                instructor = "Kirill Eremenko",
                description = "Learn to create Machine Learning Algorithms in Python and R.",
                category = "Development",
                duration = "44h 30m",
                url = "https://www.superdatascience.com/pages/machine-learning"
            ),
            Course(
                id = "10",
                title = "The Complete Financial Analyst",
                instructor = "365 Careers",
                description = "Excel, Accounting, Financial Statement Analysis, Business Analysis.",
                category = "Business",
                duration = "18h 15m",
                url = "https://365careers.com/courses/"
            ),
            Course(
                id = "11",
                title = "Ethical Hacking for Beginners",
                instructor = "Heath Adams",
                description = "Practical Ethical Hacking and Penetration Testing skills.",
                category = "Coding",
                duration = "25h 00m",
                url = "https://academy.tcm-sec.com/"
            ),
            Course(
                id = "12",
                title = "Startup Growth Masterclass",
                instructor = "Andrew Chen",
                description = "Advanced growth marketing and user acquisition strategies.",
                category = "Business",
                duration = "7h 45m",
                url = "https://andrewchen.com/essays/"
            ),
            Course(
                id = "13",
                title = "Copywriting for Creators",
                instructor = "Justin Welsh",
                description = "Learn to write high-converting copy for your brand and business.",
                category = "Marketing",
                duration = "4h 20m",
                url = "https://www.justinwelsh.me/courses"
            ),
            Course(
                id = "14",
                title = "Advanced Motion Design",
                instructor = "School of Motion",
                description = "Master the art of storytelling through motion and animation.",
                category = "Design",
                duration = "12h 00m",
                url = "https://www.schoolofmotion.com/courses"
            )
        )
    )

    val courses: StateFlow<List<Course>> = _courses

    fun enroll(courseId: String) {
        _courses.value = _courses.value.map {
            if (it.id == courseId) it.copy(isEnrolled = true, progress = 0.1f) else it
        }
    }
}
