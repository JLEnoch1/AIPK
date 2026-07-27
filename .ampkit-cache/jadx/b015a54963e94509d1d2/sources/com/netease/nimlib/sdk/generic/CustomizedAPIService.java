package com.netease.nimlib.sdk.generic;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.generic.param.GenericTypeAPICallParam;
import com.netease.nimlib.sdk.generic.result.GenericTypeAPICallResult;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("通用API服务")
public interface CustomizedAPIService {
    InvocationFuture<GenericTypeAPICallResult> invokeAPI(GenericTypeAPICallParam genericTypeAPICallParam);
}
