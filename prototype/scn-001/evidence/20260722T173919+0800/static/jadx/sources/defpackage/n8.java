package defpackage;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class n8 implements ov3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Layout f24516a;

    public n8(Layout layout) {
        pn1.f(layout, ResIdentify.RES_TYPE_LAYOUT);
        this.f24516a = layout;
    }

    @Override // defpackage.ov3
    public int a(int i) {
        return this.f24516a.getLineTop(i);
    }

    @Override // defpackage.ov3
    public float b(int i, int i2) {
        return this.f24516a.getPrimaryHorizontal(i2);
    }

    @Override // defpackage.ov3
    public int c(int i) {
        return this.f24516a.getLineStart(i);
    }

    @Override // defpackage.ov3
    public int d() {
        return this.f24516a.getLineCount();
    }

    @Override // defpackage.ov3
    public Integer e() {
        int i;
        if (!(this.f24516a.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = this.f24516a.getText();
        pn1.d(text, "null cannot be cast to non-null type android.text.Spanned");
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, this.f24516a.getText().length(), ForegroundColorSpan.class);
        pn1.e(foregroundColorSpanArr, "spans");
        int i2 = Integer.MIN_VALUE;
        Integer numValueOf = null;
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            CharSequence text2 = this.f24516a.getText();
            pn1.d(text2, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
            CharSequence text3 = this.f24516a.getText();
            pn1.d(text3, "null cannot be cast to non-null type android.text.Spanned");
            int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
            if (spanStart != -1 && spanEnd != -1 && (i = spanEnd - spanStart) > i2) {
                numValueOf = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                i2 = i;
            }
        }
        if (numValueOf != null) {
            return Integer.valueOf(ra4.g(numValueOf.intValue()));
        }
        return null;
    }

    @Override // defpackage.ov3
    public int f(int i) {
        return this.f24516a.getLineVisibleEnd(i);
    }

    @Override // defpackage.ov3
    public int g(int i) {
        return this.f24516a.getEllipsisCount(i);
    }

    @Override // defpackage.ov3
    public int h(int i) {
        return this.f24516a.getLineBottom(i);
    }
}
