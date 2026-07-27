package com.netease.nimlib.v2.b;

import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, V2NIMMessageSendingState> f16895a = new HashMap();

    public static void a() {
        f16895a.clear();
    }

    public static V2NIMMessageSendingState b(String str) {
        return f16895a.get(str);
    }

    public static void a(String str, V2NIMMessageSendingState v2NIMMessageSendingState) {
        f16895a.put(str, v2NIMMessageSendingState);
    }

    public static void a(String str) {
        f16895a.remove(str);
    }
}
