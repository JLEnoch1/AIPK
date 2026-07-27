package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public final class cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19352a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f339a;

    public cq(String str, int i) {
        this.f339a = str;
        this.f19352a = i;
    }

    public static cq a(String str, int i) {
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new cq(str, i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m305a(String str, int i) {
        cq cqVarA = a(str, i);
        return new InetSocketAddress(cqVarA.m306a(), cqVarA.a());
    }

    public int a() {
        return this.f19352a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m306a() {
        return this.f339a;
    }

    public String toString() {
        if (this.f19352a <= 0) {
            return this.f339a;
        }
        return this.f339a + Constants.COLON_SEPARATOR + this.f19352a;
    }
}
