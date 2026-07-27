package j2;

import android.graphics.PointF;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11434b;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11437c;

        private a(int i6, int i7, int i8) {
            this.f11435a = i6;
            this.f11436b = i7;
            this.f11437c = i8;
        }

        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i6 = -1;
            int i7 = -1;
            for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                String strS0 = s0.S0(strArrSplit[i8].trim());
                strS0.hashCode();
                if (strS0.equals("name")) {
                    i6 = i8;
                } else if (strS0.equals("alignment")) {
                    i7 = i8;
                }
            }
            if (i6 != -1) {
                return new a(i6, i7, strArrSplit.length);
            }
            return null;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f11438c = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f11439d = Pattern.compile(s0.D("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f11440e = Pattern.compile(s0.D("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f11441f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f11443b;

        private b(int i6, PointF pointF) {
            this.f11442a = i6;
            this.f11443b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f11441f.matcher(str);
            if (matcher.find()) {
                return c.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f11438c.matcher(str);
            PointF pointF = null;
            int i6 = -1;
            while (matcher.find()) {
                String str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
                try {
                    PointF pointFC = c(str2);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(str2);
                    if (iA != -1) {
                        i6 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i6, pointF);
        }

        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f11439d.matcher(str);
            Matcher matcher2 = f11440e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    n.f("SsaStyle.Overrides", sb.toString());
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) com.google.android.exoplayer2.util.a.e(strGroup)).trim()), Float.parseFloat(((String) com.google.android.exoplayer2.util.a.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f11438c.matcher(str).replaceAll(HttpUrl.FRAGMENT_ENCODE_SET);
        }
    }

    private c(String str, int i6) {
        this.f11433a = str;
        this.f11434b = i6;
    }

    public static c b(String str, a aVar) {
        com.google.android.exoplayer2.util.a.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i6 = aVar.f11437c;
        if (length != i6) {
            n.h("SsaStyle", s0.D("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i6), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            return new c(strArrSplit[aVar.f11435a].trim(), d(strArrSplit[aVar.f11436b]));
        } catch (RuntimeException e6) {
            StringBuilder sb = new StringBuilder(str.length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            n.i("SsaStyle", sb.toString(), e6);
            return null;
        }
    }

    private static boolean c(int i6) {
        switch (i6) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(String str) {
        try {
            int i6 = Integer.parseInt(str.trim());
            if (c(i6)) {
                return i6;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        n.h("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }
}
