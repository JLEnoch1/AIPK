package com.netease.nimlib.sdk.passthrough;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.passthrough.model.PassthroughProxyData;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("透传服务")
public interface PassthroughService {
    InvocationFuture<PassthroughProxyData> httpProxy(PassthroughProxyData passthroughProxyData);
}
