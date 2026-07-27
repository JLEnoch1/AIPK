package n2;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f12409c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f12410a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f12411b = new StringBuilder();

    private void a(d dVar, String str) {
        if (HttpUrl.FRAGMENT_ENCODE_SET.equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f12409c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                dVar.x((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrK0 = s0.K0(str, "\\.");
        String str2 = strArrK0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            dVar.w(str2.substring(0, iIndexOf2));
            dVar.v(str2.substring(iIndexOf2 + 1));
        } else {
            dVar.w(str2);
        }
        if (strArrK0.length > 1) {
            dVar.u((String[]) s0.z0(strArrK0, 1, strArrK0.length));
        }
    }

    private static boolean b(y yVar) {
        int iD = yVar.d();
        int iE = yVar.e();
        byte[] bArrC = yVar.c();
        if (iD + 2 > iE) {
            return false;
        }
        int i6 = iD + 1;
        if (bArrC[iD] != 47) {
            return false;
        }
        int i7 = i6 + 1;
        if (bArrC[i6] != 42) {
            return false;
        }
        while (true) {
            int i8 = i7 + 1;
            if (i8 >= iE) {
                yVar.N(iE - yVar.d());
                return true;
            }
            if (((char) bArrC[i7]) == '*' && ((char) bArrC[i8]) == '/') {
                i7 = i8 + 1;
                iE = i7;
            } else {
                i7 = i8;
            }
        }
    }

    private static boolean c(y yVar) {
        char cJ = j(yVar, yVar.d());
        if (cJ != '\t' && cJ != '\n' && cJ != '\f' && cJ != '\r' && cJ != ' ') {
            return false;
        }
        yVar.N(1);
        return true;
    }

    private static String e(y yVar, StringBuilder sb) {
        boolean z5 = false;
        sb.setLength(0);
        int iD = yVar.d();
        int iE = yVar.e();
        while (iD < iE && !z5) {
            char c6 = (char) yVar.c()[iD];
            if ((c6 < 'A' || c6 > 'Z') && ((c6 < 'a' || c6 > 'z') && !((c6 >= '0' && c6 <= '9') || c6 == '#' || c6 == '-' || c6 == '.' || c6 == '_'))) {
                z5 = true;
            } else {
                iD++;
                sb.append(c6);
            }
        }
        yVar.N(iD - yVar.d());
        return sb.toString();
    }

    static String f(y yVar, StringBuilder sb) {
        m(yVar);
        if (yVar.a() == 0) {
            return null;
        }
        String strE = e(yVar, sb);
        if (!HttpUrl.FRAGMENT_ENCODE_SET.equals(strE)) {
            return strE;
        }
        char cA = (char) yVar.A();
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append(cA);
        return sb2.toString();
    }

    private static String g(y yVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z5 = false;
        while (!z5) {
            int iD = yVar.d();
            String strF = f(yVar, sb);
            if (strF == null) {
                return null;
            }
            if ("}".equals(strF) || ";".equals(strF)) {
                yVar.M(iD);
                z5 = true;
            } else {
                sb2.append(strF);
            }
        }
        return sb2.toString();
    }

    private static String h(y yVar, StringBuilder sb) {
        m(yVar);
        if (yVar.a() < 5 || !"::cue".equals(yVar.x(5))) {
            return null;
        }
        int iD = yVar.d();
        String strF = f(yVar, sb);
        if (strF == null) {
            return null;
        }
        if ("{".equals(strF)) {
            yVar.M(iD);
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        String strK = "(".equals(strF) ? k(yVar) : null;
        if (")".equals(f(yVar, sb))) {
            return strK;
        }
        return null;
    }

    private static void i(y yVar, d dVar, StringBuilder sb) {
        m(yVar);
        String strE = e(yVar, sb);
        if (!HttpUrl.FRAGMENT_ENCODE_SET.equals(strE) && ":".equals(f(yVar, sb))) {
            m(yVar);
            String strG = g(yVar, sb);
            if (strG == null || HttpUrl.FRAGMENT_ENCODE_SET.equals(strG)) {
                return;
            }
            int iD = yVar.d();
            String strF = f(yVar, sb);
            if (!";".equals(strF)) {
                if (!"}".equals(strF)) {
                    return;
                } else {
                    yVar.M(iD);
                }
            }
            if ("color".equals(strE)) {
                dVar.q(com.google.android.exoplayer2.util.e.b(strG));
                return;
            }
            if ("background-color".equals(strE)) {
                dVar.n(com.google.android.exoplayer2.util.e.b(strG));
                return;
            }
            boolean z5 = true;
            if ("ruby-position".equals(strE)) {
                if ("over".equals(strG)) {
                    dVar.t(1);
                    return;
                } else {
                    if ("under".equals(strG)) {
                        dVar.t(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strE)) {
                if (!"all".equals(strG) && !strG.startsWith("digits")) {
                    z5 = false;
                }
                dVar.p(z5);
                return;
            }
            if ("text-decoration".equals(strE)) {
                if ("underline".equals(strG)) {
                    dVar.y(true);
                }
            } else {
                if ("font-family".equals(strE)) {
                    dVar.r(strG);
                    return;
                }
                if ("font-weight".equals(strE)) {
                    if ("bold".equals(strG)) {
                        dVar.o(true);
                    }
                } else if ("font-style".equals(strE) && "italic".equals(strG)) {
                    dVar.s(true);
                }
            }
        }
    }

    private static char j(y yVar, int i6) {
        return (char) yVar.c()[i6];
    }

    private static String k(y yVar) {
        int iD = yVar.d();
        int iE = yVar.e();
        boolean z5 = false;
        while (iD < iE && !z5) {
            int i6 = iD + 1;
            z5 = ((char) yVar.c()[iD]) == ')';
            iD = i6;
        }
        return yVar.x((iD - 1) - yVar.d()).trim();
    }

    static void l(y yVar) {
        while (!TextUtils.isEmpty(yVar.m())) {
        }
    }

    static void m(y yVar) {
        while (true) {
            for (boolean z5 = true; yVar.a() > 0 && z5; z5 = false) {
                if (c(yVar) || b(yVar)) {
                    break;
                }
            }
            return;
        }
    }

    public List d(y yVar) {
        this.f12411b.setLength(0);
        int iD = yVar.d();
        l(yVar);
        this.f12410a.K(yVar.c(), yVar.d());
        this.f12410a.M(iD);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strH = h(this.f12410a, this.f12411b);
            if (strH == null || !"{".equals(f(this.f12410a, this.f12411b))) {
                return arrayList;
            }
            d dVar = new d();
            a(dVar, strH);
            String str = null;
            boolean z5 = false;
            while (!z5) {
                int iD2 = this.f12410a.d();
                String strF = f(this.f12410a, this.f12411b);
                boolean z6 = strF == null || "}".equals(strF);
                if (!z6) {
                    this.f12410a.M(iD2);
                    i(this.f12410a, dVar, this.f12411b);
                }
                str = strF;
                z5 = z6;
            }
            if ("}".equals(str)) {
                arrayList.add(dVar);
            }
        }
    }
}
