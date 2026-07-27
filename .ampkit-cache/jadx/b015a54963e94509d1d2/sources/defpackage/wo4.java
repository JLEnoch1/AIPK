package defpackage;

import android.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class wo4 implements zo4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27516c;

    public wo4(int i, int i2, int i3) {
        this.f27514a = i;
        this.f27515b = i2;
        this.f27516c = i3;
    }

    @Override // defpackage.zo4
    public void a(byte[] bArr, byte[] bArr2, int i) {
        int i2 = this.f27516c;
        if (i2 == 19) {
            int i3 = this.f27514a * this.f27515b;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr2, 0, i3);
            int i4 = i3 / 4;
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2, i3, i4);
            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr2, i3 + i4, i4);
            byteBufferWrap.put(bArr, 0, i3);
            while (i3 < bArr.length) {
                byteBufferWrap3.put(bArr[i3]);
                byteBufferWrap2.put(bArr[i3 + 1]);
                i3 += 2;
            }
            return;
        }
        if (i2 != 21) {
            Log.i("VideoTransform", this.f27516c + "not support transform");
            return;
        }
        int i5 = this.f27514a * this.f27515b;
        System.arraycopy(bArr, 0, bArr2, 0, i5);
        while (i5 < bArr.length) {
            int i6 = i5 + 1;
            bArr2[i5] = bArr[i6];
            bArr2[i6] = bArr[i5];
            i5 += 2;
        }
    }
}
