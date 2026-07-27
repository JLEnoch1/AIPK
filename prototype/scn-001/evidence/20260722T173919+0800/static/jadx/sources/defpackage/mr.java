package defpackage;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class mr implements g73<byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f24304a;

    public mr(byte[] bArr) {
        this.f24304a = (byte[]) pz2.d(bArr);
    }

    @Override // defpackage.g73
    public void a() {
    }

    @Override // defpackage.g73
    @NonNull
    public Class<byte[]> b() {
        return byte[].class;
    }

    @Override // defpackage.g73
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f24304a;
    }

    @Override // defpackage.g73
    public int getSize() {
        return this.f24304a.length;
    }
}
