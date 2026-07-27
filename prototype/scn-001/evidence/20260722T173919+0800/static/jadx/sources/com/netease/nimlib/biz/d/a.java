package com.netease.nimlib.biz.d;

import com.netease.nimlib.v2.g.j;
import com.netease.nimlib.v2.g.k;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f14426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.a f14427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f14428c;
    private int d;
    private boolean e;

    /* JADX INFO: renamed from: com.netease.nimlib.biz.d.a$a, reason: collision with other inner class name */
    public static class C0542a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.netease.nimlib.push.packet.a f14429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ByteBuffer f14430b;

        public C0542a(com.netease.nimlib.push.packet.a aVar, ByteBuffer byteBuffer) {
            this.f14429a = aVar;
            this.f14430b = byteBuffer;
        }
    }

    public abstract com.netease.nimlib.push.packet.c.b a();

    public void a(Object obj) {
        this.f14428c = obj;
    }

    public abstract byte b();

    public void b(boolean z) {
        this.f14426a = z;
    }

    public abstract byte c();

    public com.netease.nimlib.push.packet.a i() {
        if (this.f14427b == null) {
            this.f14427b = new com.netease.nimlib.push.packet.a(b(), c(), m());
        }
        return this.f14427b;
    }

    public Object j() {
        return this.f14428c;
    }

    public int k() {
        return this.d;
    }

    public boolean l() {
        return this.e;
    }

    public boolean m() {
        return this.f14426a || (j() instanceof k) || (j() instanceof j);
    }

    public String toString() {
        return "Request [SID " + ((int) b()) + " , CID " + ((int) c()) + "]";
    }

    public void a(int i) {
        this.d = i;
    }

    protected void a(boolean z) {
        this.e = z;
    }
}
