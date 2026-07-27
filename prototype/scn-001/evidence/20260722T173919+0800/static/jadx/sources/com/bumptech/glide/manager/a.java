package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import defpackage.iu1;
import defpackage.mu1;
import defpackage.o54;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
class a implements iu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<mu1> f7908a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7910c;

    a() {
    }

    @Override // defpackage.iu1
    public void a(@NonNull mu1 mu1Var) {
        this.f7908a.add(mu1Var);
        if (this.f7910c) {
            mu1Var.onDestroy();
        } else if (this.f7909b) {
            mu1Var.onStart();
        } else {
            mu1Var.onStop();
        }
    }

    @Override // defpackage.iu1
    public void b(@NonNull mu1 mu1Var) {
        this.f7908a.remove(mu1Var);
    }

    void c() {
        this.f7910c = true;
        Iterator it = o54.j(this.f7908a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onDestroy();
        }
    }

    void d() {
        this.f7909b = true;
        Iterator it = o54.j(this.f7908a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onStart();
        }
    }

    void e() {
        this.f7909b = false;
        Iterator it = o54.j(this.f7908a).iterator();
        while (it.hasNext()) {
            ((mu1) it.next()).onStop();
        }
    }
}
