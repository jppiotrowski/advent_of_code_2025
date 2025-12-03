import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Day2 {

    public boolean isInvalid(Long number) {
        if (number.toString().length() % 2 == 1) {
            return false;
        }
        int half = number.toString().length() / 2;
        String[] tmp = {number.toString().substring(0, half), number.toString().substring(half)};
        return Long.parseLong(tmp[0]) == Long.parseLong(tmp[1]);
    }

    public long sumtInvalids(long start, long end) {
        long sum = 0;
        for (long i = start ; i <= end ; i++) {
            if (isInvalid(i)) {
                sum += i;
            }
        }
        return sum;
    }

    public long[] parsePair(String line) {
        String[] tmp = line.split("-");
        return new long[]{Long.parseLong(tmp[0]), Long.parseLong(tmp[1])};
    }

    public String[] parseInput(String line) {
        return line.split(",");
    }

    public long decipher(String path) throws IOException {
        Path path1 = Paths.get(path);
        long sum = 0;
        try (BufferedReader reader = Files.newBufferedReader(path1)) {
            String input = reader.readLine();
            String[] pairs = parseInput(input);

            for (String pair : pairs) {
                long[] tmp = parsePair(pair);
                sum += sumtInvalids(tmp[0], tmp[1]);
            }
        }
        return sum;
    }

    public static void main(String[] args) throws IOException {
        Day2 day2 = new Day2();
        System.out.println("sum: " + day2.decipher(args[0]));
    }



}
