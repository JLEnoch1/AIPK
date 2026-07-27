package com.netease.nimlib.net.a.b.d;

import com.netease.nimlib.c;
import com.netease.nimlib.o.p;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15736a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15737b = 131072;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15738c = 30000;
    private int d = 30000;
    private int e = 2;
    private int f = 2;
    private long g = 7200000;

    public int a() {
        return this.f15738c;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        try {
            int iJ = p.j(c.b());
            if (iJ == 0) {
                return 131072;
            }
            if (iJ == 1) {
                return 16384;
            }
            if (iJ != 2) {
                return iJ != 3 ? 131072 : 131072;
            }
            return 65536;
        } catch (Exception e) {
            e.printStackTrace();
            return 131072;
        }
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }
}
