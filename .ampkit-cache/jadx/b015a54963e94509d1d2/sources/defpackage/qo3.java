package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.common.primitives.Ints;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.embedding.android.KeyboardMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class qo3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @ColorInt
    public final Integer f25652c;

    @Nullable
    @ColorInt
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f25655c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;

        private a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.f25653a = i;
            this.f25654b = i2;
            this.f25655c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i10;
            this.k = i11;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), Constants.ACCEPT_TIME_SEPARATOR_SP);
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String strE = lf.e(strArrSplit[i11].trim());
                strE.hashCode();
                switch (strE) {
                    case "italic":
                        i7 = i11;
                        break;
                    case "underline":
                        i8 = i11;
                        break;
                    case "strikeout":
                        i9 = i11;
                        break;
                    case "primarycolour":
                        i3 = i11;
                        break;
                    case "bold":
                        i6 = i11;
                        break;
                    case "name":
                        i = i11;
                        break;
                    case "fontsize":
                        i5 = i11;
                        break;
                    case "borderstyle":
                        i10 = i11;
                        break;
                    case "alignment":
                        i2 = i11;
                        break;
                    case "outlinecolour":
                        i4 = i11;
                        break;
                }
            }
            if (i != -1) {
                return new a(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
            }
            return null;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f25656c = Pattern.compile("\\{([^}]*)\\}");
        private static final Pattern d = Pattern.compile(p54.C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern e = Pattern.compile(p54.C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern f = Pattern.compile("\\\\an(\\d+)");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final PointF f25658b;

        private b(int i, @Nullable PointF pointF) {
            this.f25657a = i;
            this.f25658b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f.matcher(str);
            if (matcher.find()) {
                return qo3.e((String) mf.e(matcher.group(1)));
            }
            return -1;
        }

        public static b b(String str) {
            Matcher matcher = f25656c.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) mf.e(matcher.group(1));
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
                        i = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i, pointF);
        }

        @Nullable
        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = d.matcher(str);
            Matcher matcher2 = e.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    yy1.f("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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
            return new PointF(Float.parseFloat(((String) mf.e(strGroup)).trim()), Float.parseFloat(((String) mf.e(strGroup2)).trim()));
        }

        public static String d(String str) {
            return f25656c.matcher(str).replaceAll("");
        }
    }

    private qo3(String str, int i, @Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.f25650a = str;
        this.f25651b = i;
        this.f25652c = num;
        this.d = num2;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = i2;
    }

    @Nullable
    public static qo3 b(String str, a aVar) {
        mf.a(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), Constants.ACCEPT_TIME_SEPARATOR_SP);
        int length = strArrSplit.length;
        int i = aVar.k;
        if (length != i) {
            yy1.i("SsaStyle", p54.C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f25653a].trim();
            int i2 = aVar.f25654b;
            int iE = i2 != -1 ? e(strArrSplit[i2].trim()) : -1;
            int i3 = aVar.f25655c;
            Integer numH = i3 != -1 ? h(strArrSplit[i3].trim()) : null;
            int i4 = aVar.d;
            Integer numH2 = i4 != -1 ? h(strArrSplit[i4].trim()) : null;
            int i5 = aVar.e;
            float fI = i5 != -1 ? i(strArrSplit[i5].trim()) : -3.4028235E38f;
            int i6 = aVar.f;
            boolean z = i6 != -1 && f(strArrSplit[i6].trim());
            int i7 = aVar.g;
            boolean z2 = i7 != -1 && f(strArrSplit[i7].trim());
            int i8 = aVar.h;
            boolean z3 = i8 != -1 && f(strArrSplit[i8].trim());
            int i9 = aVar.i;
            boolean z4 = i9 != -1 && f(strArrSplit[i9].trim());
            int i10 = aVar.j;
            return new qo3(strTrim, iE, numH, numH2, fI, z, z2, z3, z4, i10 != -1 ? g(strArrSplit[i10].trim()) : -1);
        } catch (RuntimeException e) {
            yy1.j("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    private static boolean c(int i) {
        switch (i) {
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

    private static boolean d(int i) {
        return i == 1 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (c(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        yy1.i("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            yy1.j("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (d(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        yy1.i("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    @Nullable
    @ColorInt
    public static Integer h(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            mf.a(j <= KeyboardMap.kValueMask);
            return Integer.valueOf(Color.argb(Ints.d(((j >> 24) & 255) ^ 255), Ints.d(j & 255), Ints.d((j >> 8) & 255), Ints.d((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            yy1.j("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            yy1.j("SsaStyle", "Failed to parse font size: '" + str + "'", e);
            return -3.4028235E38f;
        }
    }
}
