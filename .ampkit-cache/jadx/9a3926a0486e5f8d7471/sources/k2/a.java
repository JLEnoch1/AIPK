package k2;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.y;
import e2.b;
import e2.d;
import e2.f;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f11479q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pattern f11480r = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final StringBuilder f11481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList f11482p;

    public a() {
        super("SubripDecoder");
        this.f11481o = new StringBuilder();
        this.f11482p = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private e2.b C(Spanned spanned, String str) {
        byte b6;
        byte b7;
        b.C0158b c0158bM = new b.C0158b().m(spanned);
        if (str == null) {
            return c0158bM.a();
        }
        switch (str.hashCode()) {
            case -685620710:
                b6 = !str.equals("{\\an1}") ? (byte) -1 : (byte) 0;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    b6 = 6;
                    break;
                }
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    b6 = 3;
                    break;
                }
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    b6 = 1;
                    break;
                }
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    b6 = 7;
                    break;
                }
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    b6 = 4;
                    break;
                }
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    b6 = 2;
                    break;
                }
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    b6 = 8;
                    break;
                }
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    b6 = 5;
                    break;
                }
                break;
        }
        if (b6 == 0 || b6 == 1 || b6 == 2) {
            c0158bM.k(0);
        } else if (b6 == 3 || b6 == 4 || b6 == 5) {
            c0158bM.k(2);
        } else {
            c0158bM.k(1);
        }
        switch (str.hashCode()) {
            case -685620710:
                b7 = !str.equals("{\\an1}") ? (byte) -1 : (byte) 0;
                break;
            case -685620679:
                if (str.equals("{\\an2}")) {
                    b7 = 1;
                    break;
                }
                break;
            case -685620648:
                if (str.equals("{\\an3}")) {
                    b7 = 2;
                    break;
                }
                break;
            case -685620617:
                if (str.equals("{\\an4}")) {
                    b7 = 6;
                    break;
                }
                break;
            case -685620586:
                if (str.equals("{\\an5}")) {
                    b7 = 7;
                    break;
                }
                break;
            case -685620555:
                if (str.equals("{\\an6}")) {
                    b7 = 8;
                    break;
                }
                break;
            case -685620524:
                if (str.equals("{\\an7}")) {
                    b7 = 3;
                    break;
                }
                break;
            case -685620493:
                if (str.equals("{\\an8}")) {
                    b7 = 4;
                    break;
                }
                break;
            case -685620462:
                if (str.equals("{\\an9}")) {
                    b7 = 5;
                    break;
                }
                break;
        }
        if (b7 == 0 || b7 == 1 || b7 == 2) {
            c0158bM.i(2);
        } else if (b7 == 3 || b7 == 4 || b7 == 5) {
            c0158bM.i(0);
        } else {
            c0158bM.i(1);
        }
        return c0158bM.j(D(c0158bM.d())).h(D(c0158bM.c()), 0).a();
    }

    static float D(int i6) {
        if (i6 == 0) {
            return 0.08f;
        }
        if (i6 == 1) {
            return 0.5f;
        }
        if (i6 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long E(Matcher matcher, int i6) {
        String strGroup = matcher.group(i6 + 1);
        long j6 = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(i6 + 2))) * 60 * 1000) + (Long.parseLong((String) com.google.android.exoplayer2.util.a.e(matcher.group(i6 + 3))) * 1000);
        String strGroup2 = matcher.group(i6 + 4);
        if (strGroup2 != null) {
            j6 += Long.parseLong(strGroup2);
        }
        return j6 * 1000;
    }

    private String F(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f11480r.matcher(strTrim);
        int i6 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i6;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, HttpUrl.FRAGMENT_ENCODE_SET);
            i6 += length;
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6 A[PHI: r3 r7
      0x00c6: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v18 java.lang.String) binds: [B:35:0x00c4, B:31:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r7v6 java.lang.String) = (r7v1 java.lang.String), (r7v9 java.lang.String) binds: [B:35:0x00c4, B:31:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // e2.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected f A(byte[] bArr, int i6, boolean z5) {
        String str;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        o oVar = new o();
        y yVar = new y(bArr, i6);
        while (true) {
            String strM = yVar.m();
            int i7 = 0;
            if (strM == null) {
                break;
            }
            if (strM.length() != 0) {
                try {
                    Integer.parseInt(strM);
                    strM = yVar.m();
                } catch (NumberFormatException unused) {
                    str = "Skipping invalid index: ";
                    if (strM.length() == 0) {
                        str2 = new String("Skipping invalid index: ");
                    }
                }
                if (strM == null) {
                    n.h("SubripDecoder", "Unexpected end");
                    break;
                }
                Matcher matcher = f11479q.matcher(strM);
                if (matcher.matches()) {
                    oVar.a(E(matcher, 1));
                    oVar.a(E(matcher, 6));
                    this.f11481o.setLength(0);
                    this.f11482p.clear();
                    while (true) {
                        String strM2 = yVar.m();
                        if (TextUtils.isEmpty(strM2)) {
                            break;
                        }
                        if (this.f11481o.length() > 0) {
                            this.f11481o.append("<br>");
                        }
                        this.f11481o.append(F(strM2, this.f11482p));
                    }
                    Spanned spannedFromHtml = Html.fromHtml(this.f11481o.toString());
                    while (true) {
                        if (i7 >= this.f11482p.size()) {
                            str3 = null;
                            break;
                        }
                        str3 = (String) this.f11482p.get(i7);
                        if (str3.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        }
                        i7++;
                    }
                    arrayList.add(C(spannedFromHtml, str3));
                    arrayList.add(e2.b.f9640p);
                } else {
                    str = "Skipping invalid timing: ";
                    str2 = strM.length() != 0 ? str.concat(strM) : new String("Skipping invalid timing: ");
                    n.h("SubripDecoder", str2);
                }
            }
        }
        return new b((e2.b[]) arrayList.toArray(new e2.b[0]), oVar.d());
    }
}
