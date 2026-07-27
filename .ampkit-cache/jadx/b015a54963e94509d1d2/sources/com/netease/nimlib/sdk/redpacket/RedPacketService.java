package com.netease.nimlib.sdk.redpacket;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("红包服务")
public interface RedPacketService {
    InvocationFuture<String> getRedPacketAuthToken();
}
