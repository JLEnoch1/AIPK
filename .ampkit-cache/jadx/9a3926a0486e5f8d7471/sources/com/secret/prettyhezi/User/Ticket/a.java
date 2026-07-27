package com.secret.prettyhezi.User.Ticket;

import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.share.HYAOV;
import g4.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static long f7797a;

    /* JADX INFO: renamed from: com.secret.prettyhezi.User.Ticket.a$a, reason: collision with other inner class name */
    class C0118a extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f7798a;

        C0118a(Yclh4J3zF yclh4J3zF) {
            this.f7798a = yclh4J3zF;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            this.f7798a.N0(HYAOV.class);
        }
    }

    public static void a() {
        a0 a0VarR = MainApplication.f6868r.r();
        Yclh4J3zF yclh4J3zFJ = h.j();
        if (a0VarR == null || yclh4J3zFJ == null || a0VarR.permission.f7300p3 || a0VarR.cards <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (f7797a == 0) {
            f7797a = jCurrentTimeMillis;
            yclh4J3zFJ.C("你有一张超级浏览权限卡，可以无限制浏览全部内容，快去使用吧", new C0118a(yclh4J3zFJ), false);
        }
    }
}
