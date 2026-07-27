package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LogDto f8210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f8211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8212c;

    public g(LogDto logDto, d dVar, String str) {
        this.f8210a = logDto;
        this.f8211b = dVar;
        this.f8212c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar;
        LogDto logDto = this.f8210a;
        HttpResponse httpResponse = (logDto == null || (dVar = this.f8211b) == null) ? new HttpResponse() : dVar.a(logDto, true);
        e.a().b(this.f8212c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.f8212c = null;
        this.f8211b = null;
    }
}
