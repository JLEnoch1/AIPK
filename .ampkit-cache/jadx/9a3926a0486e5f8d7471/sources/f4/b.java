package f4;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.secret.prettyhezi.Cache.g;
import com.secret.prettyhezi.IfiGsMFRT;
import com.secret.prettyhezi.MainApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.NavigableSet;
import q2.o;
import r2.b;
import r2.c;
import r2.j;
import r2.m;
import r2.n;
import r2.r;
import r2.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f10101a;

    public static s a(Context context) {
        if (f10101a == null) {
            f10101a = new s(b(context), new r(((long) IfiGsMFRT.T0()) * 1073741824), new z0.c(context));
        }
        return f10101a;
    }

    public static File b(Context context) {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append(context.getFilesDir().getAbsolutePath());
        sb.append(str);
        sb.append("hlsCache");
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static boolean c(String str, Context context) {
        s sVarA = a(context);
        n nVarD = sVarA.d(str);
        if (nVarD == null) {
            return false;
        }
        long jA = m.a(nVarD);
        long j6 = 0;
        if (jA <= 0) {
            return false;
        }
        Log.e("isCached", str + " contentLen:  " + jA);
        NavigableSet navigableSetN = sVarA.n(str);
        if (navigableSetN == null || navigableSetN.size() == 0) {
            return false;
        }
        Iterator it = navigableSetN.iterator();
        while (it.hasNext()) {
            j6 += ((j) it.next()).f13206c;
        }
        Log.e("isCached", str + " contentLen:  " + jA + "  cached: " + j6);
        return j6 == jA;
    }

    public static long d(String str, OutputStream outputStream) {
        s sVarA = a(MainApplication.f6868r);
        r2.c cVarB = new c.C0211c().d(sVarA).g(new b1.b(g.DownloadClient(), "ExoplayerDownload")).f(new b.C0210b().c(sVarA).b(1048576).d(Long.MAX_VALUE)).a();
        try {
            try {
                long jB = cVarB.b(new o(Uri.parse(str)));
                if (jB < 0) {
                    return -1L;
                }
                byte[] bArr = new byte[20480];
                while (true) {
                    int i6 = cVarB.read(bArr, 0, 20480);
                    if (i6 == -1) {
                        cVarB.close();
                        outputStream.close();
                        return jB;
                    }
                    outputStream.write(bArr, 0, i6);
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            outputStream.close();
        }
        return -1L;
    }

    public static long e(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        try {
            return d(str, new FileOutputStream(str2));
        } catch (Exception unused) {
            return -1L;
        }
    }
}
