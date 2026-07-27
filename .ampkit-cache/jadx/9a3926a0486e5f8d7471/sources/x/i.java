package x;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
final class i extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f14568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f14569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ColorStateList f14570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f14571d;

    i(i iVar) {
        this.f14570c = null;
        this.f14571d = g.f14560h;
        if (iVar != null) {
            this.f14568a = iVar.f14568a;
            this.f14569b = iVar.f14569b;
            this.f14570c = iVar.f14570c;
            this.f14571d = iVar.f14571d;
        }
    }

    boolean a() {
        return this.f14569b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i6 = this.f14568a;
        Drawable.ConstantState constantState = this.f14569b;
        return i6 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new h(this, resources);
    }
}
