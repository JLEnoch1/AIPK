package com.netease.nimlib.v2.g;

import android.content.Context;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f17225a;

    public c(Context context, int i) {
        this.f17225a = new a(context, i);
    }

    public <T> T a(Class<T> cls, d dVar) {
        this.f17225a.a(cls, dVar);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, this.f17225a);
    }
}
