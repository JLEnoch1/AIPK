package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ji extends jl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f19684a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected OutputStream f959a;

    protected ji() {
        this.f19684a = null;
        this.f959a = null;
    }

    public ji(OutputStream outputStream) {
        this.f19684a = null;
        this.f959a = outputStream;
    }

    @Override // com.xiaomi.push.jl
    public int a(byte[] bArr, int i, int i2) throws jm {
        InputStream inputStream = this.f19684a;
        if (inputStream == null) {
            throw new jm(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new jm(4);
        } catch (IOException e) {
            throw new jm(0, e);
        }
    }

    @Override // com.xiaomi.push.jl
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo669a(byte[] bArr, int i, int i2) throws jm {
        OutputStream outputStream = this.f959a;
        if (outputStream == null) {
            throw new jm(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new jm(0, e);
        }
    }
}
