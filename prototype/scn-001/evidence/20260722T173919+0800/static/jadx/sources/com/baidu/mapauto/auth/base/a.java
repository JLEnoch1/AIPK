package com.baidu.mapauto.auth.base;

import com.baidu.mapauto.auth.AuthCore;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AuthCore.AuthParam f5188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5189c;

    public a(int i, AuthCore.AuthParam authParam, T t) {
        this.f5187a = i;
        this.f5188b = authParam;
        this.f5189c = t;
    }
}
