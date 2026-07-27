package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19305a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f292a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f293a = new HashMap();

    public String a() {
        return this.f292a;
    }

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.f19305a), this.f293a.toString(), this.f292a);
    }
}
