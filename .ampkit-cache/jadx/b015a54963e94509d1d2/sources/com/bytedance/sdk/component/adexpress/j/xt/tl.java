package com.bytedance.sdk.component.adexpress.j.xt;

import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static com.bytedance.sdk.component.adexpress.j.cw.j j;

    public static void cw() {
        cw.j(up.ae(), xt(), "temp_pkg_info.json");
    }

    public static void j() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(up.ae(), "temp_pkg_info.json");
            Long lValueOf = Long.valueOf(file.length());
            if (lValueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    com.bytedance.sdk.component.adexpress.j.cw.j jVarJ = com.bytedance.sdk.component.adexpress.j.cw.j.j(new JSONObject(new String(bArr, "utf-8")));
                    if (jVarJ != null) {
                        j = jVarJ;
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        vl.cw("Version", "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    public static void r() {
        cw.xt(up.ae(), xt(), "temp_pkg_info.json");
        j = null;
    }

    public static synchronized com.bytedance.sdk.component.adexpress.j.cw.j xt() {
        return j;
    }

    public static boolean xt(com.bytedance.sdk.component.adexpress.j.cw.j jVar) {
        return cw.cw(xt(), jVar);
    }

    public static synchronized void j(com.bytedance.sdk.component.adexpress.j.cw.j jVar) {
        if (jVar != null) {
            if (jVar.m()) {
                j = jVar;
            }
        }
    }

    public static boolean j(String str) {
        return cw.j(xt(), str);
    }
}
