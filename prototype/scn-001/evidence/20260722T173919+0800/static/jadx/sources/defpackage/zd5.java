package defpackage;

import com.ss.android.socialbase.downloader.jy.j;

/* JADX INFO: loaded from: classes5.dex */
public class zd5 {
    public static int a(int i, int i2) {
        return (i2 <= 0 || i2 >= 100 || !d(i)) ? i2 : (int) (Math.sqrt(i2) * 10.0d);
    }

    public static long b(int i, long j, long j2) {
        if (!d(i)) {
            return j;
        }
        if (j <= 0) {
            return 0L;
        }
        return j2 <= 0 ? j : (j2 * ((long) a(i, (int) ((j * 100) / j2)))) / 100;
    }

    public static ji5 c(ji5 ji5Var) {
        if (ji5Var != null && d((int) ji5Var.f23088a)) {
            ji5Var.d = b((int) ji5Var.f23088a, ji5Var.d, ji5Var.f23090c);
        }
        return ji5Var;
    }

    private static boolean d(int i) {
        return j.j(i).j("pause_optimise_pretend_download_percent_switch", 0) == 1 && j.j(i).j("pause_optimise_switch", 0) == 1;
    }
}
