import jakarta.xml.bind.annotation.*

// 1. Корневой элемент <students>
@XmlRootElement(name = "students")
@XmlAccessorType(XmlAccessType.FIELD)
data class Students(
    @field:XmlElement(name = "student")
    var list: MutableList<Student> = mutableListOf()
)

// 2. Элемент <student>
@XmlAccessorType(XmlAccessType.FIELD)
data class Student(
    var firstName: String = "",
    var secondName: String = "",
    var age: Int = 0,

    // Вложенный объект <hobbies>
    @field:XmlElement(name = "hobbies")
    var hobbies: HobbiesWrapper = HobbiesWrapper()
)

// 3. Обертка <hobbies>, внутри которой список <hobby>
@XmlAccessorType(XmlAccessType.FIELD)
data class HobbiesWrapper(
    @field:XmlElement(name = "hobby")
    var hobbyName: MutableList<String> = mutableListOf()
)