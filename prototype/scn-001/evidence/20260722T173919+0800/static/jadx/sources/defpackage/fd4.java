package defpackage;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class fd4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f20776c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f20777a = new cq2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f20778b = new StringBuilder();

    private void a(gd4 gd4Var, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f20776c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                gd4Var.z((String) mf.e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrW0 = p54.W0(str, "\\.");
        String str2 = strArrW0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            gd4Var.y(str2.substring(0, iIndexOf2));
            gd4Var.x(str2.substring(iIndexOf2 + 1));
        } else {
            gd4Var.y(str2);
        }
        if (strArrW0.length > 1) {
            gd4Var.w((String[]) p54.K0(strArrW0, 1, strArrW0.length));
        }
    }

    private static boolean b(cq2 cq2Var) {
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        byte[] bArrE = cq2Var.e();
        if (iF + 2 > iG) {
            return false;
        }
        int i = iF + 1;
        if (bArrE[iF] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (bArrE[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iG) {
                cq2Var.T(iG - cq2Var.f());
                return true;
            }
            if (((char) bArrE[i2]) == '*' && ((char) bArrE[i3]) == '/') {
                i2 = i3 + 1;
                iG = i2;
            } else {
                i2 = i3;
            }
        }
    }

    private static boolean c(cq2 cq2Var) {
        char cK = k(cq2Var, cq2Var.f());
        if (cK != '\t' && cK != '\n' && cK != '\f' && cK != '\r' && cK != ' ') {
            return false;
        }
        cq2Var.T(1);
        return true;
    }

    private static void e(String str, gd4 gd4Var) {
        Matcher matcher = d.matcher(lf.e(str));
        if (!matcher.matches()) {
            yy1.i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) mf.e(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                gd4Var.t(3);
                break;
            case "em":
                gd4Var.t(2);
                break;
            case "px":
                gd4Var.t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        gd4Var.s(Float.parseFloat((String) mf.e(matcher.group(1))));
    }

    private static String f(cq2 cq2Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        while (iF < iG && !z) {
            char c2 = (char) cq2Var.e()[iF];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                iF++;
                sb.append(c2);
            }
        }
        cq2Var.T(iF - cq2Var.f());
        return sb.toString();
    }

    @Nullable
    static String g(cq2 cq2Var, StringBuilder sb) {
        n(cq2Var);
        if (cq2Var.a() == 0) {
            return null;
        }
        String strF = f(cq2Var, sb);
        if (!"".equals(strF)) {
            return strF;
        }
        return "" + ((char) cq2Var.F());
    }

    @Nullable
    private static String h(cq2 cq2Var, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iF = cq2Var.f();
            String strG = g(cq2Var, sb);
            if (strG == null) {
                return null;
            }
            if ("}".equals(strG) || ";".equals(strG)) {
                cq2Var.S(iF);
                z = true;
            } else {
                sb2.append(strG);
            }
        }
        return sb2.toString();
    }

    @Nullable
    private static String i(cq2 cq2Var, StringBuilder sb) {
        n(cq2Var);
        if (cq2Var.a() < 5 || !"::cue".equals(cq2Var.C(5))) {
            return null;
        }
        int iF = cq2Var.f();
        String strG = g(cq2Var, sb);
        if (strG == null) {
            return null;
        }
        if ("{".equals(strG)) {
            cq2Var.S(iF);
            return "";
        }
        String strL = "(".equals(strG) ? l(cq2Var) : null;
        if (")".equals(g(cq2Var, sb))) {
            return strL;
        }
        return null;
    }

    private static void j(cq2 cq2Var, gd4 gd4Var, StringBuilder sb) {
        n(cq2Var);
        String strF = f(cq2Var, sb);
        if (!"".equals(strF) && Constants.COLON_SEPARATOR.equals(g(cq2Var, sb))) {
            n(cq2Var);
            String strH = h(cq2Var, sb);
            if (strH == null || "".equals(strH)) {
                return;
            }
            int iF = cq2Var.f();
            String strG = g(cq2Var, sb);
            if (!";".equals(strG)) {
                if (!"}".equals(strG)) {
                    return;
                } else {
                    cq2Var.S(iF);
                }
            }
            if (RemoteMessageConst.Notification.COLOR.equals(strF)) {
                gd4Var.q(jz.b(strH));
                return;
            }
            if ("background-color".equals(strF)) {
                gd4Var.n(jz.b(strH));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(strF)) {
                if ("over".equals(strH)) {
                    gd4Var.v(1);
                    return;
                } else {
                    if ("under".equals(strH)) {
                        gd4Var.v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strF)) {
                if (!"all".equals(strH) && !strH.startsWith("digits")) {
                    z = false;
                }
                gd4Var.p(z);
                return;
            }
            if ("text-decoration".equals(strF)) {
                if ("underline".equals(strH)) {
                    gd4Var.A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strF)) {
                gd4Var.r(strH);
                return;
            }
            if ("font-weight".equals(strF)) {
                if ("bold".equals(strH)) {
                    gd4Var.o(true);
                }
            } else if ("font-style".equals(strF)) {
                if ("italic".equals(strH)) {
                    gd4Var.u(true);
                }
            } else if ("font-size".equals(strF)) {
                e(strH, gd4Var);
            }
        }
    }

    private static char k(cq2 cq2Var, int i) {
        return (char) cq2Var.e()[i];
    }

    private static String l(cq2 cq2Var) {
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        boolean z = false;
        while (iF < iG && !z) {
            int i = iF + 1;
            z = ((char) cq2Var.e()[iF]) == ')';
            iF = i;
        }
        return cq2Var.C((iF - 1) - cq2Var.f()).trim();
    }

    static void m(cq2 cq2Var) {
        while (!TextUtils.isEmpty(cq2Var.q())) {
        }
    }

    static void n(cq2 cq2Var) {
        while (true) {
            for (boolean z = true; cq2Var.a() > 0 && z; z = false) {
                if (c(cq2Var) || b(cq2Var)) {
                    break;
                }
            }
            return;
        }
    }

    public List<gd4> d(cq2 cq2Var) {
        this.f20778b.setLength(0);
        int iF = cq2Var.f();
        m(cq2Var);
        this.f20777a.Q(cq2Var.e(), cq2Var.f());
        this.f20777a.S(iF);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strI = i(this.f20777a, this.f20778b);
            if (strI == null) {
                return arrayList;
            }
            if (!"{".equals(g(this.f20777a, this.f20778b))) {
                return arrayList;
            }
            gd4 gd4Var = new gd4();
            a(gd4Var, strI);
            String str = null;
            boolean z = false;
            while (!z) {
                int iF2 = this.f20777a.f();
                String strG = g(this.f20777a, this.f20778b);
                boolean z2 = strG == null || "}".equals(strG);
                if (!z2) {
                    this.f20777a.S(iF2);
                    j(this.f20777a, gd4Var, this.f20778b);
                }
                str = strG;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(gd4Var);
            }
        }
    }
}
