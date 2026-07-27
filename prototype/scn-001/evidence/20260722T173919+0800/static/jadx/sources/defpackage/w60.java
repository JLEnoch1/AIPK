package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w60<T> implements is3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private n63 f27298c;

    public w60() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // defpackage.is3
    @Nullable
    public final n63 g() {
        return this.f27298c;
    }

    @Override // defpackage.is3
    public final void h(@NonNull mm3 mm3Var) {
        mm3Var.d(this.f27296a, this.f27297b);
    }

    @Override // defpackage.is3
    public void j(@Nullable Drawable drawable) {
    }

    @Override // defpackage.is3
    public final void l(@Nullable n63 n63Var) {
        this.f27298c = n63Var;
    }

    @Override // defpackage.is3
    public final void m(@NonNull mm3 mm3Var) {
    }

    @Override // defpackage.is3
    public void n(@Nullable Drawable drawable) {
    }

    @Override // defpackage.mu1
    public void onDestroy() {
    }

    @Override // defpackage.mu1
    public void onStart() {
    }

    @Override // defpackage.mu1
    public void onStop() {
    }

    public w60(int i, int i2) {
        if (o54.t(i, i2)) {
            this.f27296a = i;
            this.f27297b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
