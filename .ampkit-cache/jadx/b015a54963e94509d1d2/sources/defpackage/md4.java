package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class md4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f24175a = Pattern.compile("^NOTE([ \t].*)?$");

    @Nullable
    public static Matcher a(cq2 cq2Var) {
        String strQ;
        while (true) {
            String strQ2 = cq2Var.q();
            if (strQ2 == null) {
                return null;
            }
            if (f24175a.matcher(strQ2).matches()) {
                do {
                    strQ = cq2Var.q();
                    if (strQ != null) {
                    }
                } while (!strQ.isEmpty());
            } else {
                Matcher matcher = id4.f22182a.matcher(strQ2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(cq2 cq2Var) {
        String strQ = cq2Var.q();
        return strQ != null && strQ.startsWith("WEBVTT");
    }

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) throws NumberFormatException {
        String[] strArrX0 = p54.X0(str, "\\.");
        long j = 0;
        for (String str2 : p54.W0(strArrX0[0], Constants.COLON_SEPARATOR)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrX0.length == 2) {
            j2 += Long.parseLong(strArrX0[1]);
        }
        return j2 * 1000;
    }

    public static void e(cq2 cq2Var) throws ParserException {
        int iF = cq2Var.f();
        if (b(cq2Var)) {
            return;
        }
        cq2Var.S(iF);
        throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + cq2Var.q(), null);
    }
}
