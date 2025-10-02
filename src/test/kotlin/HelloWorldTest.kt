import kotlin.test.Test
import kotlin.test.assertEquals
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class HelloWorldTest {

    @Test
    fun testMainFunctionOutput() {
        // Capture the output of the main function
        val outputStream = ByteArrayOutputStream()
        val originalOut = System.out
        
        try {
            System.setOut(PrintStream(outputStream))
            main()
            val output = outputStream.toString().trim()
            assertEquals("Hello, World!", output)
        } finally {
            System.setOut(originalOut)
        }
    }
}