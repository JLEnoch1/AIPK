package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import defpackage.h60;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l14 extends bm3 {
    private final cq2 o;
    private final boolean p;
    private final int q;
    private final int r;
    private final String s;
    private final float t;
    private final int u;

    public l14(List<byte[]> list) {
        super("Tx3gDecoder");
        this.o = new cq2();
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.q = 0;
            this.r = -1;
            this.s = "sans-serif";
            this.p = false;
            this.t = 0.85f;
            this.u = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.q = bArr[24];
        this.r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.s = "Serif".equals(p54.E(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i = bArr[25] * 20;
        this.u = i;
        boolean z = (bArr[0] & 32) != 0;
        this.p = z;
        if (z) {
            this.t = p54.p(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.t = 0.85f;
        }
    }

    private void B(cq2 cq2Var, SpannableStringBuilder spannableStringBuilder) throws SubtitleDecoderException {
        C(cq2Var.a() >= 12);
        int iL = cq2Var.L();
        int iL2 = cq2Var.L();
        cq2Var.T(2);
        int iF = cq2Var.F();
        cq2Var.T(1);
        int iO = cq2Var.o();
        if (iL2 > spannableStringBuilder.length()) {
            yy1.i("Tx3gDecoder", "Truncating styl end (" + iL2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iL2 = spannableStringBuilder.length();
        }
        if (iL < iL2) {
            int i = iL2;
            E(spannableStringBuilder, iF, this.q, iL, i, 0);
            D(spannableStringBuilder, iO, this.r, iL, i, 0);
            return;
        }
        yy1.i("Tx3gDecoder", "Ignoring styl with start (" + iL + ") >= end (" + iL2 + ").");
    }

    private static void C(boolean z) throws SubtitleDecoderException {
        if (!z) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
    }

    private static void D(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    private static void E(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    private static void F(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, 16711713);
        }
    }

    private static String G(cq2 cq2Var) throws SubtitleDecoderException {
        C(cq2Var.a() >= 2);
        int iL = cq2Var.L();
        if (iL == 0) {
            return "";
        }
        int iF = cq2Var.f();
        Charset charsetN = cq2Var.N();
        int iF2 = iL - (cq2Var.f() - iF);
        if (charsetN == null) {
            charsetN = iw.f22876c;
        }
        return cq2Var.D(iF2, charsetN);
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.Q(bArr, i);
        String strG = G(this.o);
        if (strG.isEmpty()) {
            return m14.f24076b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strG);
        E(spannableStringBuilder, this.q, 0, 0, spannableStringBuilder.length(), 16711680);
        D(spannableStringBuilder, this.r, -1, 0, spannableStringBuilder.length(), 16711680);
        F(spannableStringBuilder, this.s, 0, spannableStringBuilder.length());
        float fP = this.t;
        while (this.o.a() >= 8) {
            int iF = this.o.f();
            int iO = this.o.o();
            int iO2 = this.o.o();
            if (iO2 == 1937013100) {
                C(this.o.a() >= 2);
                int iL = this.o.L();
                for (int i2 = 0; i2 < iL; i2++) {
                    B(this.o, spannableStringBuilder);
                }
            } else if (iO2 == 1952608120 && this.p) {
                C(this.o.a() >= 2);
                fP = p54.p(this.o.L() / this.u, 0.0f, 0.95f);
            }
            this.o.S(iF + iO);
        }
        return new m14(new h60.b().o(spannableStringBuilder).h(fP, 0).i(0).a());
    }
}
