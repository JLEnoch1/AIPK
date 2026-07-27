package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.hihonor.push.sdk.l;
import defpackage.ww4;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ft4 implements Handler.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ft4 f21351c = new ft4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f21352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<zl5, a> f21353b = new ConcurrentHashMap(5, 0.75f, 1);

    public class a implements ww4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Queue<cm5<?>> f21354a = new LinkedList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Queue<cm5<?>> f21355b = new LinkedList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ww4 f21356c = new n35(this);
        public final zl5 d;
        public l e;

        /* JADX INFO: renamed from: ft4$a$a, reason: collision with other inner class name */
        public class RunnableC0681a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f21357a;

            public RunnableC0681a(int i) {
                this.f21357a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c(l.A.get(this.f21357a, l.ERROR_UNKNOWN));
            }
        }

        public a(zl5 zl5Var) {
            this.d = zl5Var;
        }

        public final synchronized void a() {
            Log.i("HonorApiManager", "onConnectedSuccess");
            i55.i(ft4.this.f21352a);
            for (cm5<?> cm5Var : this.f21354a) {
                this.f21355b.add(cm5Var);
                d(cm5Var);
            }
            this.f21354a.clear();
        }

        public void b(int i) {
            if (Looper.myLooper() == ft4.this.f21352a.getLooper()) {
                c(l.A.get(i, l.ERROR_UNKNOWN));
            } else {
                ft4.this.f21352a.post(new RunnableC0681a(i));
            }
        }

        public final synchronized void c(l lVar) {
            Log.i("HonorApiManager", "onConnectionFailed");
            i55.i(ft4.this.f21352a);
            Iterator<cm5<?>> it = this.f21354a.iterator();
            while (it.hasNext()) {
                it.next().b(lVar.a(), null);
            }
            this.f21354a.clear();
            Iterator<cm5<?>> it2 = this.f21355b.iterator();
            while (it2.hasNext()) {
                it2.next().b(lVar.a(), null);
            }
            this.f21355b.clear();
            synchronized (this) {
                i55.i(ft4.this.f21352a);
                n35 n35Var = (n35) this.f21356c;
                n35Var.getClass();
                Log.i("PushConnectionClient", "enter disconnect");
                n35Var.f24479b = null;
                n35Var.a();
            }
            if (this.e == null) {
                this.e = lVar;
                ft4.this.f21353b.remove(this.d);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00c0 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0019, B:9:0x0023, B:12:0x0029, B:15:0x0030, B:19:0x004e, B:20:0x006b, B:22:0x006e, B:23:0x006f, B:25:0x008c, B:27:0x0093, B:37:0x00c0, B:32:0x009f, B:35:0x00b9, B:34:0x00a3, B:41:0x00c6, B:42:0x00c7, B:18:0x0036, B:21:0x006c), top: B:49:0x0001, inners: #0, #1, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final synchronized void d(cm5<?> cm5Var) {
            n35 n35Var;
            w35 w35Var;
            Class cls;
            Type type;
            ww4 ww4Var = this.f21356c;
            b bVar = new b(cm5Var);
            cm5Var.getClass();
            int i = 0;
            Object objNewInstance = null;
            try {
                Type genericSuperclass = cm5Var.getClass().getGenericSuperclass();
                cls = (genericSuperclass == null || (type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]) == null) ? null : (Class) type;
            } catch (Exception e) {
                qa5.a("In newResponseInstance, instancing exception." + e.getMessage());
            }
            if (cls == null || cls.isPrimitive()) {
                d75 d75Var = new d75(objNewInstance, bVar);
                Log.i("IpcTransport", "start transport parse. " + cm5Var.f2534b);
                n35Var = (n35) ww4Var;
                synchronized (n35Var) {
                    w35Var = n35Var.f24480c;
                }
                String str = cm5Var.f2534b;
                r63 r63Var = cm5Var.e;
                ey4 ey4Var = cm5Var.f2535c;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                i55.c(r63Var, bundle);
                i55.c(ey4Var, bundle2);
                com.hihonor.push.sdk.b bVar2 = new com.hihonor.push.sdk.b(str, bundle, bundle2);
                try {
                } catch (Exception e2) {
                    Log.e("IpcTransport", "transport remote error. " + e2);
                }
                if (w35Var != null) {
                    w35Var.A(bVar2, d75Var);
                    Log.i("IpcTransport", "end transport parse.");
                    l lVar = l.SUCCESS;
                    if (i != 0) {
                        b(i);
                    }
                } else {
                    Log.i("IpcTransport", "transport invoke is null.");
                    l lVar2 = l.SUCCESS;
                    i = 8002002;
                    if (i != 0) {
                    }
                }
            } else {
                objNewInstance = cls.newInstance();
                d75 d75Var2 = new d75(objNewInstance, bVar);
                Log.i("IpcTransport", "start transport parse. " + cm5Var.f2534b);
                n35Var = (n35) ww4Var;
                synchronized (n35Var) {
                }
            }
        }
    }

    public static class b implements s75 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public cm5<?> f21359a;

        public b(cm5<?> cm5Var) {
            this.f21359a = cm5Var;
        }
    }

    public ft4() {
        HandlerThread handlerThread = new HandlerThread("HonorApiManager");
        handlerThread.start();
        this.f21352a = new Handler(handlerThread.getLooper(), this);
    }

    public cj5 a(cm5 cm5Var) {
        pc5<TResult> pc5Var = new pc5<>();
        cm5Var.f2533a = pc5Var;
        Log.i("HonorApiManager", "sendRequest start");
        Handler handler = this.f21352a;
        handler.sendMessage(handler.obtainMessage(1, cm5Var));
        return pc5Var.f25212a;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        a aVar;
        boolean zBindService;
        String str;
        String str2;
        int i = message.what;
        boolean z = false;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            cm5 cm5Var = (cm5) message.obj;
            zl5 zl5Var = cm5Var.d;
            if (zl5Var != null && this.f21353b.containsKey(zl5Var) && (aVar = this.f21353b.get(zl5Var)) != null) {
                synchronized (aVar) {
                    i55.i(ft4.this.f21352a);
                    aVar.f21355b.remove(cm5Var);
                    if (aVar.f21354a.peek() == null || aVar.f21355b.peek() == null) {
                        synchronized (aVar) {
                            i55.i(ft4.this.f21352a);
                            ((n35) aVar.f21356c).a();
                        }
                    }
                }
            }
            return true;
        }
        cm5<?> cm5Var2 = (cm5) message.obj;
        zl5 zl5Var2 = cm5Var2.d;
        a aVar2 = this.f21353b.get(zl5Var2);
        if (aVar2 == null) {
            Log.i("HonorApiManager", "connect and send request, create new connection manager.");
            aVar2 = new a(zl5Var2);
            this.f21353b.put(zl5Var2, aVar2);
        }
        synchronized (aVar2) {
            i55.i(ft4.this.f21352a);
            l lVar = aVar2.e;
            if (lVar == null || lVar.f11972a == 0) {
                if (((n35) aVar2.f21356c).f24478a.get() == 3) {
                    aVar2.f21355b.add(cm5Var2);
                    aVar2.d(cm5Var2);
                } else {
                    aVar2.f21354a.add(cm5Var2);
                    synchronized (aVar2) {
                        i55.i(ft4.this.f21352a);
                        if (((n35) aVar2.f21356c).f24478a.get() == 3) {
                            str = "HonorApiManager";
                            str2 = "client is connected";
                        } else {
                            if (((n35) aVar2.f21356c).f24478a.get() == 5) {
                                str = "HonorApiManager";
                                str2 = "client is isConnecting";
                            } else {
                                n35 n35Var = (n35) aVar2.f21356c;
                                n35Var.getClass();
                                Log.i("PushConnectionClient", " ==== PUSHSDK VERSION 80012307 ====");
                                if (n35Var.f24478a.compareAndSet(0, 5)) {
                                    vg5 vg5Var = vg5.f27100c;
                                    Context contextA = vg5Var.a();
                                    vn4 vn4VarO = i55.o(contextA);
                                    int iA = i55.a(contextA, vn4VarO);
                                    l lVar2 = l.SUCCESS;
                                    if (iA == 0) {
                                        Log.i("PushConnectionClient", "enter bindCoreService.");
                                        a55 a55Var = new a55(vn4VarO);
                                        n35Var.d = a55Var;
                                        a55Var.f1176c = new f25(n35Var);
                                        try {
                                            if ((!TextUtils.isEmpty(vn4VarO.f27166c) || !TextUtils.isEmpty(null)) && !TextUtils.isEmpty(vn4VarO.f27164a)) {
                                                z = true;
                                            }
                                            if (z) {
                                                Intent intent = new Intent();
                                                vn4 vn4Var = a55Var.f1175b;
                                                String str3 = vn4Var.f27164a;
                                                String str4 = vn4Var.f27166c;
                                                if (TextUtils.isEmpty(str4)) {
                                                    intent.setAction(null);
                                                    intent.setPackage(str3);
                                                } else {
                                                    intent.setComponent(new ComponentName(str3, str4));
                                                }
                                                Context contextA2 = vg5Var.a();
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    Looper looperMyLooper = Looper.myLooper();
                                                    a55Var.c(looperMyLooper);
                                                    zBindService = contextA2.bindService(intent, 1, new hb5(new Handler(looperMyLooper)), a55Var);
                                                } else {
                                                    a55Var.c(Looper.getMainLooper());
                                                    zBindService = contextA2.bindService(intent, a55Var, 1);
                                                }
                                                if (!zBindService) {
                                                    Log.e("AIDLSrvConnection", "bind core service fail");
                                                    a55Var.a();
                                                    a55Var.b(8002001);
                                                }
                                            } else {
                                                Log.e("AIDLSrvConnection", "bind core is null : " + a55Var.f1175b);
                                                a55Var.b(8002004);
                                            }
                                        } catch (Exception e) {
                                            Log.e("AIDLSrvConnection", "bindCoreService error: " + e);
                                        }
                                    } else {
                                        n35Var.b(iA);
                                    }
                                }
                            }
                        }
                        Log.i(str, str2);
                    }
                }
            } else {
                cm5Var2.b(lVar.a(), null);
            }
        }
        return true;
    }
}
