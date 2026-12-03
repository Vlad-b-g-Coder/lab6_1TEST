package app;

import java.util.List;

public record Logo(List<Line> lines, List<Ring> rings) {

    public record Line(int z, boolean closed, int[][] points) {
    }

    public record Ring(int x, int y, int z) {
    }
}
