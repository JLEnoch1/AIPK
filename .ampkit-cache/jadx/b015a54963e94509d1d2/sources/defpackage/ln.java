package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class ln implements m73<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zn f23965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m73<Bitmap> f23966b;

    public ln(zn znVar, m73<Bitmap> m73Var) {
        this.f23965a = znVar;
        this.f23966b = m73Var;
    }

    @Override // defpackage.m73
    @NonNull
    public EncodeStrategy b(@NonNull po2 po2Var) {
        return this.f23966b.b(po2Var);
    }

    @Override // defpackage.no0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull g73<BitmapDrawable> g73Var, @NonNull File file, @NonNull po2 po2Var) {
        return this.f23966b.a((Bitmap) new Cdo(g73Var.get().getBitmap(), this.f23965a), file, po2Var);
    }
}
