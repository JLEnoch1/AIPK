package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.utils.vl;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class zy4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f28816a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f28818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f28819c;
        private long d;
        private String e;

        private b() {
        }
    }

    public static int a(String str, File file) {
        return b(str, file, null);
    }

    public static int b(String str, File file, fl5 fl5Var) {
        int i;
        long j;
        String strH;
        if (str == null || str.length() == 0) {
            return 2;
        }
        try {
            if (fl5Var != null) {
                if (fl5Var.j() <= 0) {
                    try {
                        fl5Var.xt();
                    } catch (Throwable unused) {
                    }
                    return 5;
                }
            } else if (file == null || !file.exists()) {
                return 5;
            }
            try {
                b bVarC = c(str);
                if (bVarC == null) {
                    i = -1;
                    j = -1;
                } else {
                    if (bVarC.f28817a > 1) {
                        return 3;
                    }
                    i = bVarC.f28819c;
                    j = bVarC.d;
                }
                b bVarC2 = null;
                try {
                    strH = fl5Var != null ? h(fl5Var, i, j) : l(file, i, j);
                } catch (Throwable th) {
                    vl.j(th);
                    strH = null;
                }
                if (strH != null && strH.length() != 0) {
                    if (bVarC == null || (bVarC.f28817a == 1 && bVarC.f28818b == 1)) {
                        if (strH.equals(str)) {
                            return 0;
                        }
                    } else if (bVarC.e != null) {
                        try {
                            bVarC2 = c(strH);
                        } catch (Throwable unused2) {
                        }
                        if (bVarC2 != null && bVarC.f28819c == bVarC2.f28819c && bVarC.d == bVarC2.d && bVarC.e.equals(bVarC2.e)) {
                            return 0;
                        }
                    }
                    return 1;
                }
                return 6;
            } catch (Throwable unused3) {
                return 4;
            }
        } catch (Throwable unused4) {
            return 99;
        }
    }

    private static b c(String str) throws Exception {
        if (!str.startsWith("ttmd5:")) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        String[] strArrSplit2 = strArrSplit[0].split(Constants.COLON_SEPARATOR);
        b bVar = new b();
        bVar.f28817a = Integer.parseInt(strArrSplit2[1]);
        if (bVar.f28817a > 1) {
            return bVar;
        }
        bVar.f28818b = Integer.parseInt(strArrSplit2[2]);
        String[] strArrSplit3 = strArrSplit2[3].split("g");
        bVar.f28819c = (int) k(strArrSplit3[0]);
        bVar.d = k(strArrSplit3[1]);
        bVar.e = strArrSplit[1];
        return bVar;
    }

    private static String d(int i, long j) {
        return "ttmd5:1:1:" + e(i) + "g" + e(j);
    }

    private static String e(long j) {
        return Long.toHexString((j << 4) + 31);
    }

    public static String f(File file) {
        return g(file, 9, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
    }

    public static String g(File file, int i, long j) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return l(file, i, j);
                }
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return "";
    }

    private static String h(fl5 fl5Var, int i, long j) throws Exception {
        long j2;
        int i2 = i;
        MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
        if (messageDigest == null) {
            return "";
        }
        try {
            long j3 = fl5Var.j();
            long j4 = 0;
            if (i2 <= 0 || j <= 0 || ((long) i2) * j > (8 * j3) / 10) {
                j2 = j3;
                i2 = 1;
            } else {
                j2 = j;
            }
            byte[] bArr = new byte[8192];
            j(fl5Var, messageDigest, bArr, 0L, j2);
            if (i2 > 2) {
                int i3 = i2 - 1;
                long j5 = (j3 - (((long) i2) * j2)) / ((long) i3);
                int i4 = 1;
                while (i4 < i3) {
                    j4 += j2 + j5;
                    j(fl5Var, messageDigest, bArr, j4, j2);
                    i4++;
                    i3 = i3;
                }
            }
            if (i2 > 1) {
                j(fl5Var, messageDigest, bArr, j3 - j2, j2);
            }
            String strI = i(messageDigest.digest());
            if (i2 == 1 && j2 == j3) {
                return strI;
            }
            String str = d(i2, j2) + ";" + strI;
            try {
                fl5Var.xt();
            } catch (Throwable unused) {
            }
            return str;
        } finally {
            try {
                fl5Var.xt();
            } catch (Throwable unused2) {
            }
        }
    }

    private static String i(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        int length = bArr.length;
        int i = length * 2;
        char[] cArr = new char[i];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = bArr[i3 + 0] & 255;
            int i5 = i2 + 1;
            char[] cArr2 = f28816a;
            cArr[i2] = cArr2[i4 >> 4];
            i2 = i5 + 1;
            cArr[i5] = cArr2[i4 & 15];
        }
        return new String(cArr, 0, i);
    }

    private static void j(fl5 fl5Var, MessageDigest messageDigest, byte[] bArr, long j, long j2) throws IOException {
        fl5Var.j(j, j2);
        long j3 = 0;
        while (j3 < j2) {
            int iJ = fl5Var.j(bArr, 0, (int) Math.min(j2 - j3, bArr.length));
            if (iJ <= 0) {
                throw new IOException("updateSample unexpected readCount <= 0, readCount = " + iJ + ", readTotalCount = " + j3 + ", sampleSize = " + j2);
            }
            messageDigest.update(bArr, 0, iJ);
            j3 += (long) iJ;
        }
    }

    private static long k(String str) throws RuntimeException {
        return (Long.parseLong(str, 16) - 31) >> 4;
    }

    private static String l(File file, int i, long j) throws Exception {
        return h(new ra5(file), i, j);
    }
}
