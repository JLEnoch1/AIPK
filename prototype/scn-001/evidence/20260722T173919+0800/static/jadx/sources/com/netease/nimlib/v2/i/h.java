package com.netease.nimlib.v2.i;

import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile h f17360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, com.netease.nimlib.v2.i.b.b.a> f17361b = new HashMap();

    private h() {
    }

    public static h a() {
        if (f17360a == null) {
            synchronized (h.class) {
                if (f17360a == null) {
                    f17360a = new h();
                }
            }
        }
        return f17360a;
    }

    public void a(V2NIMMessage v2NIMMessage, com.netease.nimlib.v2.i.b.b.a aVar) {
        if (v2NIMMessage == null || aVar == null) {
            return;
        }
        this.f17361b.put(v2NIMMessage.getMessageClientId(), aVar);
    }

    public com.netease.nimlib.v2.i.b.b.a a(String str) {
        return this.f17361b.remove(str);
    }
}
