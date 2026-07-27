package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class h73 implements j73<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l73 f21765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zn f21766b;

    public h73(l73 l73Var, zn znVar) {
        this.f21765a = l73Var;
        this.f21766b = znVar;
    }

    @Override // defpackage.j73
    @Nullable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull Uri uri, int i, int i2, @NonNull po2 po2Var) {
        g73<Drawable> g73VarB = this.f21765a.b(uri, i, i2, po2Var);
        if (g73VarB == null) {
            return null;
        }
        return ml0.a(this.f21766b, g73VarB.get(), i, i2);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri, @NonNull po2 po2Var) {
        return "android.resource".equals(uri.getScheme());
    }
}
