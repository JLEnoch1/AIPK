package com.netease.nimlib.mixpush;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.plugin.interact.IQChatInteract;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f15469c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static com.netease.nimlib.c.b.b f15467a = new com.netease.nimlib.c.b.b("QChatPushCore_Executor", com.netease.nimlib.c.b.b.f14874c, true);
    private static SharedPreferences d = null;
    private static Semaphore e = new Semaphore(1);

    public static final boolean a() {
        return f15468b;
    }

    public static final int b() {
        return f15469c;
    }

    public static void c() {
        if (com.netease.nimlib.biz.l.n()) {
            return;
        }
        e.e();
    }

    public static final void d() {
        com.netease.nimlib.log.b.n("after sync, set hasPushed to false");
        f15468b = false;
    }

    public static final void a(com.netease.nimlib.ipc.a.c cVar) {
        if (cVar == null) {
            return;
        }
        com.netease.nimlib.log.b.n("after login, mix push state=" + cVar);
        String strC = cVar.c();
        String strC2 = com.netease.nimlib.push.c.c();
        a(com.netease.nimlib.c.b(), cVar.a(), cVar.b(), (TextUtils.isEmpty(strC) || TextUtils.isEmpty(strC2) || strC.equals(strC2)) ? false : true, com.netease.nimlib.biz.l.b());
        e.a(new c() { // from class: com.netease.nimlib.mixpush.k.1
            @Override // com.netease.nimlib.mixpush.c
            public void a(com.netease.nimlib.mixpush.b.a aVar) {
                k.a(aVar);
            }
        });
    }

    private static void b(final com.netease.nimlib.mixpush.b.a aVar) {
        f15467a.execute(new Runnable() { // from class: com.netease.nimlib.mixpush.k.2
            @Override // java.lang.Runnable
            public void run() {
                String token;
                String tokenName;
                IQChatInteract iQChatInteract = (IQChatInteract) com.netease.nimlib.plugin.interact.b.a().a(IQChatInteract.class);
                if (iQChatInteract == null) {
                    com.netease.nimlib.log.b.n("commit mix push token,but no plugin qchat dependencies");
                    return;
                }
                try {
                    k.e.tryAcquire(30L, TimeUnit.SECONDS);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                com.netease.nimlib.log.b.n("commit mix push token:" + aVar);
                com.netease.nimlib.mixpush.b.a aVar2 = aVar;
                if (aVar2 != null) {
                    token = aVar2.getToken();
                    tokenName = aVar.getTokenName();
                } else {
                    token = "";
                    tokenName = "";
                }
                iQChatInteract.updatePushToken(tokenName, token, new com.netease.nimlib.plugin.b() { // from class: com.netease.nimlib.mixpush.k.2.1
                    @Override // com.netease.nimlib.plugin.b
                    public void a(com.netease.nimlib.biz.e.a aVar3) {
                        com.netease.nimlib.log.b.n("commit mix push token on result");
                        k.e.release();
                        if (!aVar3.n()) {
                            com.netease.nimlib.log.b.n("commit mix push token failed, error code=" + aVar3.r());
                            return;
                        }
                        com.netease.nimlib.mixpush.b.a.a(aVar);
                        StringBuilder sb = new StringBuilder();
                        sb.append("commit mix push token success, type=");
                        com.netease.nimlib.mixpush.b.a aVar4 = aVar;
                        sb.append(aVar4 == null ? null : Integer.valueOf(aVar4.d()));
                        com.netease.nimlib.log.b.n(sb.toString());
                    }
                });
            }
        });
    }

    private static final void a(Context context, int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        d = com.netease.nimlib.biz.l.Q();
        f15469c = i;
        f15468b = z;
        if (com.netease.nimlib.mixpush.c.e.a(context).isEmpty()) {
            com.netease.nimlib.log.b.n("afterLogin: local push environment unsupport");
            z4 = false;
        } else {
            z4 = true;
        }
        com.netease.nimlib.log.b.n("afterLogin: pushType " + i + " hasPushed " + z + " deviceChanged " + z2 + " localEnabled " + z3 + " localEnvSupport " + z4);
        if (z && !z3) {
            b(null);
        }
        c();
        if (z3) {
            if (z2) {
                com.netease.nimlib.mixpush.b.a.a(null);
            }
            MixPushConfig mixPushConfig = com.netease.nimlib.c.f().mixPushConfig;
            if (mixPushConfig != null && mixPushConfig.autoSelectPushType) {
                com.netease.nimlib.mixpush.c.d.a(context);
            } else {
                com.netease.nimlib.mixpush.c.d.a(context, f15469c);
            }
        }
    }

    public static final void a(boolean z, com.netease.nimlib.i.l lVar) {
        l.a().a(z, lVar);
    }

    public static final void a(@Nullable com.netease.nimlib.mixpush.b.a aVar) {
        if (f15469c == 0) {
            return;
        }
        if (aVar != null && aVar.b()) {
            if (com.netease.nimlib.biz.l.b()) {
                b(aVar);
            }
        } else {
            com.netease.nimlib.mixpush.b.a.a(null);
            b(null);
        }
    }
}
