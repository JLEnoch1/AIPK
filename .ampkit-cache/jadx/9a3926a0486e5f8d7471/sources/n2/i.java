package n2;

import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f12460a = Pattern.compile("^NOTE([ \t].*)?$");

    public static Matcher a(y yVar) {
        String strM;
        while (true) {
            String strM2 = yVar.m();
            if (strM2 == null) {
                return null;
            }
            if (f12460a.matcher(strM2).matches()) {
                do {
                    strM = yVar.m();
                    if (strM != null) {
                    }
                } while (!strM.isEmpty());
            } else {
                Matcher matcher = f.f12434a.matcher(strM2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(y yVar) {
        String strM = yVar.m();
        return strM != null && strM.startsWith("WEBVTT");
    }

    public static float c(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrL0 = s0.L0(str, "\\.");
        long j6 = 0;
        for (String str2 : s0.K0(strArrL0[0], ":")) {
            j6 = (j6 * 60) + Long.parseLong(str2);
        }
        long j7 = j6 * 1000;
        if (strArrL0.length == 2) {
            j7 += Long.parseLong(strArrL0[1]);
        }
        return j7 * 1000;
    }

    public static void e(y yVar) {
        int iD = yVar.d();
        if (b(yVar)) {
            return;
        }
        yVar.M(iD);
        String strValueOf = String.valueOf(yVar.m());
        throw new f1(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "));
    }
}
