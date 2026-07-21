package com.nintendodoujinfilter.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nintendodoujinfilter.NintendoStatus;
import com.nintendodoujinfilter.Printer;
import com.nintendodoujinfilter.PrinterReader;
import com.nintendodoujinfilter.PrinterService;
import org.springframework.ui.Model;

/**
 * 印刷所検索API
 */
@Controller
public class PrinterController {

    //トップページの表示
    @GetMapping("/")
    public String index() {
        return "printers";
    }

    //印刷所サービスとリーダーのインスタンスを作成
    private final PrinterService service = new PrinterService();
    private final PrinterReader reader = new PrinterReader();

    // 印刷所検索画面
    @GetMapping("/printers")
    public String getPrinters(
            @RequestParam NintendoStatus nintendo,
            Model model) {

        //csvファイルから印刷所一覧を読み込む
        List<Printer> printers = reader.readPrinters("printers.csv");

        //NintendoStatusに基づいて印刷所をフィルタリングする
        List<Printer> filteredPrinters = service.filterByNintendoStatus(printers, nintendo);
        
        //フィルタリングされた印刷所をモデルに追加
        model.addAttribute("printers", filteredPrinters);

        model.addAttribute("selectedNintendo", nintendo);
        
        return "printers";
    }

    
}