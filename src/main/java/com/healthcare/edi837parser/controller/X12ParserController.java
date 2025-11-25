package com.healthcare.edi837parser.controller;

import com.healthcare.edi837parser.model.Segment;
import com.healthcare.edi837parser.service.X12ParserService;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/parser")
@CrossOrigin(origins = "*")
public class X12ParserController {

  @Autowired
  private X12ParserService parserService;

  @PostMapping("/parse")
  public ResponseEntity<List<Segment>> parseFile(
    @RequestParam("file") MultipartFile file
  ) {
    try {
      String content = new String(file.getBytes(), StandardCharsets.UTF_8);
      List<Segment> segments = parserService.parseX12(content);
      return ResponseEntity.ok(segments);
    } catch (IOException e) {
      return ResponseEntity.badRequest().build();
    }
  }

  // Pour tester si le contrôleur fonctionne
  @GetMapping("/test")
  public String test() {
    return "✅ Controller OK";
  }
}
