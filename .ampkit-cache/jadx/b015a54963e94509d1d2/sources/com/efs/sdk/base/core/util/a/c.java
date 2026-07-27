package com.efs.sdk.base.core.util.a;

import androidx.annotation.NonNull;
import com.efs.sdk.base.http.HttpResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends com.efs.sdk.base.core.util.concurrent.d<HttpResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f8299a;

    c(@NonNull b bVar) {
        super(bVar);
        this.f8299a = bVar;
    }

    @NonNull
    public final HttpResponse b() {
        this.f8299a.e = "post";
        return a();
    }
}
