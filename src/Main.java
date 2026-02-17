import java.io.*;

public class Main {
    public static void main(String[] args) {
        Parameters parameters = Analyzer.parametersAnalyzer(args);
        StringBuilder resInt = new StringBuilder();
        StringBuilder resFloat = new StringBuilder();
        StringBuilder resString = new StringBuilder();

        for (String filePath : parameters.inputFiles()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String analysis = Analyzer.lineAnalyzer(line);
                    switch (analysis) {
                        case "str" -> resString.append(line).append("\n");
                        case "float" -> resFloat.append(line).append("\n");
                        case "int" -> resInt.append(line).append("\n");
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.printf("Файла %s не существует\n", filePath);
            } catch (IOException e) {
                System.out.println("Ошибка ввода/вывода");
            }
        }
        write(resString.toString(), "strings", parameters, "String");
        write(resFloat.toString(), "floats", parameters, "Float");
        write(resInt.toString(), "integers", parameters, "Integer");
    }

    private static String getStatistics(String str, String type, String typeStat) {
        int length = str.split("\n").length;
        String result = String.format("Кол-во элементов у типа %s - %d\n", type, length);
        switch (typeStat) {
            case "integer" -> {
                long max = -Long.MAX_VALUE;
                long min = Long.MAX_VALUE;
                long sum = 0;
                for (String s : str.split("\n")) {
                    long num = Long.parseLong(s);
                    sum += num;
                    max = Math.max(max, num);
                    min = Math.min(min, num);
                }
                result += String.format("Максимальное число = %d\nМинимальное число = %d\n" +
                        "Сумма элементов = %d\nСреднее значение = %.2f\n", max, min, sum,
                        (float) sum / length);
            }

            case "float" -> {
                double max = -Double.MAX_VALUE;
                double min = Double.MAX_VALUE;
                double sum = 0;
                for (String s : str.split("\n")) {
                    double num = Double.parseDouble(s);
                    sum += num;
                    max = Math.max(max, num);
                    min = Math.min(min, num);
                }
                result += (String.valueOf(min)).toLowerCase().contains("e") ? String.format("Максимальное число = %f\nМинимальное число = %e\nСумма элементов = %f\nСреднее значение = %f\n", max, min, sum, sum / length) : String.format("Максимальное число = %f\nМинимальное число = %f\nСумма элементов = %f\nСреднее значение = %f\n", max, min, sum, sum / length);
            }

            case "string" -> {
                int max = -Integer.MAX_VALUE;
                int min = Integer.MAX_VALUE;
                for (String s : str.split("\n")) {
                    max = Math.max(max, s.length());
                    min = Math.min(min, s.length());
                }
                result += String.format("Максимальная длина строки = %d\nМинимальная длина строки = %d\n", max, min);
            }
        }
        return result;
    }

    private static void write(String result, String name, Parameters parameters, String type) {
        if (!result.isEmpty()) {
            try {
                String path = parameters.path().isEmpty() ? System.getProperty("user.dir") : parameters.path();
                path += File.separator + parameters.prefix() + name + ".txt";

                BufferedWriter writer = new BufferedWriter(new FileWriter(path, !parameters.rewrite()));
                writer.write(result);
                writer.close();
            } catch (IOException e) {
                System.out.println("Ошибка ввода/вывода");
            }
            if (!parameters.info().isEmpty()) {
                String message = getStatistics(result, type, parameters.info().equals("full") ? type.toLowerCase() : "");
                System.out.println(message);
            }
        }
    }
}
