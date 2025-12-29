package com.cuishuhao;

import com.cuishuhao.music.*;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.util.Random;

public class SpottedDove {
    private static final String[] steps = {"C", "D", "E", "F", "G", "A", "B", "C", "D", "E", "F", "G", "A", "B", "C"};
    private static final int[] octaves = {4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6};

    public static void main(String[] args) throws Exception {
        ScorePartwise score = new ScorePartwise();
        score.setVersion("4.0");

        PartList partList = new PartList();
        score.setPartList(partList);
        partList.addScoreParts(new ScorePart("P1", "Music"));

        Part part1 = new Part();
        score.addParts(part1);
        part1.setId("P1");

        for (int i = 0; i < 40; i++) {
            part1.addMeasures(randomMeasure(String.valueOf(i), i == 0));
        }

        print(score);
    }

    private static Measure randomMeasure(String measureNumber, boolean addAttributes) {
        Measure measure = new Measure();
        measure.setNumber(measureNumber);

        if (addAttributes) {
            Attributes attributes = new Attributes();
            measure.setAttributes(attributes);
            attributes.setDivisions(1);
            attributes.setKey(new Key(0));
            attributes.setTime(new Time(4, 4));
            attributes.setClef(new Clef("G", 2));
        }

        measure.addNotes(randomNote());
        measure.addNotes(randomNote());
        measure.addNotes(randomNote());
        measure.addNotes(randomNote());

        return measure;
    }

    private static Note randomNote() {
        int i = new Random().nextInt(steps.length);

        Note note = new Note();
        note.setDuration(1);
        note.setType("quarter");
        note.setPitch(new Pitch(steps[i], octaves[i]));
        return note;
    }

    private static void print(ScorePartwise score) throws Exception {
        XmlMapper mapper = XmlMapper.builder()
                .defaultUseWrapper(false)
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .build();

        // String header = """
        //         <?xml version="1.0" encoding="UTF-8" standalone="no"?>
        //         <!DOCTYPE score-partwise PUBLIC "-//Recordare//DTD MusicXML 4.0 Partwise//EN" "http://www.musicxml.org/dtds/partwise.dtd">""";
        // System.out.println(header);
        System.out.println(mapper.writeValueAsString(score));
    }
}