package JAVA.java.Construct;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class MathProblemGeneratorTest {
    private final MathProblemGenerator generator = new MathProblemGenerator();

    @Test
    void testGenerateAddition() {
        List<String> problems = generator.generateProblems(10, MathProblemGenerator.ProblemType.ADDITION, 2);
        assertEquals(10, problems.size());

        for (String problem : problems) {
            String[] parts = problem.split(" \\+ ");
            assertTrue(Integer.parseInt(parts[0]) > 0 && Integer.parseInt(parts[0]) < 100);
            assertTrue(Integer.parseInt(parts[1]) > 0 && Integer.parseInt(parts[1]) < 100);

            int result = Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
            assertTrue(result > 0 && result < 100);
        }
    }

    @Test
    void testGenerateSubtraction() {
        List<String> problems = generator.generateProblems(10, MathProblemGenerator.ProblemType.SUBTRACTION, 2);
        assertEquals(10, problems.size());

        for (String problem : problems) {
            String[] parts = problem.split(" - ");
            // 检查所有数字的范围
            for (String part : parts) {
                int num = Integer.parseInt(part.trim());
                assertTrue(num > 0 && num < 100, "Number " + num + " is out of range");
            }

            // 计算并检查结果
            int result = Integer.parseInt(parts[0].trim());
            for (int i = 1; i < parts.length; i++) {
                result -= Integer.parseInt(parts[i].trim());
                // 检查中间结果
                assertTrue(result > 0 && result < 100, "Intermediate result " + result + " is out of range");
            }
        }
    }


    @Test
    void testGenerateMultiplication() {
        List<String> problems = generator.generateProblems(10, MathProblemGenerator.ProblemType.MULTIPLICATION, 2);
        assertEquals(10, problems.size());

        for (String problem : problems) {
            String[] parts = problem.split(" × ");
            assertTrue(Integer.parseInt(parts[0]) > 0 && Integer.parseInt(parts[0]) < 100);
            assertTrue(Integer.parseInt(parts[1]) > 0 && Integer.parseInt(parts[1]) < 100);

            int result = Integer.parseInt(parts[0]) * Integer.parseInt(parts[1]);
            assertTrue(result > 0 && result < 100);
        }
    }

    @Test
    void testGenerateDivision() {
        List<String> problems = generator.generateProblems(10, MathProblemGenerator.ProblemType.DIVISION, 2);
        assertEquals(10, problems.size());

        for (String problem : problems) {
            String[] parts = problem.split(" ÷ ");
            assertTrue(Integer.parseInt(parts[0]) > 0 && Integer.parseInt(parts[0]) < 100);
            assertTrue(Integer.parseInt(parts[1]) > 0 && Integer.parseInt(parts[1]) < 100);

            int result = Integer.parseInt(parts[0]) / Integer.parseInt(parts[1]);
            assertTrue(result > 0 && result < 100);
            assertEquals(0, Integer.parseInt(parts[0]) % Integer.parseInt(parts[1])); // 确保整除
        }
    }

    @Test
    void testGenerateMixedProblems() {
        // 测试加减混合
        List<String> addSubProblems = generator.generateProblems(5, MathProblemGenerator.ProblemType.ADD_SUB_MIX, 3);
        assertEquals(5, addSubProblems.size());

        // 测试乘除混合
        List<String> mulDivProblems = generator.generateProblems(5, MathProblemGenerator.ProblemType.MUL_DIV_MIX, 3);
        assertEquals(5, mulDivProblems.size());

        // 测试四则混合
        List<String> allMixProblems = generator.generateProblems(5, MathProblemGenerator.ProblemType.ALL_MIX, 3);
        assertEquals(5, allMixProblems.size());
    }

    @Test
    void testCSVOutput() {
        List<String> problems = generator.generateProblems(10, MathProblemGenerator.ProblemType.ADDITION, 2);
        String filename = "test_problems.csv";
        generator.saveToCSV(problems, filename, 5);


    }
}
