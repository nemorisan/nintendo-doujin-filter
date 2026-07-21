package com.nintendodoujinfilter;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.ClassPathResource;

/**
 * CSVファイルから印刷所情報を読み込むクラス
 */
public class PrinterReader {

    /**
     * CSVを読み込み、印刷所一覧を返す
     *
     * @param filePath CSVファイルのパス
     * @return 印刷所一覧
     */
    public List<Printer> readPrinters(String filePath) {

        List<Printer> printers = new ArrayList<>();
        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(
                                new ClassPathResource(filePath)
                                        .getInputStream()))) {

            // ヘッダーを読み飛ばす
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Printer printer = new Printer();

                printer.setName(data[0]);

                printer.setNintendoStatus(
                        NintendoStatus.valueOf(data[1]));

                printer.setR18Allowed(
                        Boolean.parseBoolean(data[2]));

                if (data.length > 3) {
                    printer.setUrl(data[3]);
                } else {
                    printer.setUrl("");
                }

                printers.add(printer);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return printers;
    }
}