package com.bytedance.msdk.core.vl;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final Map<String, InterfaceC0239j> j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.msdk.core.vl.j$j, reason: collision with other inner class name */
    public interface InterfaceC0239j {
    }

    public static void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        xt(str);
    }

    private static InterfaceC0239j xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return j.remove(str);
    }

    public static void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        xt(str);
    }
}
