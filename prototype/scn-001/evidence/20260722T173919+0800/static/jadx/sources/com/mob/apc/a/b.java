package com.mob.apc.a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import com.mob.MobACService;
import com.mob.apc.APCException;
import com.mob.apc.b;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadPoolExecutor f13206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, d> f13207b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, byte[]> f13208c = new ConcurrentHashMap<>();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        f13206a = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            String packageName = componentName.getPackageName();
            f.a().b("[AIDLMessager][onServiceConnected] pkg: %s", packageName);
            this.f13207b.put(packageName, d.a(iBinder));
            byte[] bArrRemove = this.f13208c.remove(packageName);
            if (bArrRemove != null) {
                synchronized (bArrRemove) {
                    bArrRemove.notifyAll();
                }
            }
        } catch (Throwable th) {
            f.a().b("[AIDLMessager][onServiceConnected] exception: %s", th.getMessage());
            f.a().a(th);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            String packageName = componentName.getPackageName();
            f.a().b("[AIDLMessager][onServiceDisconnected] pkg: %s", packageName);
            this.f13207b.remove(packageName);
        } catch (Throwable th) {
            f.a().a(th);
            f.a().b("[AIDLMessager][onServiceDisconnected] exception: %s", th.getMessage());
        }
    }

    public com.mob.apc.a a(String str, String str2, com.mob.apc.a aVar, long j) throws Throwable {
        e eVarTake;
        f.a().b("[sendAIDLMessage] pkg: %s, businessID: %s, apcMessage: %s, timeout: %s", str, str2, aVar, Long.valueOf(j));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        try {
            Runnable runnableA = a(str, new e(aVar, str2, j), j, linkedBlockingQueue);
            if (j <= 0) {
                eVarTake = linkedBlockingQueue.take();
            } else {
                e eVarPoll = linkedBlockingQueue.poll(j, TimeUnit.MILLISECONDS);
                if (eVarPoll == null) {
                    f13206a.remove(runnableA);
                }
                eVarTake = eVarPoll;
            }
            if (eVarTake != null) {
                com.mob.apc.a aVar2 = eVarTake.f13219a;
                if (aVar2 != null) {
                    return aVar2;
                }
                APCException aPCException = eVarTake.d;
                if (aPCException != null) {
                    throw aPCException;
                }
            }
            throw new APCException("[sendAIDLMessage] callback is null or timeout.");
        } catch (Throwable th) {
            f.a().b("[sendAIDLMessage] exception: %s", th.getMessage());
            throw new APCException(th);
        }
    }

    private Runnable a(final String str, final e eVar, final long j, final BlockingQueue<e> blockingQueue) {
        Runnable runnable = new Runnable() { // from class: com.mob.apc.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        b.this.a(str, eVar);
                        blockingQueue.offer(b.this.a(str, eVar, j));
                    } catch (Throwable th) {
                        f.a().a(th);
                    }
                } catch (Throwable th2) {
                    e eVar2 = null;
                    try {
                        e eVar3 = new e(null, eVar.f13220b, j);
                        try {
                            if (th2 instanceof APCException) {
                                eVar3.d = th2;
                            }
                            blockingQueue.offer(eVar3);
                        } catch (Throwable th3) {
                            th = th3;
                            eVar2 = eVar3;
                            blockingQueue.offer(eVar2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            }
        };
        f13206a.execute(runnable);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(String str, e eVar, long j) throws Throwable {
        boolean zA;
        boolean zBindService;
        f.a().b("[realSendAIDLMessage] pkg: %s, InnerMessage: %s, timeout: %s", str, eVar, Long.valueOf(j));
        d dVar = this.f13207b.get(str);
        if (dVar != null) {
            try {
                if (dVar.isBinderAlive()) {
                    f.a().b("[realSendAIDLMessage] serverBinder %s is alive.", str);
                    return dVar.a(eVar);
                }
            } catch (RemoteException e) {
                f.a().b("[realSendAIDLMessage] serverBinder send error: %s %s", str, e.getMessage());
                f.a().a(e);
            }
        }
        Intent intent = new Intent();
        intent.setClassName(str, MobACService.class.getName());
        try {
            f.a().a("check alive, pkg: " + str, new Object[0]);
            b.a aVarB = c.a().b();
            if (aVarB != null) {
                zA = aVarB.a(str);
            } else {
                f.a().a("WARNING: mgsRequestListener null, can not check alive", new Object[0]);
                zA = false;
            }
            f.a().a("is tgt alv: " + zA, new Object[0]);
            if (zA) {
                if (Build.VERSION.SDK_INT >= 34) {
                    zBindService = com.mob.apc.b.a().bindService(intent, this, 513);
                } else {
                    zBindService = com.mob.apc.b.a().bindService(intent, this, 1);
                }
            } else {
                f.a().a("can not rebnd acSvc, msg can not be send ", new Object[0]);
                zBindService = false;
            }
            f.a().b("[realSendAIDLMessage] rebind service: %s %s", str, Boolean.valueOf(zBindService));
            if (zBindService) {
                try {
                    byte[] bArr = this.f13208c.get(str);
                    if (bArr == null) {
                        bArr = new byte[0];
                        this.f13208c.put(str, bArr);
                    }
                    synchronized (bArr) {
                        bArr.wait(j);
                    }
                    d dVar2 = this.f13207b.get(str);
                    f.a().b("[realSendAIDLMessage] rebind service binder: %s %s", str, dVar2);
                    if (dVar2 != null) {
                        try {
                            return dVar2.a(eVar);
                        } catch (RemoteException e2) {
                            throw new APCException(1004, String.format("service binder %s send message RemoteException: %s", str, e2.getMessage()));
                        }
                    }
                    throw new APCException(1001, String.format("service binder %s is null or timeout", str));
                } catch (Throwable th) {
                    f.a().b("[realSendAIDLMessage] service binder %s send exception: %s", str, th.getMessage());
                    throw new APCException(th);
                }
            }
            throw new APCException(1003, String.format("service %s bind failed", str));
        } catch (Throwable th2) {
            throw new APCException(1002, "service bind exception: " + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, e eVar) {
        com.mob.apc.a aVar;
        if (eVar == null || (aVar = eVar.f13219a) == null) {
            return;
        }
        b.a aVarB = c.a().b();
        int i = aVar.f13199a;
        f.a().a("APCMessageType: " + i, new Object[0]);
        if (i != 1 && i != 2) {
            if (i == 1001) {
                f.a().a("Need GD. busType: 1", new Object[0]);
                if (aVarB != null) {
                    aVarB.a(1, str);
                    return;
                }
                return;
            }
            if (i != 1003) {
                if (i != 9004) {
                    return;
                }
                f.a().a("Need GD. busType: 2", new Object[0]);
                if (aVarB != null) {
                    aVarB.a(2, str);
                    return;
                }
                return;
            }
        }
        f.a().a("No need to call GD.", new Object[0]);
    }
}
