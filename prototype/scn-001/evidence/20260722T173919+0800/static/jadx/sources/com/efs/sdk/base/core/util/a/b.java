package com.efs.sdk.base.core.util.a;

import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.efs.sdk.base.core.util.concurrent.c<HttpResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f8296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map<String, String> f8297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f8298c;
    public File d;
    public String e;
    public Map<String, String> f;
    public boolean g = false;

    @Override // com.efs.sdk.base.core.util.concurrent.c
    @Nullable
    public final /* synthetic */ HttpResponse a() {
        String str = this.e;
        str.hashCode();
        if (str.equals("get")) {
            return HttpEnv.getInstance().getHttpUtil().get(this.f8296a, this.f8297b);
        }
        if (str.equals("post")) {
            byte[] bArr = this.f8298c;
            return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f8296a, this.f8297b, this.d) : this.g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f8296a, this.f8297b, this.f8298c) : HttpEnv.getInstance().getHttpUtil().post(this.f8296a, this.f8297b, this.f8298c);
        }
        Log.e("efs.util.http", "request not support method '" + this.e + "'");
        return null;
    }
}
