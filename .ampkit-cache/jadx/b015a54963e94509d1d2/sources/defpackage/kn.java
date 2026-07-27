package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class kn<DataType> implements j73<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j73<DataType, Bitmap> f23411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f23412b;

    public kn(@NonNull Resources resources, @NonNull j73<DataType, Bitmap> j73Var) {
        this.f23412b = (Resources) pz2.d(resources);
        this.f23411a = (j73) pz2.d(j73Var);
    }

    @Override // defpackage.j73
    public boolean a(@NonNull DataType datatype, @NonNull po2 po2Var) throws IOException {
        return this.f23411a.a(datatype, po2Var);
    }

    @Override // defpackage.j73
    public g73<BitmapDrawable> b(@NonNull DataType datatype, int i, int i2, @NonNull po2 po2Var) throws IOException {
        return wt1.d(this.f23412b, this.f23411a.b(datatype, i, i2, po2Var));
    }
}
