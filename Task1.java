import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Task1 {
    int zeros = 0;

    enum Direction {
        RIGHT, LEFT
    }

    record Rotation(Direction direction, int value) {}

    private Rotation parseLine(String line) {
        Direction direction = line.charAt(0) == 'R' ? Direction.RIGHT : Direction.LEFT;
        int value = Integer.parseInt(line.substring(1));

        return new Rotation(direction, value);
    }

    public int applyRotation(Rotation rotation, int number) {
        int tmp = number;
        tmp = rotation.direction == Direction.LEFT ? tmp - rotation.value : tmp + rotation.value;
        tmp = Math.floorMod(tmp, 100);
        if (tmp == 0) {
            zeros++;
        }
        return tmp;
    }

    public int applyRotation2(Rotation rotation, int number) {
        int tmp = number;
        if (rotation.direction == Direction.LEFT) {
            tmp -= rotation.value;
            if (number == 0) {
                zeros += Math.abs(tmp) / 100;
            } else {
                if (tmp <= 0) {
                    zeros = zeros + 1 + Math.abs(tmp) / 100;
                }
            }
            return Math.floorMod(tmp, 100);
        } else {
            tmp += rotation.value;
            zeros = zeros + Math.abs(tmp) / 100;
            return Math.floorMod(tmp, 100);
        }


    }
    public int decipher(String path, boolean part1) throws IOException {
        Path path1 = Paths.get(path);

        int tmp = 50;
        try (BufferedReader reader = Files.newBufferedReader(path1)) {
            String line;
            while ((line = reader.readLine()) != null) {
                Rotation rotation = parseLine(line);
                tmp = part1 ? applyRotation(rotation, tmp) : applyRotation2(rotation, tmp);
            }
        }
        return zeros;
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            return;
        } else if (args.length == 1) {
            Task1 task1 = new Task1();
            System.out.println("cipher: " + task1.decipher(args[0], true));
        } else {
            Task1 task1 = new Task1();
            if (args[1].equals("1")) {
                System.out.println("cipher: " + task1.decipher(args[0], true));
            } else {
                System.out.println("cipher: " + task1.decipher(args[0], false));
            }

        }
    }
}
