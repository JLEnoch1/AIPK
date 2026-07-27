package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public class iy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f19670a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f952a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final short f953a;

    public iy() {
        this("", (byte) 0, (short) 0);
    }

    public iy(String str, byte b2, short s) {
        this.f952a = str;
        this.f19670a = b2;
        this.f953a = s;
    }

    public String toString() {
        return "<TField name:'" + this.f952a + "' type:" + ((int) this.f19670a) + " field-id:" + ((int) this.f953a) + ">";
    }
}
