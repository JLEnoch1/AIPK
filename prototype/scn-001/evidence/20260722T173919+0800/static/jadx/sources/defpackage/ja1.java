package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ja1 implements j73<da1, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zn f22984a;

    public ja1(zn znVar) {
        this.f22984a = znVar;
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull da1 da1Var, int i, int i2, @NonNull po2 po2Var) {
        return Cdo.d(da1Var.a(), this.f22984a);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull da1 da1Var, @NonNull po2 po2Var) {
        return true;
    }
}
