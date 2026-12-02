void main() {
    Path inputDir = Path.of("");
    var fileNames = new ArrayList<Path>();
    try {
        var files = Files.walk(inputDir).toList();
        for (var file: files) {
            if (
                    file.getParent() == null
                 && Files.isRegularFile(file)
                 && file.getFileName().toString().endsWith(".txt")
            ) {
                fileNames.add(file.toAbsolutePath());
            }
        }
    } catch (IOException e) {
        System.out.println("Не удалось получить списокк файлов");
    }
    //String[] inputNames = {"input1.txt", "input1.5.txt", "input2.txt", "input3.txt"};
    Path outputPath = Path.of("results", "output.txt");
    BufferedReader in = null;
    BufferedWriter out = null;
    int number = 1;
    try {
        Files.createDirectories(outputPath.getParent());
        out = Files.newBufferedWriter(
                outputPath,
                StandardCharsets.UTF_8
        );
        for (var inputPath : fileNames) {
            //Path inputPath = Path.of(elem);
            try {
                in = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8);
                String line;
                while ((line = in.readLine()) != null) {
                    if (line.isBlank()) continue;
                    out.write(number + ": " + line);
                    out.newLine();
                    number++;
                }
                out.newLine();
            } catch (IOException e) {
                System.err.println("Ошибка при работе с файлом");
                System.err.println(e.getMessage());
            } finally {
                try {
                    if (in != null) in.close();
                } catch (IOException e) {
                    System.err.println("Ошибка при закрытии файла");
                    System.err.println(e.getMessage());
                }
            }
        }
    } catch (IOException e){
        System.err.println("Ошибка при работе с файлом");
        System.err.println(e.getMessage());
    } finally {
        try {
            if (out != null) out.close();
        } catch (IOException e) {
            System.err.println("Ошибка при закрытии файла");
            System.err.println(e.getMessage());
        }

    }
}