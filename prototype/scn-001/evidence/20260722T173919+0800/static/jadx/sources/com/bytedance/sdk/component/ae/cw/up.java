package com.bytedance.sdk.component.ae.cw;

import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up implements com.bytedance.sdk.component.ae.j, com.bytedance.sdk.component.ae.xt {
    private static boolean cw = false;
    private static Method j;
    private static Method xt;
    private final com.bytedance.sdk.component.r.j.j r;
    private final boolean up;

    static {
        try {
            Class<?> cls = Class.forName("com.android.internal.util.XmlUtils");
            j = cls.getDeclaredMethod("readMapXml", InputStream.class);
            xt = cls.getDeclaredMethod("writeMapXml", Map.class, OutputStream.class);
            j.setAccessible(true);
            xt.setAccessible(true);
            cw = true;
        } catch (Exception unused) {
            cw = false;
        }
    }

    public up(com.bytedance.sdk.component.r.j.j jVar) {
        this.r = jVar;
        this.up = false;
    }

    public static boolean j() {
        return cw;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.component.ae.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> j(java.io.File r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = com.bytedance.sdk.component.ae.cw.up.cw
            if (r0 == 0) goto L72
            boolean r0 = r7.exists()
            if (r0 == 0) goto L72
            boolean r0 = r7.canRead()
            r1 = 0
            if (r0 != 0) goto L21
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "can't read file "
            java.lang.String r7 = r0.concat(r7)
            java.lang.String r0 = "PropReaderWriter"
            com.bytedance.sdk.component.utils.vl.xt(r0, r7)
            return r1
        L21:
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            r3 = 49152(0xc000, float:6.8877E-41)
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L51
            java.lang.reflect.Method r2 = com.bytedance.sdk.component.ae.cw.up.j     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            r4 = 0
            r3[r4] = r0     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            java.lang.Object r1 = r2.invoke(r1, r3)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            com.bytedance.sdk.component.ae.j.xt r2 = new com.bytedance.sdk.component.ae.j.xt     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            r2.<init>()     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            com.bytedance.sdk.component.r.j.j r3 = r6.r     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            boolean r4 = r6.up     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            java.util.Map r7 = r2.j(r1, r3, r4)     // Catch: java.lang.Exception -> L4d java.lang.Throwable -> L6a
            r0.close()     // Catch: java.io.IOException -> L4c
        L4c:
            return r7
        L4d:
            r1 = move-exception
            goto L55
        L4f:
            r7 = move-exception
            goto L6c
        L51:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L55:
            java.lang.String r2 = "XmlReader"
            java.lang.String r3 = "read file exception: "
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r7 = r3.concat(r7)     // Catch: java.lang.Throwable -> L6a
            com.bytedance.sdk.component.utils.vl.xt(r2, r7, r1)     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L72
            r0.close()     // Catch: java.io.IOException -> L72
            goto L72
        L6a:
            r7 = move-exception
            r1 = r0
        L6c:
            if (r1 == 0) goto L71
            r1.close()     // Catch: java.io.IOException -> L71
        L71:
            throw r7
        L72:
            java.util.Map r7 = java.util.Collections.emptyMap()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.ae.cw.up.j(java.io.File):java.util.Map");
    }

    public up(com.bytedance.sdk.component.r.j.j jVar, boolean z) {
        this.r = jVar;
        this.up = z;
    }

    @Override // com.bytedance.sdk.component.ae.xt
    public void j(Map<String, Object> map, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (!cw || file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (file.exists()) {
            file.delete();
        } else {
            file.getParentFile().mkdirs();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            xt.invoke(null, new com.bytedance.sdk.component.ae.j.xt().j(map, this.r, this.up), fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            vl.xt("XmlReader", "write: to file exception: ".concat(String.valueOf(file)), e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
