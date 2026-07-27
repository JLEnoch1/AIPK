package com.netease.nimlib.ipc;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.k;
import com.netease.nimlib.network.g;
import com.netease.nimlib.push.h;
import com.netease.nimlib.push.i;
import com.netease.nimlib.push.j;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.StatusCodeInfo;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Messenger f15254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f15255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Pair<Integer, Object>> f15256c;
    private com.netease.nimlib.service.a d;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static e f15258a = new e();
    }

    private class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == -163) {
                    System.exit(-163);
                } else if (i == 13) {
                    com.netease.nimlib.ipc.a.d dVar = (com.netease.nimlib.ipc.a.d) com.netease.nimlib.ipc.a.a(message);
                    if (dVar != null) {
                        if (com.netease.nimlib.ipc.a.b.c().a(dVar.e())) {
                            h.k().a(dVar);
                        } else if (!com.netease.nimlib.ipc.a.b.c().a()) {
                            com.netease.nimlib.ipc.a.b.c().b();
                        }
                    }
                } else if (i == 18) {
                    h.k().d();
                } else if (i == 21) {
                    com.netease.nimlib.d.a((CaptureDeviceInfoConfig) com.netease.nimlib.ipc.a.a(message));
                } else if (i == 1) {
                    e.this.a(message);
                } else if (i == 2) {
                    h.k().a((com.netease.nimlib.ipc.a.a) com.netease.nimlib.ipc.a.a(message));
                    e.this.a(3, (Object) null);
                } else if (i == 10) {
                    e.a((LoginInfo) com.netease.nimlib.ipc.a.a(message));
                } else if (i == 11) {
                    h.k().b();
                } else if (i == 27) {
                    Boolean bool = (Boolean) com.netease.nimlib.ipc.a.b(message);
                    com.netease.nimlib.log.c.b.a.d("RemoteAgent", "receive MSG_AB_REAL_REACHABILITY isOpen = " + bool);
                    g.a().a(Boolean.TRUE.equals(bool));
                } else if (i != 28) {
                    super.handleMessage(message);
                } else {
                    Boolean bool2 = (Boolean) com.netease.nimlib.ipc.a.b(message);
                    com.netease.nimlib.log.c.b.a.d("RemoteAgent", "receive MSG_NETWORK_CONNECT_STATUS isConnected = " + bool2);
                    g.a().b(Boolean.TRUE.equals(bool2));
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("RemoteAgent", "handle message error.", th);
            }
        }
    }

    public static void b() {
        a.C0543a c0543a = new a.C0543a();
        c0543a.f14604a = new com.netease.nimlib.push.packet.a((byte) 5, (byte) 1);
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(0L);
        c0543a.f14605b = new com.netease.nimlib.push.packet.c.f(bVar.b());
        a(c0543a);
    }

    public static void c() {
        if (k.b()) {
            f().a(16, j.b());
        }
    }

    public static void d() {
        f().a(19, (Object) com.netease.nimlib.d.c.f().d(), true);
    }

    public static void e() {
        if (k.b()) {
            f().a(2, new com.netease.nimlib.ipc.a.a(com.netease.nimlib.d.d()));
        }
    }

    private static e f() {
        return a.f15258a;
    }

    private static void g() {
        if (com.netease.nimlib.c.n()) {
            return;
        }
        f().a(16, (Object) j.b(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        String strA = com.netease.nimlib.p.a.a();
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String upperCase = strA.toUpperCase();
        upperCase.hashCode();
        switch (upperCase) {
            case "REALME":
            case "XIAOMI":
            case "BLACKSHARK":
            case "ONEPLUS":
            case "OPPO":
            case "PTAC":
            case "VIVO":
            case "HONOR":
            case "MEIZU":
            case "HUAWEI":
                return true;
            default:
                return false;
        }
    }

    private void i() {
        synchronized (this.f15256c) {
            Iterator<Pair<Integer, Object>> it = this.f15256c.iterator();
            while (it.hasNext()) {
                Pair<Integer, Object> next = it.next();
                if (!a(((Integer) next.first).intValue(), next.second, false)) {
                    break;
                } else {
                    it.remove();
                }
            }
        }
    }

    private void j() {
        d();
        if (!com.netease.nimlib.c.n()) {
            b(k.c());
            g();
        }
        h.k().f();
        this.d.a();
    }

    private e() {
        this.f15256c = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("RemoteAgent");
        handlerThread.start();
        this.f15254a = new Messenger(new b(handlerThread.getLooper()));
        this.d = new com.netease.nimlib.service.a();
    }

    public static void d(String str) {
        if (k.b()) {
            f().a(26, (Object) str, true);
        }
    }

    public static void c(String str) {
        if (k.b()) {
            f().a(25, (Object) str, true);
        }
    }

    public static IBinder a() {
        return f().f15254a.getBinder();
    }

    public static void a(String str) {
        if (k.b()) {
            return;
        }
        k.b(true);
        com.netease.nimlib.log.b.e("UI process bound! service=" + str);
    }

    private static void b(StatusCode statusCode) {
        f().a(15, (Object) new com.netease.nimlib.ipc.a.e(new StatusCodeInfo(statusCode, statusCode.getDesc()), k.d(), com.netease.nimlib.d.e(), k.e()), true);
    }

    public static void a(com.netease.nimlib.ipc.a.c cVar) {
        com.netease.nimlib.log.b.e("serviceBound false, send mix push state to UI");
        f().a(17, cVar);
    }

    public static void b(String str) {
        if (k.b() && !TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.G("sendEvent, event = " + str);
            f().a(24, (Object) str, true);
        }
    }

    public static void a(a.C0543a c0543a) {
        if (com.netease.nimlib.c.n()) {
            f().a(14, new com.netease.nimlib.ipc.a.d(c0543a));
        } else {
            Iterator<com.netease.nimlib.ipc.a.d> it = new com.netease.nimlib.ipc.a.d(c0543a).a().iterator();
            while (it.hasNext()) {
                f().a(14, it.next());
            }
        }
    }

    private void b(int i, Object obj) {
        com.netease.nimlib.log.b.e("pend " + i);
        synchronized (this.f15256c) {
            this.f15256c.add(new Pair<>(Integer.valueOf(i), obj));
        }
        a(com.netease.nimlib.c.b());
    }

    public static void a(StatusCode statusCode) {
        if (k.b() || statusCode.wontAutoLogin()) {
            f().a(15, new com.netease.nimlib.ipc.a.e(new StatusCodeInfo(statusCode, statusCode.getDesc()), k.d(), com.netease.nimlib.d.e(), k.e()));
        }
    }

    public static void a(com.netease.nimlib.apm.b.b bVar) {
        if (k.b() && bVar != null) {
            com.netease.nimlib.log.b.G("sendEvent, startTime = " + bVar.c() + ",stopTime = " + bVar.d() + ",eventModel = " + bVar.n());
            f().a(22, (Object) bVar, true);
        }
    }

    public static void a(com.netease.nimlib.apm.b.a aVar) {
        if (k.b() && aVar != null) {
            com.netease.nimlib.log.b.G("sendEventExtension, extension = " + aVar.d());
            f().a(23, (Object) aVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, Object obj) {
        if (this.f15256c.size() > 0) {
            b(i, obj);
            if (k.b()) {
                i();
                return;
            }
            return;
        }
        a(i, obj, true);
    }

    private boolean a(int i, Object obj, boolean z) {
        Messenger messenger;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (z2 || i2 > 3) {
                break;
            }
            i2++;
            try {
                if (k.b() && (messenger = this.f15255b) != null) {
                    messenger.send(com.netease.nimlib.ipc.a.a(i, obj));
                    z2 = true;
                }
            } catch (Exception e) {
                com.netease.nimlib.log.b.e("remote send error: " + e);
                if (!(e instanceof TransactionTooLargeException)) {
                    e.printStackTrace();
                    if (!z2) {
                        b(i, obj);
                    }
                    return z2;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (!z2 && z) {
            b(i, obj);
        }
        return z2;
    }

    public static void a(LoginInfo loginInfo) {
        com.netease.nimlib.d.a();
        h.k().a(loginInfo);
    }

    public static void a(com.netease.nimlib.v2.a.e eVar) {
        com.netease.nimlib.d.a();
        h.k().a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        try {
            Messenger messenger = message.replyTo;
            this.f15255b = messenger;
            messenger.getBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.netease.nimlib.ipc.e.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    com.netease.nimlib.log.b.e("!!! UI binder dead !!!");
                    k.b(false);
                    e.this.f15255b = null;
                    com.netease.nimlib.log.c.b.a.b();
                    if (!com.netease.nimlib.c.l() && !com.netease.nimlib.c.j() && !com.netease.nimlib.c.k() && !e.this.h()) {
                        e.this.a(com.netease.nimlib.c.b());
                    } else {
                        com.netease.nimlib.log.c.b.a.O("safe quit push process!");
                        i.a(com.netease.nimlib.c.b());
                    }
                }
            }, 0);
            com.netease.nimlib.log.b.e("IPC duplex channel established");
            j();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Context context) {
        this.d.a(context, this.f15256c.size());
    }

    public static void a(@NonNull com.netease.nimlib.v2.a.c.b.a<com.netease.nimlib.v2.a.e> aVar) {
        com.netease.nimlib.v2.b.a().a(aVar);
        com.netease.nimlib.ipc.b.a(new com.netease.nimlib.v2.h.a(aVar, com.netease.nimlib.d.e()));
    }
}
