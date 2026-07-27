package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SysUpdateObservable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile SysUpdateObservable f5491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SysUpdateObserver> f5492b;

    private SysUpdateObservable() {
        this.f5492b = null;
        this.f5492b = new ArrayList();
    }

    public static SysUpdateObservable getInstance() {
        if (f5491a == null) {
            synchronized (SysUpdateObservable.class) {
                if (f5491a == null) {
                    f5491a = new SysUpdateObservable();
                }
            }
        }
        return f5491a;
    }

    public synchronized void addObserver(SysUpdateObserver sysUpdateObserver) {
        this.f5492b.add(sysUpdateObserver);
    }

    public synchronized void init(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.init(str);
            }
        }
    }

    public synchronized void updateCuid(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateCuid(str);
            }
        }
    }

    public synchronized void updateNetworkInfo(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkInfo(context);
            }
        }
    }

    public synchronized void updateNetworkProxy(Context context) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateNetworkProxy(context);
            }
        }
    }

    public synchronized void updatePhoneInfo(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updatePhoneInfo(str);
            }
        }
    }

    public synchronized void updateZid(String str) {
        for (SysUpdateObserver sysUpdateObserver : this.f5492b) {
            if (sysUpdateObserver != null) {
                sysUpdateObserver.updateZid(str);
            }
        }
    }
}
