package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uq implements re<byte[]> {
    @Override // defpackage.re
    public int a() {
        return 1;
    }

    @Override // defpackage.re
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(byte[] bArr) {
        return bArr.length;
    }

    @Override // defpackage.re
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }

    @Override // defpackage.re
    public String getTag() {
        return "ByteArrayPool";
    }
}
