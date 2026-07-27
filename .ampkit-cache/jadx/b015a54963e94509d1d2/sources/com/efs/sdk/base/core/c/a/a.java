package com.efs.sdk.base.core.c.a;

import com.efs.sdk.base.core.model.LogDto;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f8219a;

    public abstract void a(LogDto logDto);

    final void b(LogDto logDto) {
        a aVar = this.f8219a;
        if (aVar != null) {
            aVar.a(logDto);
        }
    }
}
