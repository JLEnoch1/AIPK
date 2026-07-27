package com.taobao.accs.messenger;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.taobao.accs.utl.ALog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f17965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, d> f17966b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17967c;

    public a(Context context) {
        this.f17965a = context;
    }

    public d a(String str) {
        d dVar = this.f17966b.get(str);
        if (dVar == null || !dVar.a()) {
            return null;
        }
        return dVar;
    }

    public void b(String str, d dVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f17966b.remove(str, dVar);
        } else if (this.f17966b.get(str) == dVar) {
            this.f17966b.remove(str);
        }
    }

    public void a(String str, d dVar) {
        b(str, dVar);
        if (this.f17967c) {
            try {
                this.f17965a.unbindService(dVar);
            } catch (Exception e) {
                ALog.e("ConnectionManager", "disconnect error: " + e.getMessage(), new Object[0]);
            }
        }
    }

    public void a(String str, Intent intent) {
        d dVar = this.f17966b.get(str);
        if (dVar != null) {
            if (dVar.b()) {
                if (!dVar.c()) {
                    return;
                } else {
                    a(str, dVar);
                }
            } else {
                this.f17966b.remove(str);
            }
            dVar = null;
        }
        if (dVar == null) {
            d dVar2 = new d(this.f17965a, str, this);
            this.f17966b.put(str, dVar2);
            this.f17967c = this.f17965a.bindService(a(intent), dVar2, 1);
        }
    }

    private static Intent a(Intent intent) {
        Intent intent2 = (Intent) intent.clone();
        intent2.replaceExtras(new Bundle());
        return intent2;
    }
}
