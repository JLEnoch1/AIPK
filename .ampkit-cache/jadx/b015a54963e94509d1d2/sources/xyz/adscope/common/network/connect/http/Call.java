package xyz.adscope.common.network.connect.http;

import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import xyz.adscope.common.network.Kalle;
import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.Response;

/* JADX INFO: loaded from: classes6.dex */
public class Call {
    private static final Executor e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Request f28105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConnectInterceptor f28106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28107c;
    private boolean d;

    public Call(Request request) {
        this.f28105a = request;
    }

    public void asyncCancel() {
        e.execute(new Runnable() { // from class: xyz.adscope.common.network.connect.http.Call.1
            @Override // java.lang.Runnable
            public void run() {
                Call.this.cancel();
            }
        });
    }

    public void cancel() {
        if (this.d) {
            return;
        }
        this.d = true;
        ConnectInterceptor connectInterceptor = this.f28106b;
        if (connectInterceptor != null) {
            connectInterceptor.cancel();
        }
    }

    public Response execute() throws Exception {
        if (this.d) {
            throw new CancellationException("The request has been cancelled.");
        }
        this.f28107c = true;
        ArrayList arrayList = new ArrayList(Kalle.getConfig().getInterceptor());
        ConnectInterceptor connectInterceptor = new ConnectInterceptor();
        this.f28106b = connectInterceptor;
        arrayList.add(connectInterceptor);
        try {
            return new AppChain(arrayList, 0, this.f28105a, this).proceed(this.f28105a);
        } catch (Exception e2) {
            if (this.d) {
                throw new CancellationException("The request has been cancelled.");
            }
            throw e2;
        }
    }

    public boolean isCanceled() {
        return this.d;
    }

    public boolean isExecuted() {
        return this.f28107c;
    }
}
