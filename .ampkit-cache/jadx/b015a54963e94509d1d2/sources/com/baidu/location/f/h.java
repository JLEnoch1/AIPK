package com.baidu.location.f;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4332a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4333b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4334c = null;
    public int d = 0;
    public long e = 0;
    public int f = Integer.MAX_VALUE;
    public int g = Integer.MAX_VALUE;

    public String toString() {
        return String.format(Locale.CHINA, "%d,%s,%s,%d,%d,%d", Integer.valueOf(this.f4332a), this.f4333b, this.f4334c, Integer.valueOf(this.d), Long.valueOf(this.e), Integer.valueOf(this.f));
    }
}
