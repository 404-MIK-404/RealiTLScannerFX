package com.mik.scanner.reality.tls.fx.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Path;
import java.util.List;

public final class FormatConverterUtils {

    private static final CsvMapper CSV_MAPPER = new CsvMapper();

    private static final ObjectMapper JSON_MAPPER = new ObjectMapper();

    private FormatConverterUtils() {}

    public static <T> List<T> convertCsvToList(CsvSchema schema, Class<T> clazz, Path filePath) throws IOException {
        return CSV_MAPPER.readerFor(clazz).with(schema).
                <T>readValues(filePath.toFile())
                .readAll();
    }

    public static <T> void writeCsvToFile(CsvSchema schema, Writer writer, List<T> entries) throws IOException {
        CSV_MAPPER.writer(schema).writeValue(writer,entries);
    }


    public static <T> List<T> convertJsonToList(Path filePath) throws IOException {
        return JSON_MAPPER.readValue(filePath.toFile(),new TypeReference<List<T>>(){});
    }

    public static <T> void writeJsonToFile(Writer writer, List<T> entries) throws IOException {
        JSON_MAPPER.writeValue(writer,entries);
    }



}
