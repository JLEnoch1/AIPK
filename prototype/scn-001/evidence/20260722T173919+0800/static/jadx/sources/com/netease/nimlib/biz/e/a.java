package com.netease.nimlib.biz.e;

import com.netease.nimlib.push.packet.c.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.push.packet.a f14601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f14602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14603c;
    private Object d;

    public abstract f a(f fVar) throws Exception;

    public void a(com.netease.nimlib.push.packet.a aVar) {
        this.f14601a = aVar;
    }

    public void b(int i) {
        this.f14603c = i;
    }

    public com.netease.nimlib.push.packet.a j() {
        return this.f14601a;
    }

    public boolean k() {
        return m() || n();
    }

    public int l() {
        return this.f14602b;
    }

    protected boolean m() {
        return false;
    }

    public boolean n() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        return aVar != null && aVar.m() == 200;
    }

    public boolean o() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        return aVar != null && aVar.l() == 0;
    }

    public short p() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        if (aVar != null) {
            return aVar.l();
        }
        return (short) 0;
    }

    public byte q() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        if (aVar != null) {
            return aVar.k();
        }
        return (byte) 0;
    }

    public int r() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        if (aVar != null) {
            return aVar.m();
        }
        return 500;
    }

    public int s() {
        return this.f14603c;
    }

    public boolean t() {
        com.netease.nimlib.push.packet.a aVar = this.f14601a;
        if (aVar != null) {
            return aVar.c();
        }
        return false;
    }

    public String toString() {
        return "Response{header=" + this.f14601a + ", ackId=" + this.f14602b + ", queueSize=" + this.f14603c + '}';
    }

    public Object u() {
        return this.d;
    }

    public void a(int i) {
        this.f14602b = i;
    }

    /* JADX INFO: renamed from: com.netease.nimlib.biz.e.a$a, reason: collision with other inner class name */
    public static final class C0543a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.netease.nimlib.push.packet.a f14604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f14605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14606c;

        public static C0543a a(com.netease.nimlib.push.packet.a aVar, int i) {
            if (aVar == null) {
                return null;
            }
            C0543a c0543a = new C0543a();
            com.netease.nimlib.push.packet.a aVarA = aVar.a();
            c0543a.f14604a = aVarA;
            aVarA.a(i);
            return c0543a;
        }

        public boolean a() {
            com.netease.nimlib.push.packet.a aVar = this.f14604a;
            return aVar != null && aVar.o() <= 20971520 && this.f14604a.j() >= 0 && this.f14604a.j() <= 127 && this.f14604a.k() >= 0 && this.f14604a.m() >= 0;
        }
    }

    public void a(Object obj) {
        this.d = obj;
    }
}
