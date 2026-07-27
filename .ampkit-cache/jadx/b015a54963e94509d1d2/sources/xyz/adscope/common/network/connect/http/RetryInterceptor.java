package xyz.adscope.common.network.connect.http;

import java.io.IOException;
import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.Interceptor;

/* JADX INFO: loaded from: classes6.dex */
public class RetryInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28114a;

    public RetryInterceptor(int i) {
        this.f28114a = i;
    }

    @Override // xyz.adscope.common.network.connect.Interceptor
    public Response intercept(Chain chain) throws IOException {
        try {
            return chain.proceed(chain.request());
        } catch (IOException e) {
            int i = this.f28114a;
            if (i <= 0) {
                throw e;
            }
            this.f28114a = i - 1;
            return intercept(chain);
        }
    }
}
