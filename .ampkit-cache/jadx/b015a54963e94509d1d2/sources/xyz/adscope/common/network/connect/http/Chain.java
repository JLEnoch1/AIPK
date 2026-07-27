package xyz.adscope.common.network.connect.http;

import xyz.adscope.common.network.Request;
import xyz.adscope.common.network.Response;

/* JADX INFO: loaded from: classes6.dex */
public interface Chain {
    Call call();

    @Deprecated
    Call newCall();

    Response proceed(Request request);

    Request request();
}
