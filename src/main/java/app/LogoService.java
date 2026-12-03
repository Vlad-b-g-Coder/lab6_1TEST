package app;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogoService {

    public Logo build() {
        List<Logo.Line> lines = List.of(
                new Logo.Line(0, true, new int[][]{{208, 3}, {411, 121}, {411, 355}, {208, 477}, {5, 355}, {5, 121}}),
                new Logo.Line(8, false, new int[][]{{192, 72}, {54, 150}, {54, 302}, {80, 287}, {80, 165}, {208, 92},
                        {336, 165}, {336, 287}, {362, 302}, {362, 150}, {239, 79}}),
                new Logo.Line(14, false, new int[][]{{154, 149}, {208, 119}, {262, 149}}),
                new Logo.Line(22, false, new int[][]{{104, 304}, {104, 179}, {312, 179}, {312, 304}}),
                new Logo.Line(22, true, new int[][]{{104, 304}, {312, 304}, {366, 331}, {52, 331}}),
                new Logo.Line(8, false, new int[][]{{101, 354}, {179, 402}}),
                new Logo.Line(8, false, new int[][]{{152, 355}, {208, 382}, {265, 355}}),
                new Logo.Line(8, false, new int[][]{{220, 412}, {315, 355}})
        );
        List<Logo.Ring> rings = List.of(new Logo.Ring(208, 62, 8), new Logo.Ring(208, 416, 8));
        return new Logo(lines, rings);
    }
}
