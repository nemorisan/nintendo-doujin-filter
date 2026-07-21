package com.nintendodoujinfilter;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 印刷所情報を管理するクラス
 *
 * 印刷所名、任天堂作品の受付可否、R18対応可否を保持する。
 */
public class Printer {

    /** 印刷所名 */
    String name;

    /** 任天堂作品の入稿受付可否 */
    NintendoStatus nintendoStatus;

    /** R18作品の受付可否 */
    boolean r18Allowed;

    /** 印刷所サイトのURL */
    String url;

    /**
     * 印刷所名を取得する
     *
     * @return 印刷所名
     */
    public String getName() {
        return name;
    }

    /**
     * 印刷所名を設定する
     *
     * @param name 印刷所名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 任天堂作品受付可否を取得する
     *
     * @return 受付可否
     */
    public NintendoStatus getNintendoStatus() {
        return nintendoStatus;
    }

    /**
     * 任天堂作品受付可否を設定する
     *
     * @param nintendoStatus 受付可否
     */
    public void setNintendoStatus(NintendoStatus nintendoStatus) {
        this.nintendoStatus = nintendoStatus;
    }

    /**
     * R18作品受付可否を取得する
     *
     * @return R18対応可否
     */
    public boolean isR18Allowed() {
        return r18Allowed;
    }

    /**
     * R18作品受付可否を設定する
     *
     * @param r18Allowed R18対応可否
     */
    public void setR18Allowed(boolean r18Allowed) {
        this.r18Allowed = r18Allowed;
    }

    /**
     * URLを取得する
     *
     * @return 印刷所サイトのURL
     */

    /**
     * 任天堂作品関連規約の検索URLを取得する
     *
     * @return 任天堂作品関連規約の検索URL
     */
    public String getNintendoSearchUrl() {

        String keyword = name + " 任天堂";

        return "https://www.google.com/search?q="
                + URLEncoder.encode(keyword, StandardCharsets.UTF_8);
    }
    
    /**
     * 印刷所サイトのURLを取得する
     *
     * @return 印刷所サイトのURL
     */
    public String getUrl() {
        return url;
    }

    /**
     * URLを設定する
     *
     * @param url 印刷所サイトのURL
     */
    public void setUrl(String url) {
        this.url = url;
    }
}