public class Analyzer {

    protected static Parameters parametersAnalyzer(String[] args) {
        Parameters.BuildParameters buildParameters = new Parameters.BuildParameters();
        boolean isPath = false;
        boolean isPrefix = false;
        for (String arg : args) {
            if (arg.startsWith("-")) {
                switch (arg) {
                    case "-o" -> isPath = true;
                    case "-p" -> isPrefix = true;
                    case "-a" -> buildParameters.setRewrite(false);
                    case "-s" -> buildParameters.setInfo("short");
                    case "-f" -> buildParameters.setInfo("full");
                }
            } else {
                if (isPath) {
                    buildParameters.setPath(arg);
                    isPath = false;
                } else if (isPrefix) {
                    buildParameters.setPrefix(arg);
                    isPrefix = false;
                } else {
                    buildParameters.addInputFile(arg);
                }
            }
        }
        return buildParameters.build();
    }

    protected static String lineAnalyzer(String line) {
        try {
            Long.parseLong(line);
            return "int";
        } catch (NumberFormatException e1) {
            try {
                Double.parseDouble(line);
                return "float";
            } catch (NumberFormatException e2) {
                return "str";
            }
        }
    }
}
