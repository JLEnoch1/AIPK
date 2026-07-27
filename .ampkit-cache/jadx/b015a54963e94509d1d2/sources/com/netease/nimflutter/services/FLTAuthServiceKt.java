package com.netease.nimflutter.services;

import com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient;
import defpackage.k14;
import defpackage.pn1;
import java.util.Map;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class FLTAuthServiceKt {
    public static final Map<String, Object> toMap(V2NIMLoginClient v2NIMLoginClient) {
        pn1.f(v2NIMLoginClient, "<this>");
        return b0.k(k14.a("os", v2NIMLoginClient.getOs()), k14.a("loginTime", Long.valueOf(v2NIMLoginClient.getTimestamp())), k14.a("customTag", v2NIMLoginClient.getCustomTag()), k14.a("clientType", v2NIMLoginClient.getType()));
    }
}
