package com.bun.miitmdid.supplier;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.bun.miitmdid.supplier.a$a, reason: collision with other inner class name */
    public enum EnumC0179a {
        UNSUPPORT(-1, "unsupport"),
        HUA_WEI(0, "HUAWEI"),
        XIAOMI(1, "Xiaomi"),
        VIVO(2, AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO),
        OPPO(3, AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO),
        MOTO(4, "motorola"),
        LENOVO(5, "lenovo"),
        ASUS(6, "asus"),
        SAMSUNG(7, "samsung"),
        MEIZU(8, AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU),
        ALPS(9, "alps"),
        NUBIA(10, "nubia");

        private int m;
        private String n;

        EnumC0179a(int i, String str) {
            this.m = i;
            this.n = str;
        }

        public static native EnumC0179a a(String str);

        public static native EnumC0179a valueOf(String str);

        public static native EnumC0179a[] values();
    }
}
