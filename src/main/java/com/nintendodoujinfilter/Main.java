package com.nintendodoujinfilter;

import java.util.ArrayList;
import java.util.List;

/**
 * Nintendo Doujin Filter アプリケーションの起動クラス
 */
public class Main {

    public static void main(String[] args) {


        //csv読み込み
        PrinterReader reader = new PrinterReader();
        List<Printer> printers = reader.readPrinters("data/printers.csv");

        //任天堂ok ng 検索
        PrinterService service = new PrinterService();

        List<Printer> filteredPrinters =
        service.filterByNintendoStatus(
                printers,
                NintendoStatus.OK
        );

        for (Printer printer : filteredPrinters) {
            System.out.println(printer.getName());
        }
    }
}