package defpackage;

import androidx.compose.ui.text.TextLayoutResult;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public final class i10 implements ov3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextLayoutResult f22062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22063b;

    public i10(TextLayoutResult textLayoutResult, boolean z) {
        pn1.f(textLayoutResult, ResIdentify.RES_TYPE_LAYOUT);
        this.f22062a = textLayoutResult;
        this.f22063b = z;
    }

    @Override // defpackage.ov3
    public int a(int i) {
        return q12.b(this.f22062a.getLineTop(i));
    }

    @Override // defpackage.ov3
    public float b(int i, int i2) {
        float horizontalPosition = this.f22062a.getHorizontalPosition(i2, true);
        return (this.f22063b || d() != 1) ? horizontalPosition : horizontalPosition - this.f22062a.getLineLeft(i);
    }

    @Override // defpackage.ov3
    public int c(int i) {
        return this.f22062a.getLineStart(i);
    }

    @Override // defpackage.ov3
    public int d() {
        return this.f22062a.getLineCount();
    }

    @Override // defpackage.ov3
    public Integer e() {
        return null;
    }

    @Override // defpackage.ov3
    public int f(int i) {
        return this.f22062a.getLineEnd(i, true);
    }

    @Override // defpackage.ov3
    public int g(int i) {
        return this.f22062a.isLineEllipsized(i) ? 1 : 0;
    }

    @Override // defpackage.ov3
    public int h(int i) {
        return q12.b(this.f22062a.getLineBottom(i));
    }
}
