import java.util.ArrayList;

public record Parameters(String path, String prefix, boolean rewrite, String info, ArrayList<String> inputFiles) {
    public static class BuildParameters {
        private String path = "";
        private String prefix = "";
        private boolean rewrite = true;
        private String info = ""; // -s (short) / -f (full) / "" (none)
        private final ArrayList<String> inputFiles = new ArrayList<>();

        public void setPath(String path) {
            this.path = path;
        }

        public void setPrefix(String prefix) {
            this.prefix = prefix;
        }

        public void setRewrite(boolean rewrite) {
            this.rewrite = rewrite;
        }

        public void setInfo(String info) {
            this.info = info;
        }

        public void addInputFile(String inputFile) {
            inputFiles.add(inputFile);
        }

        public Parameters build() {
            if (!inputFiles.isEmpty()) {
                return new Parameters(path, prefix, rewrite, info, inputFiles);
            }
            else throw new NullPointerException("Пустой список файлов для чтения");
        }
    }
}
