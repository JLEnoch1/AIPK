package com.bytedance.pangle.service.j;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.tl;
import com.bytedance.pangle.up;
import com.bytedance.sdk.openadsdk.api.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j extends up.j {
    private static volatile j xt;
    private final HashMap<ComponentName, IBinder> cw = new HashMap<>();
    private final HashMap<ComponentName, xt> r = new HashMap<>();
    private final C0268j<Intent> up = new C0268j<>();
    private final HashMap<ComponentName, com.bytedance.pangle.service.j> m = new HashMap<>();
    private final HashSet<ComponentName> ae = new HashSet<>();
    private final HashSet<ComponentName> tl = new HashSet<>();
    private final List<Runnable> g = new ArrayList();
    private final Handler j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.bytedance.pangle.service.j.j$j, reason: collision with other inner class name */
    class C0268j<T> extends HashMap<tl, T> {
        C0268j() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@Nullable Object obj) {
            if (super.containsKey(obj)) {
                return true;
            }
            if (!(obj instanceof tl)) {
                return false;
            }
            Iterator<tl> it = keySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    m.j(e);
                }
                if (it.next().j() == ((tl) obj).j()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public T remove(@Nullable Object obj) {
            tl next;
            T t = (T) super.remove(obj);
            if (t != null) {
                return t;
            }
            Iterator<tl> it = keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                try {
                } catch (RemoteException e) {
                    m.j(e);
                }
                if (next.j() == ((tl) obj).j()) {
                    break;
                }
            }
            return (T) super.remove(next);
        }
    }

    class xt extends HashSet<tl> {
        xt() {
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@Nullable Object obj) {
            if (super.contains(obj)) {
                return true;
            }
            if (!(obj instanceof tl)) {
                return false;
            }
            Iterator<tl> it = iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    m.j(e);
                }
                if (it.next().j() == ((tl) obj).j()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@Nullable Object obj) {
            tl tlVar;
            if (super.remove(obj)) {
                return true;
            }
            Iterator it = iterator();
            while (true) {
                if (!it.hasNext()) {
                    tlVar = null;
                    break;
                }
                tlVar = (tl) it.next();
                try {
                } catch (RemoteException e) {
                    m.j(e);
                }
                if (tlVar.j() == ((tl) obj).j()) {
                    break;
                }
            }
            return super.remove(tlVar);
        }
    }

    private j() {
    }

    public static j xt() {
        if (xt == null) {
            synchronized (j.class) {
                if (xt == null) {
                    xt = new j();
                }
            }
        }
        return xt;
    }

    @Override // com.bytedance.pangle.up.j, android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.bytedance.pangle.up
    public boolean bindService(final Intent intent, final tl tlVar, final int i, final String str) throws RemoteException {
        if (!Zeus.hasInit()) {
            this.g.add(new Runnable() { // from class: com.bytedance.pangle.service.j.j.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        j.this.j(intent, tlVar, i, str);
                    } catch (RemoteException e) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "pending bindService failed", e);
                    }
                }
            });
            return true;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return j(intent, tlVar, i, str);
        }
        this.j.post(new Runnable() { // from class: com.bytedance.pangle.service.j.j.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    j.this.j(intent, tlVar, i, str);
                } catch (RemoteException e) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "bindService failed", e);
                }
            }
        });
        return true;
    }

    public void cw() {
        for (Runnable runnable : this.g) {
            if (runnable != null) {
                this.j.post(runnable);
            }
        }
        this.g.clear();
    }

    @Override // com.bytedance.pangle.up
    public ComponentName startService(final Intent intent, final String str) {
        if (!Zeus.hasInit()) {
            this.g.add(new Runnable() { // from class: com.bytedance.pangle.service.j.j.2
                @Override // java.lang.Runnable
                public void run() {
                    j.this.j(intent, str);
                }
            });
        } else {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return j(intent, str);
            }
            this.j.post(new Runnable() { // from class: com.bytedance.pangle.service.j.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.j(intent, str);
                }
            });
        }
        return intent.getComponent();
    }

    @Override // com.bytedance.pangle.up
    public boolean stopService(final Intent intent, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt().j(intent.getComponent());
            return true;
        }
        this.j.post(new Runnable() { // from class: com.bytedance.pangle.service.j.j.3
            @Override // java.lang.Runnable
            public void run() {
                j.xt().j(intent.getComponent());
            }
        });
        return true;
    }

    @Override // com.bytedance.pangle.up
    public void unbindService(final tl tlVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            j(tlVar);
        } else {
            this.j.post(new Runnable() { // from class: com.bytedance.pangle.service.j.j.6
                @Override // java.lang.Runnable
                public void run() {
                    j.this.j(tlVar);
                }
            });
        }
    }

    private com.bytedance.pangle.service.j cw(Intent intent, String str) {
        boolean zLoadPlugin;
        ComponentName component = intent.getComponent();
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        try {
            zLoadPlugin = Zeus.loadPlugin(str);
        } catch (Exception e) {
            e = e;
            zLoadPlugin = false;
        }
        try {
            com.bytedance.pangle.service.j jVar = (com.bytedance.pangle.service.j) plugin.mClassLoader.loadClass(component.getClassName()).newInstance();
            jVar.attach(plugin);
            return jVar;
        } catch (Exception e2) {
            e = e2;
            ZeusLogger.errReport(ZeusLogger.TAG_SERVICE, "newServiceInstance failed! loadPlugin = ".concat(String.valueOf(zLoadPlugin)), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ComponentName j(Intent intent, String str) {
        ComponentName component = intent.getComponent();
        if (!this.m.containsKey(component)) {
            com.bytedance.pangle.service.j jVarXt = xt(intent, str);
            if (jVarXt == null) {
                return component;
            }
            this.m.put(component, jVarXt);
            this.ae.add(component);
        }
        com.bytedance.pangle.service.j jVar = this.m.get(component);
        if (jVar != null) {
            jVar.onStartCommand(intent, 0, 0);
        }
        return component;
    }

    private com.bytedance.pangle.service.j xt(Intent intent, String str) {
        com.bytedance.pangle.service.j jVarCw = cw(intent, str);
        if (jVarCw != null) {
            jVarCw.onCreate();
        }
        return jVarCw;
    }

    private boolean xt(ComponentName componentName) {
        if (!this.ae.contains(componentName)) {
            if (this.r.get(componentName) != null) {
                return false;
            }
            cw(componentName);
            return true;
        }
        if (!this.tl.contains(componentName) || this.r.containsKey(componentName)) {
            return false;
        }
        cw(componentName);
        return true;
    }

    private void cw(ComponentName componentName) {
        com.bytedance.pangle.service.j jVarRemove = this.m.remove(componentName);
        this.tl.remove(componentName);
        this.cw.remove(componentName);
        this.ae.remove(componentName);
        if (jVarRemove != null) {
            jVarRemove.onDestroy();
        }
    }

    public synchronized boolean j(ComponentName componentName) {
        if (!this.m.containsKey(componentName)) {
            return false;
        }
        this.tl.add(componentName);
        return xt(componentName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean j(Intent intent, tl tlVar, int i, String str) throws RemoteException {
        ComponentName component = intent.getComponent();
        if (!this.m.containsKey(component)) {
            com.bytedance.pangle.service.j jVarXt = xt(intent, str);
            if (jVarXt == null) {
                return false;
            }
            this.m.put(component, jVarXt);
        }
        com.bytedance.pangle.service.j jVar = this.m.get(component);
        if (!this.cw.containsKey(component)) {
            this.cw.put(component, jVar.onBind(intent));
        }
        IBinder iBinder = this.cw.get(component);
        if (iBinder != null) {
            if (this.r.containsKey(component)) {
                if (!this.r.get(component).contains(tlVar)) {
                    this.r.get(component).add(tlVar);
                    this.up.put(tlVar, intent);
                    tlVar.j(component, iBinder);
                }
            } else {
                xt xtVar = new xt();
                xtVar.add(tlVar);
                this.r.put(component, xtVar);
                this.up.put(tlVar, intent);
                tlVar.j(component, iBinder);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(tl tlVar) {
        for (ComponentName componentName : this.r.keySet()) {
            xt xtVar = this.r.get(componentName);
            if (xtVar.contains(tlVar)) {
                xtVar.remove(tlVar);
                Intent intentRemove = this.up.remove(tlVar);
                if (xtVar.size() == 0) {
                    this.r.remove(componentName);
                    com.bytedance.pangle.service.j jVar = this.m.get(componentName);
                    if (jVar != null) {
                        jVar.onUnbind(intentRemove);
                    }
                }
                xt(componentName);
                return;
            }
        }
    }
}
