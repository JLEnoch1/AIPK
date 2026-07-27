package com.netease.nimlib.v2.g;

import com.netease.nimlib.sdk.v2.V2NIMErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends d {
    protected boolean a(String str, String str2) {
        if (com.netease.nimlib.c.m()) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.f("V2ServiceRemoteImpl", String.format("%s %s can only call in V2 model", str, str2));
        e().a(V2NIMErrorCode.V2NIM_ERROR_CODE_MISUSE).o();
        return false;
    }

    protected boolean a(String str) {
        if (!a("V2ServiceRemoteImpl", str)) {
            com.netease.nimlib.log.c.b.a.f("V2ServiceRemoteImpl", str + " checkV2ModeValid failed");
            return false;
        }
        if (com.netease.nimlib.e.a() != null) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.f("V2ServiceRemoteImpl", "logout failed, not login yet");
        V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE;
        a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
        return false;
    }
}
