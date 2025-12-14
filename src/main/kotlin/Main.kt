import jakarta.xml.bind.JAXBContext
import java.io.File

fun main() {
    try {
        // 1. Указываем путь к файлу.
        // Если файл в resources, при сборке он попадает в classpath,
        // но для простоты чтения из IDE можно взять путь напрямую или через ClassLoader.
        // Вариант чтения файла из папки ресурсов:
        val file = File("src/main/resources/students.xml")

        // 2. Создаем контекст JAXB для нашего корневого класса
        val jaxbContext = JAXBContext.newInstance(Students::class.java)

        // 3. Создаем Unmarshaller (из XML в Объект)
        val unmarshaller = jaxbContext.createUnmarshaller()

        // 4. Читаем (анмаршалим)
        val studentsData = unmarshaller.unmarshal(file) as Students

        // 5. Выводим результат (Vibe check)
        println("=== Parsing Complete ===")
        studentsData.list.forEach { student ->
            println("Student: ${student.firstName} ${student.secondName}, Age: ${student.age}")
            println("  Hobbies: ${student.hobbies.hobbyName.joinToString(", ")}")
            println("-".repeat(20))
        }

    } catch (e: Exception) {
        e.printStackTrace()
    }
}