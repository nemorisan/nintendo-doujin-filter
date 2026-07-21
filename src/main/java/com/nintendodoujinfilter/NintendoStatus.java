package com.nintendodoujinfilter;

/**
 * 任天堂作品の受付状態
 */

public enum NintendoStatus {

    /** 受付可能 */
    OK("受付可能"),

    /** 受付不可 */
    NG("受付不可"),

    /** 未確認 */
    UNKNOWN("未確認");

    private final String displayName;

    NintendoStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}