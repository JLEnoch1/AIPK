package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<String, String> f8651a;

    public final String a(String str) {
        pn1.f(str, "obfuscatedClassName");
        String str2 = this.f8651a.get(str);
        return str2 != null ? str2 : str;
    }

    public final String a(String str, String str2) {
        pn1.f(str, "obfuscatedClass");
        pn1.f(str2, "obfuscatedField");
        String str3 = this.f8651a.get(str + '.' + str2);
        return str3 != null ? str3 : str2;
    }
}
