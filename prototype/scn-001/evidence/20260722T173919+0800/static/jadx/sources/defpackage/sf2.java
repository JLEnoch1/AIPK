package defpackage;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class sf2 extends ll0<Drawable> {
    private sf2(Drawable drawable) {
        super(drawable);
    }

    @Nullable
    static g73<Drawable> d(@Nullable Drawable drawable) {
        if (drawable != null) {
            return new sf2(drawable);
        }
        return null;
    }

    @Override // defpackage.g73
    public void a() {
    }

    @Override // defpackage.g73
    @NonNull
    public Class<Drawable> b() {
        return this.f23940a.getClass();
    }

    @Override // defpackage.g73
    public int getSize() {
        return Math.max(1, this.f23940a.getIntrinsicWidth() * this.f23940a.getIntrinsicHeight() * 4);
    }
}
