package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LogDto f8207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f8208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8209c;

    public f(LogDto logDto, d dVar, String str) {
        this.f8207a = logDto;
        this.f8208b = dVar;
        this.f8209c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        LogDto logDto = this.f8207a;
        HttpResponse httpResponse = (logDto == null || (dVar = this.f8208b) == null) ? new HttpResponse() : dVar.a(logDto, true);
        e.a().a(this.f8209c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f8209c = null;
        this.f8208b = null;
    }
}
