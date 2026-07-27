package com.baidu.mapapi.http;

import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class AsyncHttpClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4603a = 10000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4604b = 10000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f4605c = Executors.newCachedThreadPool();

    class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HttpClient.ProtoResultCallback f4606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4607b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(HttpClient.ProtoResultCallback protoResultCallback, String str) {
            super(null);
            this.f4606a = protoResultCallback;
            this.f4607b = str;
        }

        @Override // com.baidu.mapapi.http.AsyncHttpClient.b
        public void a() throws Throwable {
            HttpClient httpClient = new HttpClient("GET", this.f4606a);
            httpClient.setMaxTimeOut(AsyncHttpClient.this.f4603a);
            httpClient.setReadTimeOut(AsyncHttpClient.this.f4604b);
            httpClient.request(this.f4607b);
        }
    }

    private static abstract class b implements Runnable {
        private b() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            a();
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public void get(String str, HttpClient.ProtoResultCallback protoResultCallback) {
        if (str == null) {
            throw new IllegalArgumentException("URI cannot be null");
        }
        this.f4605c.submit(new a(protoResultCallback, str));
    }

    protected boolean isAuthorized() {
        int iPermissionCheck = PermissionCheck.permissionCheck();
        return iPermissionCheck == 0 || iPermissionCheck == 602 || iPermissionCheck == 601;
    }
}
