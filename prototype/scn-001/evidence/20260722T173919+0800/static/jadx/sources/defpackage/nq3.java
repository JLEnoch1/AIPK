package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class nq3 extends bm3 {
    private static final Pattern q = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern r = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder o;
    private final ArrayList<String> p;

    public nq3() {
        super("SubripDecoder");
        this.o = new StringBuilder();
        this.p = new ArrayList<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.h60 B(android.text.Spanned r17, @androidx.annotation.Nullable java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nq3.B(android.text.Spanned, java.lang.String):h60");
    }

    private Charset C(cq2 cq2Var) {
        Charset charsetN = cq2Var.N();
        return charsetN != null ? charsetN : iw.f22876c;
    }

    static float D(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long E(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (Long.parseLong((String) mf.e(matcher.group(i + 2))) * 60 * 1000) + (Long.parseLong((String) mf.e(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    private String F(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = r.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) {
        String str;
        ArrayList arrayList = new ArrayList();
        xz1 xz1Var = new xz1();
        cq2 cq2Var = new cq2(bArr, i);
        Charset charsetC = C(cq2Var);
        while (true) {
            String strR = cq2Var.r(charsetC);
            int i2 = 0;
            if (strR == null) {
                break;
            }
            if (strR.length() != 0) {
                try {
                    Integer.parseInt(strR);
                    String strR2 = cq2Var.r(charsetC);
                    if (strR2 == null) {
                        yy1.i("SubripDecoder", "Unexpected end");
                        break;
                    }
                    Matcher matcher = q.matcher(strR2);
                    if (matcher.matches()) {
                        xz1Var.a(E(matcher, 1));
                        xz1Var.a(E(matcher, 6));
                        this.o.setLength(0);
                        this.p.clear();
                        for (String strR3 = cq2Var.r(charsetC); !TextUtils.isEmpty(strR3); strR3 = cq2Var.r(charsetC)) {
                            if (this.o.length() > 0) {
                                this.o.append("<br>");
                            }
                            this.o.append(F(strR3, this.p));
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.o.toString());
                        while (true) {
                            if (i2 >= this.p.size()) {
                                str = null;
                                break;
                            }
                            str = this.p.get(i2);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i2++;
                        }
                        arrayList.add(B(spannedFromHtml, str));
                        arrayList.add(h60.r);
                    } else {
                        yy1.i("SubripDecoder", "Skipping invalid timing: " + strR2);
                    }
                } catch (NumberFormatException unused) {
                    yy1.i("SubripDecoder", "Skipping invalid index: " + strR);
                }
            }
        }
        return new oq3((h60[]) arrayList.toArray(new h60[0]), xz1Var.d());
    }
}
