package com.netease.nimlib.ipc;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.e;
import com.netease.nimlib.j;
import com.netease.nimlib.n.g;
import com.netease.nimlib.n.q;
import com.netease.nimlib.n.r;
import com.netease.nimlib.n.s;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.service.NimService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Messenger f15225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Messenger f15226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f15227c;
    private IBinder d;
    private d e;
    private List<Message> f;

    private class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 2) {
                    com.netease.nimlib.e.a(((com.netease.nimlib.ipc.a.a) com.netease.nimlib.ipc.a.a(message)).b());
                } else if (i == 3) {
                    removeMessages(4);
                } else if (i == 4) {
                    com.netease.nimlib.log.c.b.a.e("LocalAgent", String.format("LocalHandler handleMessage MSG_APP_STATUS_ACK_TIMEOUT main:%s sender:%s binder:%s", b.this.e, b.this.f15225a, b.this.d));
                    if (b.this.e == null) {
                        b.this.c();
                    } else {
                        b.this.e.a(0);
                    }
                } else if (i != 19) {
                    switch (i) {
                        case 14:
                            com.netease.nimlib.ipc.a.d dVar = (com.netease.nimlib.ipc.a.d) com.netease.nimlib.ipc.a.a(message);
                            if (dVar != null) {
                                i.a().a(dVar);
                            }
                            break;
                        case 15:
                            final com.netease.nimlib.ipc.a.e eVar = (com.netease.nimlib.ipc.a.e) com.netease.nimlib.ipc.a.b(message);
                            if (!com.netease.nimlib.e.c()) {
                                com.netease.nimlib.e.a(new e.a() { // from class: com.netease.nimlib.ipc.b.a.1
                                    @Override // com.netease.nimlib.e.a
                                    public void a(boolean z) {
                                        if (z) {
                                            a.this.post(new Runnable() { // from class: com.netease.nimlib.ipc.b.a.1.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    i.a().a(eVar);
                                                }
                                            });
                                            com.netease.nimlib.e.b(this);
                                        }
                                    }
                                });
                            } else {
                                i.a().a(eVar);
                            }
                            break;
                        case 16:
                            i.a().a((ArrayList<com.netease.nimlib.biz.f>) com.netease.nimlib.ipc.a.b(message));
                            break;
                        case 17:
                            b.this.a((com.netease.nimlib.ipc.a.c) com.netease.nimlib.ipc.a.a(message));
                            break;
                        default:
                            switch (i) {
                                case 22:
                                    com.netease.nimlib.apm.b.b bVar = (com.netease.nimlib.apm.b.b) com.netease.nimlib.ipc.a.a(message);
                                    if ("login".equals(bVar.p())) {
                                        s.a().a((com.netease.nimlib.n.e.e) bVar);
                                    } else if ("exceptions".equals(bVar.p())) {
                                        r.a().a((com.netease.nimlib.n.e.d) bVar);
                                    }
                                    break;
                                case 23:
                                    q.a().a((com.netease.nimlib.apm.b.a) com.netease.nimlib.ipc.a.a(message));
                                    break;
                                case 24:
                                    q.a().a(new JSONObject((String) com.netease.nimlib.ipc.a.b(message)));
                                    break;
                                case 25:
                                    String str = (String) com.netease.nimlib.ipc.a.b(message);
                                    com.netease.nimlib.log.c.b.a.d("LocalAgent", String.format("handleNtpIpcEvent %s %s", Boolean.valueOf(com.netease.nimlib.m.e.a(i.a().b(), str)), str));
                                    break;
                                case 26:
                                    JSONObject jSONObject = new JSONObject((String) com.netease.nimlib.ipc.a.b(message));
                                    if ("msgSend".equals(jSONObject.optString("eventKey"))) {
                                        g.a().a(jSONObject);
                                    }
                                    break;
                                default:
                                    super.handleMessage(message);
                                    break;
                            }
                            break;
                    }
                } else {
                    com.netease.nimlib.d.d.f().a((String) com.netease.nimlib.ipc.a.b(message));
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("LocalAgent", "handle push message error.", th);
            }
        }
    }

    public b(Context context) {
        if (!j.b()) {
            Log.i(NIMClient.TAG, "LocalAgent only lives in main process");
            com.netease.nimlib.log.b.d("LocalAgent only lives in main process");
            return;
        }
        this.f = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("LocalAgent");
        handlerThread.start();
        this.f15227c = new a(handlerThread.getLooper());
        this.f15226b = new Messenger(this.f15227c);
        if (com.netease.nimlib.c.j()) {
            com.netease.nimlib.log.c.b.a.N("reduced IM, delay start push process!");
        } else {
            d();
        }
    }

    private void e() {
        com.netease.nimlib.log.b.d("!!! Push binder dead !!!");
        this.d = null;
        a(false);
        com.netease.nimlib.log.c.b.a.b();
    }

    private void f() {
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }

    private void g() {
        ArrayList arrayList;
        f();
        synchronized (this.f) {
            if (this.f.size() > 0) {
                arrayList = new ArrayList(this.f);
                this.f.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((Message) it.next());
            }
        }
    }

    private void h() {
        Message messageObtain = Message.obtain((Handler) null, 1);
        messageObtain.replyTo = this.f15226b;
        try {
            this.f15225a.send(messageObtain);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("ipc register exception : " + th);
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        d dVar;
        com.netease.nimlib.log.c.b.a.d("LocalAgent", "binderDied");
        e();
        if (com.netease.nimlib.c.l() || (dVar = this.e) == null) {
            return;
        }
        dVar.b();
    }

    private void d() {
        if (this.e == null && NimService.a(com.netease.nimlib.c.b(), 1)) {
            a(com.netease.nimlib.c.b());
        }
    }

    public void b(Boolean bool) {
        if (bool == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("LocalAgent", String.format("sendNetworkConnectStatus isConnected:%s sent:%s", bool, Boolean.valueOf(a(com.netease.nimlib.ipc.a.a(28, bool)))));
    }

    public void c() {
        if (this.f15225a == null || this.d == null) {
            d dVar = this.e;
            if (dVar == null || !dVar.d()) {
                com.netease.nimlib.log.b.d("IPC has not established while awaking UI, start rebinding...");
                if (NimService.a(com.netease.nimlib.c.b(), 1)) {
                    a(com.netease.nimlib.c.b());
                }
            }
        }
    }

    public void a(LoginInfo loginInfo) {
        a(10, loginInfo);
    }

    public void a(com.netease.nimlib.v2.a.e eVar) {
        e.a(eVar);
    }

    public void b() {
        if (i.a().c().d() <= 4) {
            a(18, (Parcelable) null);
        }
    }

    public void a() {
        if (this.f15225a == null) {
            return;
        }
        a(11, (Parcelable) null);
    }

    private void b(Message message) {
        f();
        synchronized (this.f) {
            this.f.add(message);
        }
    }

    public void a(com.netease.nimlib.ipc.a.a aVar) {
        if (aVar == null) {
            return;
        }
        boolean zA = a(2, aVar);
        com.netease.nimlib.log.c.b.a.d("LocalAgent", String.format("sendAppStatus isAppOnForeground:%s sent:%s", Boolean.valueOf(aVar.a()), Boolean.valueOf(zA)));
        if (aVar.a() && zA) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            this.f15227c.sendMessageDelayed(messageObtain, PushUIConfig.dismissTime);
        }
    }

    public void a(Boolean bool) {
        if (bool == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("LocalAgent", String.format("sendABRealReachability isOpen:%s sent:%s", bool, Boolean.valueOf(a(com.netease.nimlib.ipc.a.a(27, bool)))));
    }

    public void a(com.netease.nimlib.ipc.a.d dVar) {
        if (com.netease.nimlib.c.n()) {
            a(13, dVar);
            return;
        }
        Iterator<com.netease.nimlib.ipc.a.d> it = dVar.a().iterator();
        while (it.hasNext()) {
            a(13, it.next());
        }
    }

    public boolean a(int i, Parcelable parcelable) {
        return a(com.netease.nimlib.ipc.a.a(i, parcelable));
    }

    private boolean a(Message message) {
        d();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                com.netease.nimlib.log.c.b.a.d("LocalAgent", "sender = " + this.f15225a);
                Messenger messenger = this.f15225a;
                if (messenger == null) {
                    break;
                }
                messenger.send(message);
                z = true;
                break;
            } catch (DeadObjectException e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("LocalAgent", "DeadObjectException when send", e);
                e();
            } catch (Exception e2) {
                com.netease.nimlib.log.c.b.a.d("LocalAgent", "Exception when send", e2);
                if (!f.a(e2)) {
                    a(false);
                    break;
                }
                i++;
            }
        }
        if (!z) {
            b(message);
            d dVar = this.e;
            if (dVar != null) {
                dVar.b();
            }
        }
        return z;
    }

    private void a(Context context) {
        Log.i(NIMClient.TAG, "bindService context = " + context);
        if (context == null) {
            return;
        }
        d dVar = new d(context, NimService.a(context), "main_conn") { // from class: com.netease.nimlib.ipc.b.1
            @Override // com.netease.nimlib.ipc.d
            protected void a(IBinder iBinder) {
                super.a(iBinder);
                b.this.a(iBinder);
                if (com.netease.nimlib.c.l() || com.netease.nimlib.c.j() || com.netease.nimlib.c.k() || com.netease.nimlib.c.n() || b.this.e == null) {
                    return;
                }
                b.this.e.c();
            }

            @Override // com.netease.nimlib.ipc.d
            protected void a() {
                super.a();
                if ((com.netease.nimlib.c.l() || com.netease.nimlib.c.j() || com.netease.nimlib.c.k() || com.netease.nimlib.c.n()) && b.this.e != null) {
                    b.this.e.b();
                }
            }
        };
        this.e = dVar;
        dVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IBinder iBinder) {
        this.d = iBinder;
        try {
            iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: js4
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    this.f23158a.i();
                }
            }, 0);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("LocalAgent", "binder linkToDeath exception " + th);
        }
        a(true);
    }

    private void a(boolean z) {
        if (z && this.d != null) {
            this.f15225a = new Messenger(this.d);
            h();
            g();
            return;
        }
        this.f15225a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.ipc.a.c cVar) {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        if (iMixPushInteract != null) {
            iMixPushInteract.a(cVar);
        }
    }

    public static void a(final com.netease.nimlib.v2.h.a aVar) {
        if (com.netease.nimlib.e.c()) {
            i.a().a(aVar);
        } else {
            com.netease.nimlib.e.a(new e.a() { // from class: com.netease.nimlib.ipc.b.2
                @Override // com.netease.nimlib.e.a
                public void a(boolean z) {
                    if (z) {
                        i.a().j().f15227c.post(new Runnable() { // from class: com.netease.nimlib.ipc.b.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                i.a().a(aVar);
                            }
                        });
                        com.netease.nimlib.e.b(this);
                    }
                }
            });
        }
    }
}
