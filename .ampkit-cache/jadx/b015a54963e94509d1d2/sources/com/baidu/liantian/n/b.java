package com.baidu.liantian.n;

import android.text.TextUtils;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    public enum a {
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

        a(int i, String str) {
            this.m = i;
            this.n = str;
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return UNSUPPORT;
            }
            for (a aVar : values()) {
                if (aVar.n.equalsIgnoreCase(str)) {
                    return aVar;
                }
            }
            return UNSUPPORT;
        }
    }
}
