package com.mob.apc.a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.mob.MobACService;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MobACService f13202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f13203b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f13204c = new d() { // from class: com.mob.apc.a.a.1
        @Override // com.mob.apc.a.d
        public e a(e eVar) throws RemoteException {
            com.mob.apc.a aVar;
            f.a().b("APC msg received. msg: " + eVar, new Object[0]);
            if (a.this.f13203b) {
                f.a().b("inited: " + com.mob.apc.b.f13223a, new Object[0]);
                if (!com.mob.apc.b.f13223a) {
                    a.this.f13203b = false;
                    if (eVar != null && (aVar = eVar.f13219a) != null) {
                        Bundle bundle = new Bundle();
                        int i = aVar.f13199a;
                        if (i == 1001) {
                            bundle.putInt("acsActType", 1);
                        } else if (i == 9004) {
                            bundle.putInt("acsActType", 2);
                        }
                        bundle.putString("pkg", eVar.f13221c);
                        c.a().a(bundle);
                    }
                }
            }
            return c.a().a(eVar);
        }
    };

    public a(MobACService mobACService) {
        this.f13202a = mobACService;
    }

    public void b() {
        this.f13203b = false;
    }

    public boolean b(Intent intent) {
        return this.f13202a.a(intent);
    }

    public void a() {
        try {
            this.f13203b = true;
            com.mob.apc.b.a(this.f13202a.getApplicationContext());
        } catch (Throwable th) {
            f.a().a(th);
        }
    }

    public int a(Intent intent, int i, int i2) {
        return this.f13202a.a(intent, i, i2);
    }

    public IBinder a(Intent intent) {
        return this.f13204c;
    }
}
