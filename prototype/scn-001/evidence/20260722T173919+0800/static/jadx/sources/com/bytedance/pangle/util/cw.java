package com.bytedance.pangle.util;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static String[] j(File file) {
        String[] strArrJ = com.bytedance.pangle.util.j.xt.j(file);
        return TextUtils.isEmpty(strArrJ[0]) ? com.bytedance.pangle.util.j.j.j(file) : strArrJ;
    }
}
