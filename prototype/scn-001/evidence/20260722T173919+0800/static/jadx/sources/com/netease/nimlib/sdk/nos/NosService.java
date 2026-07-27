package com.netease.nimlib.sdk.nos;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.nos.model.NosThumbParam;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("网易云存储服务")
public interface NosService {
    String convertDownloadUrlToCDNUrl(String str);

    AbortableFuture<Void> download(String str, NosThumbParam nosThumbParam, String str2);

    AbortableFuture<Void> downloadFileSecure(String str, String str2);

    InvocationFuture<String> getOriginUrlFromShortUrl(String str);

    InvocationFuture<String> getOriginUrlFromShortUrl(String str, String str2);

    AbortableFuture<String> upload(File file, String str);

    AbortableFuture<String> uploadAtScene(File file, String str, String str2);

    AbortableFuture<String> uploadEnableForce(File file, String str, String str2, boolean z);
}
