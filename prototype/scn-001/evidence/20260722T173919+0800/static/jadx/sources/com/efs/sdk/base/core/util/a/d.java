package com.efs.sdk.base.core.util.a;

import androidx.annotation.NonNull;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f8300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> f8301b;

    public d(@NonNull String str) {
        b bVar = new b();
        this.f8300a = bVar;
        bVar.f8296a = str;
    }

    public final d a(@NonNull Map<String, String> map) {
        this.f8300a.f8297b = map;
        return this;
    }

    public final d a(String str, String str2) {
        b bVar = this.f8300a;
        if (bVar.f == null) {
            bVar.f = new HashMap(5);
        }
        this.f8300a.f.put(str, str2);
        return this;
    }

    public final d a(@NonNull AbsHttpListener absHttpListener) {
        if (this.f8301b == null) {
            this.f8301b = new ArrayList(5);
        }
        this.f8301b.add(absHttpListener);
        return this;
    }

    public final c a() {
        c cVar = new c(this.f8300a);
        List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> list = this.f8301b;
        if (list != null && list.size() > 0) {
            cVar.a(this.f8301b);
        }
        List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            cVar.a(httpListenerList);
        }
        return cVar;
    }
}
