package com.umeng.analytics.pro;

import com.umeng.analytics.pro.dv;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public class dl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f18413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final en f18414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private eb f18415c;

    public dl() {
        this(new dv.a());
    }

    public byte[] a(dc dcVar) throws di {
        this.f18413a.reset();
        dcVar.write(this.f18415c);
        return this.f18413a.toByteArray();
    }

    public String b(dc dcVar) throws di {
        return new String(a(dcVar));
    }

    public dl(ed edVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f18413a = byteArrayOutputStream;
        en enVar = new en(byteArrayOutputStream);
        this.f18414b = enVar;
        this.f18415c = edVar.a(enVar);
    }

    public String a(dc dcVar, String str) throws di {
        try {
            return new String(a(dcVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new di("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }
}
