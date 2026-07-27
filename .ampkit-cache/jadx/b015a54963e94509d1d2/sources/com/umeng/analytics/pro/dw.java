package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public class dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f18445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f18446c;

    public dw() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(dw dwVar) {
        return this.f18445b == dwVar.f18445b && this.f18446c == dwVar.f18446c;
    }

    public String toString() {
        return "<TField name:'" + this.f18444a + "' type:" + ((int) this.f18445b) + " field-id:" + ((int) this.f18446c) + ">";
    }

    public dw(String str, byte b2, short s) {
        this.f18444a = str;
        this.f18445b = b2;
        this.f18446c = s;
    }
}
