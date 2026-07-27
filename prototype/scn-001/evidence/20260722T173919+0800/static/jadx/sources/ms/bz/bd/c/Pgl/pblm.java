package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public final class pblm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24362a;

    static {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c20335", new byte[]{73, 108, 2, 25, Framer.STDOUT_FRAME_PREFIX});
        f24362a = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fdcd86", new byte[]{99, 114, 47, 30, 3});
    }

    public static synchronized String a(Context context) {
        String strC;
        String str;
        String string;
        String strC2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(xt.j(context).getAbsolutePath());
            sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a92395", new byte[]{63}));
            str = f24362a;
            sb.append(str);
            string = sb.toString();
        } catch (Throwable unused) {
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f7511c", new byte[]{39, ei.l, 26, 4, 80, 73, 64, 46, 71, 68, 71, 1, 111, 106, 32, 79, 57, 87, 58, 92});
        }
        if (new File(string).exists() && (strC2 = c(string)) != null && strC2.length() > 0) {
            return strC2;
        }
        InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStreamOpen.read(bArr, 0, 4096);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(string);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.close();
        c(((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "11bcdb", new byte[]{35, 59, 28, 24, Framer.STDIN_REQUEST_FRAME_PREFIX, 53, 101, 71, 100, 115})) + string);
        strC = c(string);
        if (strC != null && strC.length() != 0) {
            if (strC != null) {
            }
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "64e5b8", new byte[]{119, ei.k, 74, 0, 3, 18, 16, 39, 6, 74, 21, ei.k, 74, 0, 3, 18});
            return strC;
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "929bda", new byte[]{58, 39}));
        randomAccessFile.seek(16L);
        randomAccessFile.write(new byte[]{2});
        randomAccessFile.close();
        strC = c(string);
        if (strC != null || strC.length() == 0) {
            strC = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "64e5b8", new byte[]{119, ei.k, 74, 0, 3, 18, 16, 39, 6, 74, 21, ei.k, 74, 0, 3, 18});
        }
        return strC;
    }

    private static String b(BufferedInputStream bufferedInputStream) {
        int i;
        byte[] bArr = new byte[4096];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception unused) {
                com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "89a04e", new byte[]{44, Framer.STDERR_FRAME_PREFIX, 17});
            }
        } while (i >= 4096);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String c(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblm.c(java.lang.String):java.lang.String");
    }
}
