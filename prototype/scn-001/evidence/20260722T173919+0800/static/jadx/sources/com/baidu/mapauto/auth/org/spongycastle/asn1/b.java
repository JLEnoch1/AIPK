package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.umeng.analytics.pro.ei;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f5215c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5217b;

    public b(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f5216a = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
        this.f5217b = i;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof b)) {
            return false;
        }
        b bVar = (b) rVar;
        int i = this.f5217b;
        if (i != bVar.f5217b) {
            return false;
        }
        byte[] bArr = this.f5216a;
        byte[] bArrA = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
        if (i > 0) {
            int length = bArr.length - 1;
            bArrA[length] = (byte) ((255 << i) & bArrA[length]);
        }
        byte[] bArr2 = bVar.f5216a;
        int i2 = bVar.f5217b;
        byte[] bArrA2 = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr2);
        if (i2 > 0) {
            int length2 = bArr2.length - 1;
            bArrA2[length2] = (byte) ((255 << i2) & bArrA2[length2]);
        }
        return com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArrA, bArrA2);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        return new m0(this.f5216a, this.f5217b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        return new j1(this.f5216a, this.f5217b);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i = this.f5217b;
        byte[] bArr = this.f5216a;
        byte[] bArrA = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
        if (i > 0) {
            int length = bArr.length - 1;
            bArrA[length] = (byte) (bArrA[length] & (255 << i));
        }
        return i ^ com.baidu.mapauto.auth.org.spongycastle.util.a.b(bArrA);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new p(byteArrayOutputStream).a((d) this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i = 0; i != byteArray.length; i++) {
                char[] cArr = f5215c;
                stringBuffer.append(cArr[(byteArray[i] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i] & ei.m]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            StringBuilder sbA = com.baidu.mapauto.auth.a.a("Internal error encoding BitString: ");
            sbA.append(e.getMessage());
            throw new q(sbA.toString(), e);
        }
    }
}
