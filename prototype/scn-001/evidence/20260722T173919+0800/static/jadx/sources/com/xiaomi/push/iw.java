package com.xiaomi.push;

import com.xiaomi.push.ix;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class iw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private jb f19664a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ji f944a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f945a;

    public iw() {
        this(new ix.a());
    }

    public iw(jd jdVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f945a = byteArrayOutputStream;
        ji jiVar = new ji(byteArrayOutputStream);
        this.f944a = jiVar;
        this.f19664a = jdVar.a(jiVar);
    }

    public byte[] a(iq iqVar) {
        this.f945a.reset();
        iqVar.b(this.f19664a);
        return this.f945a.toByteArray();
    }
}
