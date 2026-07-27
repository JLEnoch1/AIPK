package com.mob.mcl.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import com.mob.MobSDK;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.UIHandler;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f13577a;
    private ScheduledExecutorService d;
    private ScheduledFuture e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13579c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f13578b = MobSDK.getContext();

    /* JADX INFO: renamed from: com.mob.mcl.c.b$3, reason: invalid class name */
    class AnonymousClass3 extends BroadcastReceiver {
        AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, final Intent intent) {
            try {
                z.f13535c.execute(new Runnable() { // from class: com.mob.mcl.c.b.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (intent.getAction().equals(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION)) {
                                DH.requester(context).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: com.mob.mcl.c.b.3.1.1
                                    @Override // com.mob.tools.utils.DH.DHResponder
                                    public void onResponse(DH.DHResponse dHResponse) {
                                        String detailNetworkTypeForStatic = dHResponse.getDetailNetworkTypeForStatic();
                                        com.mob.mcl.d.b.a().b("TP HB receive network: " + detailNetworkTypeForStatic);
                                        b.this.a("wifi".equalsIgnoreCase(detailNetworkTypeForStatic) ? 1 : "5G".equalsIgnoreCase(detailNetworkTypeForStatic) ? 5 : "4G".equalsIgnoreCase(detailNetworkTypeForStatic) ? 4 : "3G".equalsIgnoreCase(detailNetworkTypeForStatic) ? 3 : "2G".equalsIgnoreCase(detailNetworkTypeForStatic) ? 2 : 0);
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            com.mob.mcl.d.b.a().a(th);
                        }
                    }
                });
            } catch (Throwable th) {
                com.mob.mcl.d.b.a().a(th);
            }
        }
    }

    private b() {
        v.a(d(), new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION));
        this.d = Executors.newSingleThreadScheduledExecutor();
    }

    private BroadcastReceiver d() {
        return new AnonymousClass3();
    }

    public void b() {
        try {
            c();
            this.e = this.d.scheduleWithFixedDelay(new Runnable() { // from class: com.mob.mcl.c.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (h.b().c() && h.b().a(2000, 0)) {
                            com.mob.mcl.d.b.a().b("TP HB tcp send ping success");
                        } else {
                            b.this.a(new com.mob.tools.utils.e<Void>() { // from class: com.mob.mcl.c.b.1.1
                                @Override // com.mob.tools.utils.e
                                public void a(Void r1) {
                                }
                            });
                        }
                    } catch (Throwable unused) {
                    }
                }
            }, 0L, h.b().e, TimeUnit.SECONDS);
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a("TP HB timer error", th);
        }
    }

    public boolean c() {
        boolean zCancel = false;
        try {
            ScheduledFuture scheduledFuture = this.e;
            if (scheduledFuture == null) {
                return false;
            }
            zCancel = scheduledFuture.cancel(true);
            com.mob.mcl.d.b.a().b("TP HB cancel: " + zCancel);
            return zCancel;
        } catch (Throwable th) {
            com.mob.mcl.d.b.a().a(th);
            return zCancel;
        }
    }

    public static b a() {
        if (f13577a == null) {
            synchronized (b.class) {
                if (f13577a == null) {
                    f13577a = new b();
                }
            }
        }
        return f13577a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.mob.mcl.d.b.a().b("TP HB onNetworkChanged: " + i + ", last: " + this.f13579c);
        if (this.f13579c == -1) {
            this.f13579c = i;
            return;
        }
        this.f13579c = i;
        if (i != 0) {
            if (h.b().c()) {
                com.mob.mcl.d.b.a().b("TP HB tcp status: true");
            } else {
                UIHandler.sendEmptyMessageDelayed(0, 200L, new Handler.Callback() { // from class: com.mob.mcl.c.b.2
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        com.mob.mcl.b.a.f13554a.execute(new Runnable() { // from class: com.mob.mcl.c.b.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (h.b().c()) {
                                        return;
                                    }
                                    if (!h.b().d()) {
                                        h.b().f();
                                    }
                                    com.mob.mcl.d.b.a().b("TP HB reg tcp");
                                    h.b().a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.b.2.1.1
                                        @Override // com.mob.tools.utils.e
                                        public void a(Boolean bool) {
                                        }
                                    });
                                } catch (Throwable unused) {
                                }
                            }
                        });
                        return false;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.mob.tools.utils.e<Void> eVar) {
        if (!h.b().d()) {
            h.b().f();
        }
        h.b().a(new com.mob.tools.utils.e<Boolean>() { // from class: com.mob.mcl.c.b.4
            @Override // com.mob.tools.utils.e
            public void a(Boolean bool) {
                com.mob.tools.utils.e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(null);
                }
            }
        });
    }
}
