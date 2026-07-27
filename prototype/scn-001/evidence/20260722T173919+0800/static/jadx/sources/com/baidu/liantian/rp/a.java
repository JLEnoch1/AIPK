package com.baidu.liantian.rp;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.liantian.e;
import com.baidu.liantian.g.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static String a(Context context) {
        String str = "";
        try {
            e eVar = new e(context);
            if (!TextUtils.isEmpty(eVar.f3935b.getString("rpiiem", ""))) {
                eVar.d.putString("rpiiem", "");
                eVar.d.commit();
            }
            String strO = eVar.o();
            try {
                if (TextUtils.isEmpty(strO)) {
                    strO = h.e(context);
                    if (!TextUtils.isEmpty(strO)) {
                        if (TextUtils.isEmpty(strO)) {
                            eVar.d.putString("rpiiemn", "");
                            eVar.d.commit();
                        } else {
                            try {
                                eVar.d.putString("rpiiemn", new String(Base64.encode(com.baidu.liantian.g.a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), strO.getBytes("UTF-8")), 10), "UTF-8"));
                                eVar.d.commit();
                            } catch (Throwable unused) {
                                com.baidu.liantian.g.e.a();
                            }
                        }
                    }
                }
                return strO;
            } catch (Throwable unused2) {
                str = strO;
                com.baidu.liantian.g.e.a();
                return str;
            }
        } catch (Throwable unused3) {
        }
    }

    public static String b(Context context) {
        String string = "";
        try {
            e eVar = new e(context);
            string = eVar.f3935b.getString("rpandid", "");
            if (TextUtils.isEmpty(string)) {
                string = h.f(context);
                if (!TextUtils.isEmpty(string)) {
                    eVar.d.putString("rpandid", string);
                    eVar.d.commit();
                }
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
        return string;
    }
}
