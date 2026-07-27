package com.netease.nimlib.v2.chatroom.b;

import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16964a;

    static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.indexOf("nimanon_") == 0;
    }

    public String a() {
        if (TextUtils.isEmpty(this.f16964a) || !a(this.f16964a)) {
            this.f16964a = "nimanon_" + UUID.randomUUID().toString();
        }
        return this.f16964a;
    }
}
