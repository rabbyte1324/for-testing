package com.training.intern.minijobmatch.jobseeker.project.api.helper;

import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JsonLoader {

  private final static String PATH_PREFIX = "./src/main/resources";

  public static String load(String fileName) throws Exception {
    try {
      Path path = Paths.get(PATH_PREFIX + "/" + fileName);

      if (!Files.exists(path)) {
        throw new Exception(String.format("Not found File.「%s」", path.toString()));
      }
      return Files.readString(path, Charset.forName("UTF-8"));

    } catch (Throwable e) {
      throw new Exception(e);
    }
  }
}
