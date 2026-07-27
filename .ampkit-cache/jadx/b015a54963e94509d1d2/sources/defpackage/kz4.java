package defpackage;

import android.content.Context;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import java.io.File;
import java.io.FileOutputStream;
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
    */
    public static void c(File file) throws Throwable {
        FileOutputStream fileOutputStream;
        Exception e;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write("1".getBytes());
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    vl.j(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            vl.j(e3);
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        vl.j(e4);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            fileOutputStream = null;
            e = e5;
        } catch (Throwable th2) {
            th = th2;
            if (fileOutputStream2 != null) {
            }
            throw th;
        }
        file.delete();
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
