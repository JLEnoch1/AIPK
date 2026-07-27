package com.bytedance.sdk.component.cw.j;

/* JADX INFO: loaded from: classes2.dex */
final class az {
    az ae;
    int cw;
    final byte[] j;
    az m;
    boolean r;
    boolean up;
    int xt;

    az() {
        this.j = new byte[8192];
        this.up = true;
        this.r = false;
    }

    public final void cw() {
        az azVar = this.ae;
        if (azVar == this) {
            throw new IllegalStateException();
        }
        if (azVar.up) {
            int i = this.cw - this.xt;
            if (i > (8192 - azVar.cw) + (azVar.r ? 0 : azVar.xt)) {
                return;
            }
            j(azVar, i);
            xt();
            av.j(this);
        }
    }

    final az j() {
        this.r = true;
        return new az(this.j, this.xt, this.cw, true, false);
    }

    public final az xt() {
        az azVar = this.m;
        az azVar2 = azVar != this ? azVar : null;
        az azVar3 = this.ae;
        if (azVar3 != null) {
            azVar3.m = azVar;
        }
        az azVar4 = this.m;
        if (azVar4 != null) {
            azVar4.ae = azVar3;
        }
        this.m = null;
        this.ae = null;
        return azVar2;
    }

    public final az j(az azVar) {
        azVar.ae = this;
        azVar.m = this.m;
        this.m.ae = azVar;
        this.m = azVar;
        return azVar;
    }

    az(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.j = bArr;
        this.xt = i;
        this.cw = i2;
        this.r = z;
        this.up = z2;
    }

    public final az j(int i) {
        az azVarJ;
        if (i > 0 && i <= this.cw - this.xt) {
            if (i >= 1024) {
                azVarJ = j();
            } else {
                azVarJ = av.j();
                System.arraycopy(this.j, this.xt, azVarJ.j, 0, i);
            }
            azVarJ.cw = azVarJ.xt + i;
            this.xt += i;
            this.ae.j(azVarJ);
            return azVarJ;
        }
        throw new IllegalArgumentException();
    }

    public final void j(az azVar, int i) {
        if (azVar.up) {
            int i2 = azVar.cw;
            if (i2 + i > 8192) {
                if (!azVar.r) {
                    int i3 = azVar.xt;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = azVar.j;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        azVar.cw -= azVar.xt;
                        azVar.xt = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.j, this.xt, azVar.j, azVar.cw, i);
            azVar.cw += i;
            this.xt += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
