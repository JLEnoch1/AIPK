package n2;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import e2.b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n2.f;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f12434a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f12435b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f12436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f12437d;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Comparator f12438c = new Comparator() { // from class: n2.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f.b.e((f.b) obj, (f.b) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f12439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12440b;

        private b(c cVar, int i6) {
            this.f12439a = cVar;
            this.f12440b = i6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(b bVar, b bVar2) {
            return Integer.compare(bVar.f12439a.f12442b, bVar2.f12439a.f12442b);
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set f12444d;

        private c(String str, int i6, String str2, Set set) {
            this.f12442b = i6;
            this.f12441a = str;
            this.f12443c = str2;
            this.f12444d = set;
        }

        public static c a(String str, int i6) {
            String str2;
            String strTrim = str.trim();
            com.google.android.exoplayer2.util.a.a(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = HttpUrl.FRAGMENT_ENCODE_SET;
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrK0 = s0.K0(strTrim, "\\.");
            String str3 = strArrK0[0];
            HashSet hashSet = new HashSet();
            for (int i7 = 1; i7 < strArrK0.length; i7++) {
                hashSet.add(strArrK0[i7]);
            }
            return new c(str3, i6, str2, hashSet);
        }

        public static c b() {
            return new c(HttpUrl.FRAGMENT_ENCODE_SET, 0, HttpUrl.FRAGMENT_ENCODE_SET, Collections.emptySet());
        }
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n2.d f12446b;

        public d(int i6, n2.d dVar) {
            this.f12445a = i6;
            this.f12446b = dVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Integer.compare(this.f12445a, dVar.f12445a);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f12449c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f12447a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f12448b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12450d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f12451e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12452f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12453g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f12454h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12455i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f12456j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12457k = Integer.MIN_VALUE;

        private static float b(float f6, int i6) {
            if (f6 == -3.4028235E38f || i6 != 0 || (f6 >= 0.0f && f6 <= 1.0f)) {
                return f6 != -3.4028235E38f ? f6 : i6 == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static Layout.Alignment c(int i6) {
            if (i6 != 1) {
                if (i6 == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            StringBuilder sb = new StringBuilder(34);
                            sb.append("Unknown textAlignment: ");
                            sb.append(i6);
                            n.h("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float d(int i6, float f6) {
            if (i6 == 0) {
                return 1.0f - f6;
            }
            if (i6 == 1) {
                return f6 <= 0.5f ? f6 * 2.0f : (1.0f - f6) * 2.0f;
            }
            if (i6 == 2) {
                return f6;
            }
            throw new IllegalStateException(String.valueOf(i6));
        }

        private static float e(int i6) {
            if (i6 != 4) {
                return i6 != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int f(int i6) {
            if (i6 == 1) {
                return 0;
            }
            if (i6 == 3) {
                return 2;
            }
            if (i6 != 4) {
                return i6 != 5 ? 1 : 2;
            }
            return 0;
        }

        public n2.e a() {
            return new n2.e(g().a(), this.f12447a, this.f12448b);
        }

        public b.C0158b g() {
            float fE = this.f12454h;
            if (fE == -3.4028235E38f) {
                fE = e(this.f12450d);
            }
            int iF = this.f12455i;
            if (iF == Integer.MIN_VALUE) {
                iF = f(this.f12450d);
            }
            b.C0158b c0158bP = new b.C0158b().n(c(this.f12450d)).h(b(this.f12451e, this.f12452f), this.f12452f).i(this.f12453g).j(fE).k(iF).l(Math.min(this.f12456j, d(iF, fE))).p(this.f12457k);
            CharSequence charSequence = this.f12449c;
            if (charSequence != null) {
                c0158bP.m(charSequence);
            }
            return c0158bP;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f12436c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f12437d = Collections.unmodifiableMap(map2);
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, Set set, int i6, int i7) {
        Object foregroundColorSpan;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = f12436c;
            if (map.containsKey(str)) {
                foregroundColorSpan = new ForegroundColorSpan(((Integer) map.get(str)).intValue());
            } else {
                Map map2 = f12437d;
                if (map2.containsKey(str)) {
                    foregroundColorSpan = new BackgroundColorSpan(((Integer) map2.get(str)).intValue());
                }
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i6, i7, 33);
        }
    }

    private static void b(String str, SpannableStringBuilder spannableStringBuilder) {
        char c6;
        str.hashCode();
        switch (str) {
            case "gt":
                c6 = '>';
                break;
            case "lt":
                c6 = '<';
                break;
            case "amp":
                c6 = '&';
                break;
            case "nbsp":
                c6 = ' ';
                break;
            default:
                StringBuilder sb = new StringBuilder(str.length() + 33);
                sb.append("ignoring unsupported entity: '&");
                sb.append(str);
                sb.append(";'");
                n.h("WebvttCueParser", sb.toString());
                return;
        }
        spannableStringBuilder.append(c6);
    }

    private static void c(SpannableStringBuilder spannableStringBuilder, String str, c cVar, List list, List list2) {
        int i6 = i(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.f12438c);
        int i7 = cVar.f12442b;
        int length = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            if ("rt".equals(((b) arrayList.get(i8)).f12439a.f12441a)) {
                b bVar = (b) arrayList.get(i8);
                int iG = g(i(list2, str, bVar.f12439a), i6, 1);
                int i9 = bVar.f12439a.f12442b - length;
                int i10 = bVar.f12440b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i9, i10);
                spannableStringBuilder.delete(i9, i10);
                spannableStringBuilder.setSpan(new i2.b(charSequenceSubSequence.toString(), iG), i7, i9, 33);
                length += charSequenceSubSequence.length();
                i7 = i9;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d A[LOOP:0: B:47:0x0097->B:49:0x009d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void d(String str, c cVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i6;
        int length;
        int i7;
        List listH;
        Object styleSpan;
        i6 = cVar.f12442b;
        length = spannableStringBuilder.length();
        String str2 = cVar.f12441a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                listH = h(list2, str, cVar);
                for (i7 = 0; i7 < listH.size(); i7++) {
                    e(spannableStringBuilder, ((d) listH.get(i7)).f12446b, i6, length);
                }
                break;
            case "b":
                styleSpan = new StyleSpan(1);
                spannableStringBuilder.setSpan(styleSpan, i6, length, 33);
                listH = h(list2, str, cVar);
                while (i7 < listH.size()) {
                }
                break;
            case "c":
                a(spannableStringBuilder, cVar.f12444d, i6, length);
                listH = h(list2, str, cVar);
                while (i7 < listH.size()) {
                }
                break;
            case "i":
                styleSpan = new StyleSpan(2);
                spannableStringBuilder.setSpan(styleSpan, i6, length, 33);
                listH = h(list2, str, cVar);
                while (i7 < listH.size()) {
                }
                break;
            case "u":
                styleSpan = new UnderlineSpan();
                spannableStringBuilder.setSpan(styleSpan, i6, length, 33);
                listH = h(list2, str, cVar);
                while (i7 < listH.size()) {
                }
                break;
            case "ruby":
                c(spannableStringBuilder, str, cVar, list, list2);
                listH = h(list2, str, cVar);
                while (i7 < listH.size()) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void e(SpannableStringBuilder spannableStringBuilder, n2.d dVar, int i6, int i7) {
        Object absoluteSizeSpan;
        if (dVar == null) {
            return;
        }
        if (dVar.i() != -1) {
            i2.c.a(spannableStringBuilder, new StyleSpan(dVar.i()), i6, i7, 33);
        }
        if (dVar.l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i6, i7, 33);
        }
        if (dVar.m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i6, i7, 33);
        }
        if (dVar.k()) {
            i2.c.a(spannableStringBuilder, new ForegroundColorSpan(dVar.c()), i6, i7, 33);
        }
        if (dVar.j()) {
            i2.c.a(spannableStringBuilder, new BackgroundColorSpan(dVar.a()), i6, i7, 33);
        }
        if (dVar.d() != null) {
            i2.c.a(spannableStringBuilder, new TypefaceSpan(dVar.d()), i6, i7, 33);
        }
        int iF = dVar.f();
        if (iF == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) dVar.e(), true);
        } else {
            if (iF != 2) {
                if (iF == 3) {
                    absoluteSizeSpan = new RelativeSizeSpan(dVar.e() / 100.0f);
                }
                if (dVar.b()) {
                    return;
                }
                spannableStringBuilder.setSpan(new i2.a(), i6, i7, 33);
                return;
            }
            absoluteSizeSpan = new RelativeSizeSpan(dVar.e());
        }
        i2.c.a(spannableStringBuilder, absoluteSizeSpan, i6, i7, 33);
        if (dVar.b()) {
        }
    }

    private static int f(String str, int i6) {
        int iIndexOf = str.indexOf(62, i6);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int g(int i6, int i7, int i8) {
        if (i6 != -1) {
            return i6;
        }
        if (i7 != -1) {
            return i7;
        }
        if (i8 != -1) {
            return i8;
        }
        throw new IllegalArgumentException();
    }

    private static List h(List list, String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            n2.d dVar = (n2.d) list.get(i6);
            int iH = dVar.h(str, cVar.f12441a, cVar.f12444d, cVar.f12443c);
            if (iH > 0) {
                arrayList.add(new d(iH, dVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int i(List list, String str, c cVar) {
        List listH = h(list, str, cVar);
        for (int i6 = 0; i6 < listH.size(); i6++) {
            n2.d dVar = ((d) listH.get(i6)).f12446b;
            if (dVar.g() != -1) {
                return dVar.g();
            }
        }
        return -1;
    }

    private static String j(String str) {
        String strTrim = str.trim();
        com.google.android.exoplayer2.util.a.a(!strTrim.isEmpty());
        return s0.L0(strTrim, "[ \\.]")[0];
    }

    private static boolean k(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    static e2.b l(CharSequence charSequence) {
        e eVar = new e();
        eVar.f12449c = charSequence;
        return eVar.g().a();
    }

    public static n2.e m(y yVar, List list) {
        String strM = yVar.m();
        if (strM == null) {
            return null;
        }
        Pattern pattern = f12434a;
        Matcher matcher = pattern.matcher(strM);
        if (matcher.matches()) {
            return n(null, matcher, yVar, list);
        }
        String strM2 = yVar.m();
        if (strM2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strM2);
        if (matcher2.matches()) {
            return n(strM.trim(), matcher2, yVar, list);
        }
        return null;
    }

    private static n2.e n(String str, Matcher matcher, y yVar, List list) {
        e eVar = new e();
        try {
            eVar.f12447a = i.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(1)));
            eVar.f12448b = i.d((String) com.google.android.exoplayer2.util.a.e(matcher.group(2)));
            p((String) com.google.android.exoplayer2.util.a.e(matcher.group(3)), eVar);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String strM = yVar.m();
                if (TextUtils.isEmpty(strM)) {
                    eVar.f12449c = q(str, sb.toString(), list);
                    return eVar.a();
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strM.trim());
            }
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            n.h("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    static b.C0158b o(String str) {
        e eVar = new e();
        p(str, eVar);
        return eVar.g();
    }

    private static void p(String str, e eVar) {
        Matcher matcher = f12435b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(1));
            String str3 = (String) com.google.android.exoplayer2.util.a.e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    s(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.f12450d = v(str3);
                } else if ("position".equals(str2)) {
                    u(str3, eVar);
                } else if ("size".equals(str2)) {
                    eVar.f12456j = i.c(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.f12457k = w(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    n.h("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                n.h("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    static SpannedString q(String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 < str2.length()) {
            char cCharAt = str2.charAt(i6);
            if (cCharAt == '&') {
                i6++;
                int iIndexOf = str2.indexOf(59, i6);
                int iIndexOf2 = str2.indexOf(32, i6);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    b(str2.substring(i6, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i6 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i6++;
            } else {
                int iF = i6 + 1;
                if (iF < str2.length()) {
                    boolean z5 = str2.charAt(iF) == '/';
                    iF = f(str2, iF);
                    int i7 = iF - 2;
                    boolean z6 = str2.charAt(i7) == '/';
                    int i8 = i6 + (z5 ? 2 : 1);
                    if (!z6) {
                        i7 = iF - 1;
                    }
                    String strSubstring = str2.substring(i8, i7);
                    if (!strSubstring.trim().isEmpty()) {
                        String strJ = j(strSubstring);
                        if (k(strJ)) {
                            if (z5) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    d(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.f12441a.equals(strJ)) {
                                        break;
                                    }
                                }
                            } else if (!z6) {
                                arrayDeque.push(c.a(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i6 = iF;
            }
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, c.b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int r(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                n.h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static void s(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f12453g = r(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            eVar.f12451e = i.c(str);
            eVar.f12452f = 0;
        } else {
            eVar.f12451e = Integer.parseInt(str);
            eVar.f12452f = 1;
        }
    }

    private static int t(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                n.h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static void u(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.f12455i = t(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.f12454h = i.c(str);
    }

    private static int v(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                n.h("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    private static int w(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        n.h("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }
}
