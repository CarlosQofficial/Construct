package JAVA.java.Construct;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MathProblemGenerator {
    private final Random random = new Random();

    // 生成指定数量和类型的数学题目
    public List<String> generateProblems(int count, ProblemType type, int numbersCount) {
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            problems.add(generateSingleProblem(type, numbersCount));
        }
        return problems;
    }

    // 生成单个数学题目
    private String generateSingleProblem(ProblemType type, int numbersCount) {
        switch (type) {
            case ADDITION:
                return generateAddition(numbersCount);
            case SUBTRACTION:
                return generateSubtraction(numbersCount);
            case MULTIPLICATION:
                return generateMultiplication(numbersCount);
            case DIVISION:
                return generateDivision();
            case ADD_SUB_MIX:
                return generateAddSubMix(numbersCount);
            case MUL_DIV_MIX:
                return generateMulDivMix(numbersCount);
            case ALL_MIX:
                return generateAllMix(numbersCount);
            default:
                throw new IllegalArgumentException("Unsupported problem type");
        }
    }

    // 生成加法题目
    private String generateAddition(int numbersCount) {
        StringBuilder problem = new StringBuilder();
        int result = 0;

        for (int i = 0; i < numbersCount; i++) {
            int num = random.nextInt(99) + 1; // 1-99的随机数
            if (i > 0) {
                problem.append(" + ");
            }
            problem.append(num);
            result += num;
        }

        // 确保结果在1-99之间
        while (result > 99) {
            problem = new StringBuilder();
            result = 0;
            for (int i = 0; i < numbersCount; i++) {
                int num = random.nextInt(99) + 1;
                if (i > 0) {
                    problem.append(" + ");
                }
                problem.append(num);
                result += num;
            }
        }

        return problem.toString();
    }

    // 生成减法题目
    private String generateSubtraction(int numbersCount) {
        StringBuilder problem = new StringBuilder();
        // 确保初始值足够大，以支持后续的减法运算
        int result = random.nextInt(50) + numbersCount * 10; // 初始值至少为numbersCount * 10
        result = Math.min(result, 99); // 确保不超过99
        problem.append(result);

        for (int i = 1; i < numbersCount; i++) {
            // 确保减数小于当前结果，且为正数
            int maxNum = Math.min(result - 1, 99);
            if (maxNum <= 0) {
                // 如果不能再减，重新生成整个题目
                return generateSubtraction(numbersCount);
            }

            int num = random.nextInt(maxNum) + 1;
            problem.append(" - ").append(num);
            result -= num;

            // 如果结果太小，重新生成整个题目
            if (result <= 0) {
                return generateSubtraction(numbersCount);
            }
        }

        // 确保最终结果在1-99之间
        if (result <= 0 || result >= 100) {
            return generateSubtraction(numbersCount);
        }

        return problem.toString();
    }

    // 生成乘法题目
    private String generateMultiplication(int numbersCount) {
        StringBuilder problem = new StringBuilder();
        int result = 1;

        for (int i = 0; i < numbersCount; i++) {
            int num = random.nextInt(9) + 1; // 1-9的随机数，避免结果过大
            if (i > 0) {
                problem.append(" × ");
            }
            problem.append(num);
            result *= num;
        }

        // 确保结果在1-99之间
        while (result > 99) {
            problem = new StringBuilder();
            result = 1;
            for (int i = 0; i < numbersCount; i++) {
                int num = random.nextInt(9) + 1;
                if (i > 0) {
                    problem.append(" × ");
                }
                problem.append(num);
                result *= num;
            }
        }

        return problem.toString();
    }

    // 生成除法题目
    private String generateDivision() {
        int divisor = random.nextInt(9) + 1; // 1-9的随机数
        int quotient = random.nextInt(9) + 1;
        int dividend = divisor * quotient;

        return dividend + " ÷ " + divisor;
    }

    // 生成加减混合题目
    private String generateAddSubMix(int numbersCount) {
        StringBuilder problem = new StringBuilder();
        int result = random.nextInt(50) + 1; // 初始值设小一些
        problem.append(result);

        for (int i = 1; i < numbersCount; i++) {
            boolean isAdd = random.nextBoolean();
            int num;

            if (isAdd) {
                // 确保加法不会使结果超过99
                int maxAdd = Math.min(99 - result, 99);
                if (maxAdd <= 0) {
                    // 如果不能再加，就改为减法
                    num = random.nextInt(result - 1) + 1;
                    problem.append(" - ").append(num);
                    result -= num;
                } else {
                    num = random.nextInt(maxAdd) + 1;
                    problem.append(" + ").append(num);
                    result += num;
                }
            } else {
                // 确保减法不会使结果小于等于0
                if (result <= 1) {
                    // 如果不能再减，就改为加法
                    num = random.nextInt(99 - result) + 1;
                    problem.append(" + ").append(num);
                    result += num;
                } else {
                    num = random.nextInt(result - 1) + 1;
                    problem.append(" - ").append(num);
                    result -= num;
                }
            }
        }

        // 确保最终结果在1-99之间
        if (result <= 0 || result >= 100) {
            return generateAddSubMix(numbersCount);
        }

        return problem.toString();
    }


    // 生成乘除混合题目
    private String generateMulDivMix(int numbersCount) {
        StringBuilder problem = new StringBuilder();
        int result = random.nextInt(9) + 1;
        problem.append(result);

        for (int i = 1; i < numbersCount; i++) {
            boolean isMul = random.nextBoolean();

            if (isMul) {
                // 确保乘法不会使结果超过99
                int maxMul = Math.min(99 / result, 9);
                if (maxMul < 1) {
                    // 如果不能再乘，就改为除法
                    int divisor = random.nextInt(Math.min(result, 9)) + 1;
                    problem.append(" ÷ ").append(divisor);
                    result /= divisor;
                } else {
                    int num = random.nextInt(maxMul) + 1;
                    problem.append(" × ").append(num);
                    result *= num;
                }
            } else {
                // 确保除法是整除且结果有效
                if (result < 1) {
                    // 如果不能再除，就改为乘法
                    int num = random.nextInt(Math.min(99 / result, 9)) + 1;
                    problem.append(" × ").append(num);
                    result *= num;
                } else {
                    int divisor = random.nextInt(Math.min(result, 9)) + 1;
                    while (result % divisor != 0) {
                        divisor = random.nextInt(Math.min(result, 9)) + 1;
                    }
                    problem.append(" ÷ ").append(divisor);
                    result /= divisor;
                }
            }
        }

        // 确保最终结果在1-99之间
        if (result <= 0 || result >= 100) {
            return generateMulDivMix(numbersCount);
        }

        return problem.toString();
    }

    // 生成四则混合运算题目
    private String generateAllMix(int numbersCount) {
        // 简化版本：先乘除，后加减
        StringBuilder problem = new StringBuilder();
        int result = random.nextInt(50) + 1;
        problem.append(result);

        for (int i = 1; i < numbersCount; i++) {
            int operation = random.nextInt(4);
            int num;

            switch (operation) {
                case 0: // 加法
                    num = random.nextInt(Math.min(99 - result, 99)) + 1;
                    problem.append(" + ").append(num);
                    result += num;
                    break;
                case 1: // 减法
                    num = random.nextInt(result) + 1;
                    problem.append(" - ").append(num);
                    result -= num;
                    break;
                case 2: // 乘法
                    num = random.nextInt(Math.min(99 / result, 9)) + 1;
                    problem.append(" × ").append(num);
                    result *= num;
                    break;
                case 3: // 除法
                    int divisor = random.nextInt(Math.min(result, 9)) + 1;
                    problem.append(" ÷ ").append(divisor);
                    result /= divisor;
                    break;
            }
        }

        return problem.toString();
    }

    // 将题目列表保存为CSV文件
    public void saveToCSV(List<String> problems, String filename, int columns) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (int i = 0; i < problems.size(); i++) {
                writer.append(problems.get(i));
                if ((i + 1) % columns == 0) {
                    writer.append("\n");
                } else {
                    writer.append(",");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 题目类型枚举
    public enum ProblemType {
        ADDITION,           // 纯加法
        SUBTRACTION,        // 纯减法
        MULTIPLICATION,     // 纯乘法
        DIVISION,          // 纯除法
        ADD_SUB_MIX,       // 加减混合
        MUL_DIV_MIX,       // 乘除混合
        ALL_MIX           // 四则混合
    }
}
