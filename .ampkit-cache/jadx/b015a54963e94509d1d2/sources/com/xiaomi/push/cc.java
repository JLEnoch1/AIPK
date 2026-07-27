package com.xiaomi.push;

import com.xiaomi.push.cg;

/* JADX INFO: loaded from: classes5.dex */
public class cc extends cg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f19331a;

    public cc(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f19331a = str3;
    }

    public static cc a(String str) {
        return new cc(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
