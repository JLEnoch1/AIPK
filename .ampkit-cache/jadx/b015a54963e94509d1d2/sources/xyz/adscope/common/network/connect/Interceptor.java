package xyz.adscope.common.network.connect;

import xyz.adscope.common.network.Response;
import xyz.adscope.common.network.connect.http.Chain;

/* JADX INFO: loaded from: classes6.dex */
public interface Interceptor {
    Response intercept(Chain chain);
}
