package com.bytedance.adsdk.j.j.xt;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class up implements m {
    protected m j;

    public up(m mVar) {
        this.j = mVar;
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public byte c_() throws IOException {
        return this.j.c_();
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public int cw() {
        return this.j.cw();
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public void d_() throws IOException {
        this.j.d_();
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public long j(long j) throws IOException {
        return this.j.j(j);
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public int r() throws IOException {
        return this.j.r();
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public InputStream up() throws IOException {
        d_();
        return this.j.up();
    }

    @Override // com.bytedance.adsdk.j.j.xt.m
    public int j(byte[] bArr, int i, int i2) throws IOException {
        return this.j.j(bArr, i, i2);
    }
}
