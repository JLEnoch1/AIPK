package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ae f19212a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f202a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<w> f203a = new ArrayList();

    private ae(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f202a = applicationContext;
        if (applicationContext == null) {
            this.f202a = context;
        }
    }

    public static ae a(Context context) {
        if (f19212a == null) {
            synchronized (ae.class) {
                if (f19212a == null) {
                    f19212a = new ae(context);
                }
            }
        }
        return f19212a;
    }

    public int a(String str) {
        synchronized (this.f203a) {
            w wVar = new w();
            wVar.f241a = str;
            if (this.f203a.contains(wVar)) {
                for (w wVar2 : this.f203a) {
                    if (wVar2.equals(wVar)) {
                        return wVar2.f19257a;
                    }
                }
            }
            return 0;
        }
    }

    public synchronized String a(at atVar) {
        return this.f202a.getSharedPreferences("mipush_extra", 0).getString(atVar.name(), "");
    }

    public synchronized void a(at atVar, String str) {
        SharedPreferences sharedPreferences = this.f202a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(atVar.name(), str).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m168a(String str) {
        synchronized (this.f203a) {
            w wVar = new w();
            wVar.f19257a = 0;
            wVar.f241a = str;
            if (this.f203a.contains(wVar)) {
                this.f203a.remove(wVar);
            }
            this.f203a.add(wVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m169a(String str) {
        synchronized (this.f203a) {
            w wVar = new w();
            wVar.f241a = str;
            return this.f203a.contains(wVar);
        }
    }

    public void b(String str) {
        synchronized (this.f203a) {
            w wVar = new w();
            wVar.f241a = str;
            if (this.f203a.contains(wVar)) {
                Iterator<w> it = this.f203a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    w next = it.next();
                    if (wVar.equals(next)) {
                        wVar = next;
                        break;
                    }
                }
            }
            wVar.f19257a++;
            this.f203a.remove(wVar);
            this.f203a.add(wVar);
        }
    }

    public void c(String str) {
        synchronized (this.f203a) {
            w wVar = new w();
            wVar.f241a = str;
            if (this.f203a.contains(wVar)) {
                this.f203a.remove(wVar);
            }
        }
    }
}
