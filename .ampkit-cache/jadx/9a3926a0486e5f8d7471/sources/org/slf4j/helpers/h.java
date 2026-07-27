package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class h implements k5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f12713a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f12714b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f12715c = new LinkedBlockingQueue();

    @Override // k5.a
    public synchronized k5.b a(String str) {
        g gVar;
        gVar = (g) this.f12714b.get(str);
        if (gVar == null) {
            gVar = new g(str, this.f12715c, this.f12713a);
            this.f12714b.put(str, gVar);
        }
        return gVar;
    }

    public void b() {
        this.f12714b.clear();
        this.f12715c.clear();
    }

    public LinkedBlockingQueue c() {
        return this.f12715c;
    }

    public List d() {
        return new ArrayList(this.f12714b.values());
    }

    public void e() {
        this.f12713a = true;
    }
}
