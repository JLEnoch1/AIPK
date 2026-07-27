package com.netease.nimlib.push.net.a;

import com.netease.nimlib.o.e;
import com.netease.nimlib.o.k;

/* JADX INFO: loaded from: classes4.dex */
public class b extends e<a> {
    b() {
        super(2);
    }

    @Override // com.netease.nimlib.o.e
    public void a(a aVar) {
        super.a(aVar);
        if (c.c()) {
            com.netease.nimlib.log.b.E("==== nio read=" + k.a(aVar.a()));
        }
    }

    byte[] a(byte[] bArr, int i) {
        int i2;
        if (c.c()) {
            com.netease.nimlib.log.b.E("==== find key20=" + k.a(bArr) + ", key length=" + i);
        }
        if (bArr != null && bArr.length > 0) {
            int length = 0;
            for (a aVar : d()) {
                length += aVar.a().length;
                if (c.c()) {
                    com.netease.nimlib.log.b.D("==== b=" + k.a(aVar.a()));
                }
            }
            if (length < 0) {
                com.netease.nimlib.log.b.D("buffer size 0!");
                return null;
            }
            byte[] bArr2 = new byte[length];
            int iB = 0;
            for (a aVar2 : d()) {
                System.arraycopy(aVar2.a(), 0, bArr2, iB, aVar2.b());
                iB += aVar2.b();
            }
            int length2 = i < bArr.length ? i : bArr.length;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= length) {
                    i2 = -1;
                    break;
                }
                if (bArr2[i3] == bArr[i4]) {
                    i4++;
                }
                if (i4 == length2) {
                    i2 = i3 + 1;
                    break;
                }
                i3++;
            }
            if (i2 == -1) {
                com.netease.nimlib.log.b.D("key20 not found!");
                return null;
            }
            int i5 = (i2 - length2) + i;
            int i6 = length - i5;
            if (i6 <= 0) {
                com.netease.nimlib.log.b.D("buffer reach the end!");
                return null;
            }
            byte[] bArr3 = new byte[i6];
            System.arraycopy(bArr2, i5, bArr3, 0, i6);
            return bArr3;
        }
        com.netease.nimlib.log.b.D("key20 is null!");
        return null;
    }
}
