package defpackage;

import com.taobao.accs.data.Message;
import com.umeng.analytics.pro.ei;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class p25 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25112a;

    public p25(byte[] bArr) {
        this.f25112a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        char c2;
        byte[] bArr = this.f25112a;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            i3++;
            byte b2 = bArr[i2];
            if ((b2 & 240) == 240) {
                i3++;
                i2 += 4;
            } else {
                i2 = (b2 & 224) == 224 ? i2 + 3 : (b2 & 192) == 192 ? i2 + 2 : i2 + 1;
            }
        }
        char[] cArr = new char[i3];
        int i4 = 0;
        while (i < bArr.length) {
            byte b3 = bArr[i];
            if ((b3 & 240) == 240) {
                int i5 = (((((b3 & 3) << 18) | ((bArr[i + 1] & 63) << 12)) | ((bArr[i + 2] & 63) << 6)) | (bArr[i + 3] & 63)) - 65536;
                char c3 = (char) ((i5 >> 10) | 55296);
                c2 = (char) ((i5 & Message.EXT_HEADER_VALUE_MAX_LEN) | 56320);
                cArr[i4] = c3;
                i += 4;
                i4++;
            } else if ((b3 & 224) == 224) {
                c2 = (char) (((b3 & ei.m) << 12) | ((bArr[i + 1] & 63) << 6) | (bArr[i + 2] & 63));
                i += 3;
            } else if ((b3 & 208) == 208 || (b3 & 192) == 192) {
                int i6 = (b3 & 31) << 6;
                byte b4 = bArr[i + 1];
                c2 = (char) (i6 | (b4 & 63));
                i += 2;
            } else {
                c2 = (char) (b3 & 255);
                i++;
            }
            cArr[i4] = c2;
            i4++;
        }
        return new String(cArr);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(12, this.f25112a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof p25) {
            return ip4.b(this.f25112a, ((p25) vd5Var).f25112a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f25112a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f25112a.length) + 1 + this.f25112a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return c();
    }
}
