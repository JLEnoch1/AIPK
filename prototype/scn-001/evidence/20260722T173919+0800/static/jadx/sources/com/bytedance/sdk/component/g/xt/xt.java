package com.bytedance.sdk.component.g.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends r {
    public File j;
    public File xt;

    public xt(vl vlVar) {
        super(vlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long ae(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get(Headers.KEY_CONTENT_RANGE);
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tl(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), "gzip");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        try {
            this.j.delete();
        } catch (Throwable unused) {
        }
        try {
            this.xt.delete();
        } catch (Throwable unused2) {
        }
    }

    public void j(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.j = new File(str, str2);
        this.xt = new File(str, str2 + ".temp");
    }

    public void j(final com.bytedance.sdk.component.g.j.j jVar) {
        File file = this.j;
        if (file == null || this.xt == null) {
            if (jVar != null) {
                jVar.j(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.j.length() != 0 && jVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.g.xt xtVar = new com.bytedance.sdk.component.g.xt(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            xtVar.j(this.j);
            jVar.j(this, xtVar);
            return;
        }
        long length = this.xt.length();
        final long j = length >= 0 ? length : 0L;
        ws.j jVar2 = new ws.j();
        jVar2.j((Object) xt());
        xt(Headers.KEY_RANGE, "bytes=" + j + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (TextUtils.isEmpty(this.m)) {
            jVar.j(this, new IOException("Url is Empty"));
            return;
        }
        try {
            jVar2.j(this.m);
            j(jVar2);
            this.cw.j(jVar2.j().xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bytedance.sdk.component.g.xt.xt.1
                @Override // com.bytedance.sdk.component.xt.j.cw
                public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar2, IOException iOException) {
                    com.bytedance.sdk.component.g.j.j jVar3 = jVar;
                    if (jVar3 != null) {
                        jVar3.j(xt.this, iOException);
                    }
                    xt.this.up();
                }

                /* JADX WARN: Removed duplicated region for block: B:125:0x0183 A[EDGE_INSN: B:125:0x0183->B:63:0x0183 BREAK  A[LOOP:1: B:51:0x014e->B:62:0x017f], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:53:0x0158 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0188 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01d4 A[Catch: all -> 0x0204, TryCatch #4 {all -> 0x0204, blocks: (B:45:0x012f, B:47:0x013d, B:49:0x0141, B:50:0x0147, B:51:0x014e, B:53:0x0158, B:55:0x0166, B:60:0x0173, B:65:0x0188, B:68:0x0194, B:70:0x019e, B:72:0x01aa, B:74:0x01b6, B:75:0x01c5, B:76:0x01d4, B:80:0x01f0), top: B:114:0x012f }] */
                /* JADX WARN: Removed duplicated region for block: B:78:0x01ed  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
                @Override // com.bytedance.sdk.component.xt.j.cw
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onResponse(com.bytedance.sdk.component.xt.j.xt r21, com.bytedance.sdk.component.xt.j.av r22) throws java.io.IOException {
                    /*
                        Method dump skipped, instruction units count: 570
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.g.xt.xt.AnonymousClass1.onResponse(com.bytedance.sdk.component.xt.j.xt, com.bytedance.sdk.component.xt.j.av):void");
                }
            });
        } catch (IllegalArgumentException unused) {
            jVar.j(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0218 A[EDGE_INSN: B:201:0x0218->B:88:0x0218 BREAK  A[LOOP:1: B:72:0x01d9->B:85:0x020e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021d A[Catch: all -> 0x0215, TryCatch #11 {all -> 0x0215, blocks: (B:76:0x01ef, B:78:0x01f7, B:83:0x0202, B:90:0x021d, B:98:0x0235, B:100:0x023d, B:102:0x0247, B:104:0x0251, B:108:0x025d, B:112:0x0274, B:116:0x0288, B:95:0x022b), top: B:187:0x01ef }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022b A[Catch: all -> 0x0215, TryCatch #11 {all -> 0x0215, blocks: (B:76:0x01ef, B:78:0x01f7, B:83:0x0202, B:90:0x021d, B:98:0x0235, B:100:0x023d, B:102:0x0247, B:104:0x0251, B:108:0x025d, B:112:0x0274, B:116:0x0288, B:95:0x022b), top: B:187:0x01ef }] */
    @Override // com.bytedance.sdk.component.g.xt.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.g.xt j() {
        /*
            Method dump skipped, instruction units count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.g.xt.xt.j():com.bytedance.sdk.component.g.xt");
    }
}
