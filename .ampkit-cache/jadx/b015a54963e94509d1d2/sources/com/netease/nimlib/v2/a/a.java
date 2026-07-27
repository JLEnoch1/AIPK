package com.netease.nimlib.v2.a;

import android.content.Context;
import android.os.SystemClock;
import com.netease.nimlib.o.p;
import com.netease.nimlib.push.b.a;
import com.netease.nimlib.push.b.b;
import com.netease.nimlib.push.h;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.netease.nimlib.push.b.a f16838b;
    private final InterfaceC0578a f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AtomicInteger f16837a = new AtomicInteger(0);
    private boolean e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected AtomicInteger f16839c = new AtomicInteger();
    protected long d = SystemClock.elapsedRealtime();
    private final com.netease.nimlib.push.a g = new com.netease.nimlib.push.a() { // from class: com.netease.nimlib.v2.a.a.1
        @Override // com.netease.nimlib.push.a
        public void a(com.netease.nimlib.ipc.a.a aVar) {
            if (aVar.a()) {
                a.this.a();
            }
        }
    };

    /* JADX INFO: renamed from: com.netease.nimlib.v2.a.a$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16842a;

        static {
            int[] iArr = new int[b.a.values().length];
            f16842a = iArr;
            try {
                iArr[b.a.NETWORK_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16842a[b.a.NETWORK_CHANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16842a[b.a.NETWORK_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: com.netease.nimlib.v2.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0578a {
        void e();
    }

    protected a(InterfaceC0578a interfaceC0578a) {
        this.f = interfaceC0578a;
    }

    @Override // com.netease.nimlib.v2.a.b
    public void b(Context context) {
        if (this.f16837a.compareAndSet(0, 1)) {
            h.k().a(this.g);
            if (this.f16838b == null) {
                com.netease.nimlib.push.b.a aVar = new com.netease.nimlib.push.b.a(context, new a.InterfaceC0569a() { // from class: com.netease.nimlib.v2.a.a.2
                    @Override // com.netease.nimlib.push.b.a.InterfaceC0569a
                    public void onNetworkEvent(b.a aVar2) {
                        int i = AnonymousClass3.f16842a[aVar2.ordinal()];
                        if (i == 1) {
                            a.this.d();
                            return;
                        }
                        if (i != 2) {
                            if (i != 3) {
                                return;
                            }
                            a.this.e();
                        } else {
                            com.netease.nimlib.log.c.b.a.O("network change to " + p.i(com.netease.nimlib.c.b()));
                            a.this.f();
                        }
                    }
                });
                this.f16838b = aVar;
                aVar.c();
            }
        }
    }

    protected void d() {
        com.netease.nimlib.log.c.b.a.d("BaseNetworkKeeper", "onNetworkAvailable");
        boolean z = this.e;
        this.e = p.f(com.netease.nimlib.c.b());
        com.netease.nimlib.push.net.lbs.c.a().j();
        boolean z2 = this.e;
        if (z2 || z != z2) {
            com.netease.nimlib.log.c.b.a.O("network available, state is wifi = " + this.e + ", old state is wifi = " + z);
            com.netease.nimlib.net.a.b.a.c.a().d();
        }
    }

    protected void e() {
        com.netease.nimlib.log.c.b.a.d("BaseNetworkKeeper", "onNetworkUnavailable");
        com.netease.nimlib.push.net.lbs.c.a().k();
    }

    protected void f() {
        d();
    }

    protected boolean h() {
        com.netease.nimlib.push.b.a aVar = this.f16838b;
        return aVar != null && aVar.b();
    }

    @Override // com.netease.nimlib.v2.a.b
    public void i() {
        com.netease.nimlib.log.c.b.a.O(String.format("shutdown network keeper, current state is %s", this.f16837a));
        if (this.f16837a.compareAndSet(1, 0)) {
            h.k().b(this.g);
            com.netease.nimlib.push.b.a aVar = this.f16838b;
            if (aVar != null) {
                aVar.d();
                this.f16838b = null;
            }
            c();
        }
    }

    protected void j() {
        this.f.e();
        this.d = SystemClock.elapsedRealtime();
    }
}
