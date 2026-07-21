package com.nintendodoujinfilter;

import java.util.ArrayList;
import java.util.List;

/**
 * 印刷所検索の業務処理を担当するクラス
 */
public class PrinterService {

    /**
     * 任天堂作品OKの印刷所だけ取得する
     *
     * @param printers 印刷所一覧
     * @return 任天堂作品OKの印刷所一覧
     */
    public List<Printer> filterByNintendoStatus(
        List<Printer> printers,
        NintendoStatus status) {

        List<Printer> result = new ArrayList<>();

        return printers.stream()
        .filter(p -> p.getNintendoStatus() == status)
        .toList();
    }
}