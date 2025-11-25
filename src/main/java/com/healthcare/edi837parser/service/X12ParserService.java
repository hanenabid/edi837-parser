package com.healthcare.edi837parser.service;

import com.healthcare.edi837parser.model.Segment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class X12ParserService {

  public List<Segment> parseX12(String content) {
    List<Segment> segments = new ArrayList<>();

    String[] segmentArray = content.split("~");
    for (String segmentLine : segmentArray) {
      segmentLine = segmentLine.trim();
      if (segmentLine.isEmpty()) continue;

      String[] parts = segmentLine.split("\\*");
      String segmentName = parts[0];
      List<String> elements = Arrays.asList(
        Arrays.copyOfRange(parts, 1, parts.length)
      );

      segments.add(new Segment(segmentName, elements));
    }
    return segments;
  }
}
