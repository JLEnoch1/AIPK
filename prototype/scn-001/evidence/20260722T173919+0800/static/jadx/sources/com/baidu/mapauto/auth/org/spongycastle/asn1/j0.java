package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f5247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5248b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f5249c;

    public j0(v vVar) {
        this.f5247a = vVar;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        o oVar;
        if (this.f5249c == null) {
            if (!this.f5248b || (oVar = (o) this.f5247a.a()) == null) {
                return -1;
            }
            this.f5248b = false;
            this.f5249c = oVar.b();
        }
        while (true) {
            int i = this.f5249c.read();
            if (i >= 0) {
                return i;
            }
            o oVar2 = (o) this.f5247a.a();
            if (oVar2 == null) {
                this.f5249c = null;
                return -1;
            }
            this.f5249c = oVar2.b();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        o oVar;
        int i3 = 0;
        if (this.f5249c == null) {
            if (!this.f5248b || (oVar = (o) this.f5247a.a()) == null) {
                return -1;
            }
            this.f5248b = false;
            this.f5249c = oVar.b();
        }
        while (true) {
            int i4 = this.f5249c.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                o oVar2 = (o) this.f5247a.a();
                if (oVar2 == null) {
                    this.f5249c = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.f5249c = oVar2.b();
            }
        }
    }
}
