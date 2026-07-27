package com.mob.tools.network;

import com.mob.tools.utils.Data;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ByteArrayPart extends HTTPPart {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteArrayOutputStream f13900a;

    @Override // com.mob.tools.network.HTTPPart
    protected InputStream a() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = this.f13900a;
        if (byteArrayOutputStream == null) {
            return new ByteArrayInputStream(new byte[0]);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return (byteArray == null || this.f13900a.size() <= 0) ? new ByteArrayInputStream(new byte[0]) : new ByteArrayInputStream(byteArray, 0, this.f13900a.size());
    }

    public ByteArrayPart append(byte[] bArr) throws Throwable {
        if (this.f13900a == null) {
            this.f13900a = new ByteArrayOutputStream(bArr.length);
        }
        this.f13900a.write(bArr);
        this.f13900a.flush();
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    protected long b() throws Throwable {
        if (this.f13900a == null) {
            return 0L;
        }
        return r0.size();
    }

    public String toString() {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = this.f13900a;
        if (byteArrayOutputStream == null || (byteArray = byteArrayOutputStream.toByteArray()) == null) {
            return null;
        }
        return Data.byteToHex(byteArray, 0, this.f13900a.size());
    }
}
