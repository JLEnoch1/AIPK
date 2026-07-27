package com.netease.nimlib.database.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a> f15043c;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f15044a;

        public a(int i) {
            this.f15044a = i;
        }

        public abstract String[] a();

        public abstract String[] a(a aVar);

        public int b() {
            return this.f15044a;
        }

        public String toString() {
            return Integer.toString(this.f15044a);
        }
    }

    public d(String str) {
        this(str, true);
    }

    public String a() {
        return this.f15041a;
    }

    public boolean b() {
        return this.f15042b;
    }

    public List<a> c() {
        return this.f15043c;
    }

    public d(String str, boolean z) {
        this.f15043c = new ArrayList();
        this.f15041a = str;
        this.f15042b = z;
    }

    public final d a(a aVar) {
        this.f15043c.add(aVar);
        return this;
    }
}
