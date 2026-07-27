package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.da1;

/* JADX INFO: loaded from: classes2.dex */
public final class ca1 implements da1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zn f2443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final ef f2444b;

    public ca1(zn znVar, @Nullable ef efVar) {
        this.f2443a = znVar;
        this.f2444b = efVar;
    }

    @Override // da1.a
    public void a(@NonNull Bitmap bitmap) {
        this.f2443a.c(bitmap);
    }

    @Override // da1.a
    @NonNull
    public byte[] b(int i) {
        ef efVar = this.f2444b;
        return efVar == null ? new byte[i] : (byte[]) efVar.c(i, byte[].class);
    }

    @Override // da1.a
    @NonNull
    public Bitmap c(int i, int i2, @NonNull Bitmap.Config config) {
        return this.f2443a.e(i, i2, config);
    }

    @Override // da1.a
    @NonNull
    public int[] d(int i) {
        ef efVar = this.f2444b;
        return efVar == null ? new int[i] : (int[]) efVar.c(i, int[].class);
    }

    @Override // da1.a
    public void e(@NonNull byte[] bArr) {
        ef efVar = this.f2444b;
        if (efVar == null) {
            return;
        }
        efVar.put(bArr);
    }

    @Override // da1.a
    public void f(@NonNull int[] iArr) {
        ef efVar = this.f2444b;
        if (efVar == null) {
            return;
        }
        efVar.put(iArr);
    }
}
