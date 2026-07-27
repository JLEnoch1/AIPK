package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class en extends ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f18469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected OutputStream f18470b;

    protected en() {
        this.f18469a = null;
        this.f18470b = null;
    }

    @Override // com.umeng.analytics.pro.ep
    public int a(byte[] bArr, int i, int i2) throws eq {
        InputStream inputStream = this.f18469a;
        if (inputStream == null) {
            throw new eq(1, "Cannot read from null inputStream");
        }
        try {
            int i3 = inputStream.read(bArr, i, i2);
            if (i3 >= 0) {
                return i3;
            }
            throw new eq(4);
        } catch (IOException e) {
            throw new eq(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.ep
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.ep
    public void b() throws eq {
    }

    @Override // com.umeng.analytics.pro.ep
    public void b(byte[] bArr, int i, int i2) throws eq {
        OutputStream outputStream = this.f18470b;
        if (outputStream == null) {
            throw new eq(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new eq(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.ep
    public void c() {
        InputStream inputStream = this.f18469a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f18469a = null;
        }
        OutputStream outputStream = this.f18470b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f18470b = null;
        }
    }

    @Override // com.umeng.analytics.pro.ep
    public void d() throws eq {
        OutputStream outputStream = this.f18470b;
        if (outputStream == null) {
            throw new eq(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new eq(0, e);
        }
    }

    public en(InputStream inputStream) {
        this.f18470b = null;
        this.f18469a = inputStream;
    }

    public en(OutputStream outputStream) {
        this.f18469a = null;
        this.f18470b = outputStream;
    }

    public en(InputStream inputStream, OutputStream outputStream) {
        this.f18469a = inputStream;
        this.f18470b = outputStream;
    }
}
