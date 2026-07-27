package defpackage;

import android.content.Context;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class kz4 {
    public static void a() throws Throwable {
        List<cw> listO = a.L().o(ij5.getContext());
        if (listO == null || listO.size() <= 0) {
            return;
        }
        for (int i = 0; i < listO.size(); i++) {
            cw cwVar = listO.get(i);
            File file = new File(cwVar.vl(), cwVar.jy());
            long jLastModified = file.lastModified();
            long j = ((long) j.j(cwVar.ae()).j("download_file_expire_hours", 0)) * 3600000;
            if (j <= 0) {
                j = 604800000;
            }
            if (file.isFile() && file.exists() && System.currentTimeMillis() - jLastModified >= j) {
                c(file);
                ae.xt(ij5.getContext()).oq(cwVar.ae());
            }
        }
    }

    public static void b(Context context) {
        File externalCacheDir;
        if (context == null || (externalCacheDir = context.getExternalCacheDir()) == null) {
            return;
        }
        try {
            d(externalCacheDir.getPath());
        } catch (Exception e) {
            vl.j(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(java.io.File r3) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            java.lang.String r0 = "1"
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Exception -> L13 java.lang.Throwable -> L2c
            r1.write(r0)     // Catch: java.lang.Exception -> L13 java.lang.Throwable -> L2c
            r1.close()     // Catch: java.lang.Exception -> L13 java.lang.Throwable -> L2c
            goto L28
        L13:
            r0 = move-exception
            goto L1b
        L15:
            r3 = move-exception
            goto L2e
        L17:
            r1 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
        L1b:
            com.bytedance.sdk.component.utils.vl.j(r0)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L28
            r1.close()     // Catch: java.lang.Exception -> L24
            goto L28
        L24:
            r0 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r0)
        L28:
            r3.delete()
            return
        L2c:
            r3 = move-exception
            r0 = r1
        L2e:
            if (r0 == 0) goto L38
            r0.close()     // Catch: java.lang.Exception -> L34
            goto L38
        L34:
            r0 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r0)
        L38:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz4.c(java.io.File):void");
    }

    private static void d(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            String[] list = file.list();
            if (list == null) {
                return;
            }
            for (String str2 : list) {
                if (str2 != null) {
                    String str3 = File.separator;
                    String str4 = str.endsWith(str3) ? str + str2 : str + str3 + str2;
                    File file2 = new File(str4);
                    if (file2.isFile()) {
                        file2.delete();
                    }
                    if (file2.isDirectory()) {
                        d(str4);
                    }
                }
            }
            file.delete();
        }
    }

    public static void e() throws Throwable {
        List listXt = ae.xt(ij5.getContext()).xt("application/vnd.android.package-archive");
        if (listXt == null || listXt.isEmpty()) {
            return;
        }
        for (int i = 0; i < listXt.size(); i++) {
            cw cwVar = (cw) listXt.get(i);
            if (cwVar != null) {
                String str = cwVar.qv() + File.separator + cwVar.tl();
                File file = new File(str);
                if (file.exists()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    long j = ((long) j.j(cwVar.ae()).j("download_complete_file_expire_hours", 0)) * 3600000;
                    if (j <= 0) {
                        j = 604800000;
                    }
                    boolean z = true;
                    if (jCurrentTimeMillis < j && !wa5.B(ij5.getContext(), str)) {
                        z = false;
                    }
                    if (z) {
                        c(file);
                    }
                }
            }
        }
    }
}
