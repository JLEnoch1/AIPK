package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.taobao.accs.data.Message;
import com.umeng.analytics.pro.ei;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5232a;

    public f1(byte[] bArr) {
        this.f5232a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(this.f5232a, 12);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (rVar instanceof f1) {
            return com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.f5232a, ((f1) rVar).f5232a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        return u1.a(this.f5232a.length) + 1 + this.f5232a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.f5232a);
    }

    public final String toString() {
        char c2;
        byte[] bArr = this.f5232a;
        int i = com.baidu.mapauto.auth.org.spongycastle.util.d.f5307a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            i4++;
            byte b2 = bArr[i3];
            if ((b2 & 240) == 240) {
                i4++;
                i3 += 4;
            } else {
                i3 = (b2 & 224) == 224 ? i3 + 3 : (b2 & 192) == 192 ? i3 + 2 : i3 + 1;
            }
        }
        char[] cArr = new char[i4];
        int i5 = 0;
        while (i2 < bArr.length) {
            byte b3 = bArr[i2];
            if ((b3 & 240) == 240) {
                int i6 = (((((b3 & 3) << 18) | ((bArr[i2 + 1] & 63) << 12)) | ((bArr[i2 + 2] & 63) << 6)) | (bArr[i2 + 3] & 63)) - 65536;
                char c3 = (char) ((i6 >> 10) | 55296);
                c2 = (char) ((i6 & Message.EXT_HEADER_VALUE_MAX_LEN) | 56320);
                cArr[i5] = c3;
                i2 += 4;
                i5++;
            } else if ((b3 & 224) == 224) {
                c2 = (char) (((b3 & ei.m) << 12) | ((bArr[i2 + 1] & 63) << 6) | (bArr[i2 + 2] & 63));
                i2 += 3;
            } else if ((b3 & 208) == 208 || (b3 & 192) == 192) {
                int i7 = (b3 & 31) << 6;
                byte b4 = bArr[i2 + 1];
                c2 = (char) (i7 | (b4 & 63));
                i2 += 2;
            } else {
                c2 = (char) (b3 & 255);
                i2++;
            }
            cArr[i5] = c2;
            i5++;
        }
        return new String(cArr);
    }
}
