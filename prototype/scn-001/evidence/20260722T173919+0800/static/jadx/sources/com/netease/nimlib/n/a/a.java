package com.netease.nimlib.n.a;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f15500a = "unknown error";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Map<Integer, String> f15501b = new HashMap<Integer, String>() { // from class: com.netease.nimlib.n.a.a.1
        {
            put(302, "invalid username or password");
            put(403, "permission denied");
            put(404, "not exist");
            put(414, "parameter error");
            put(Integer.valueOf(TTAdConstant.VIDEO_COVER_URL_CODE), "connection error");
            put(13003, "黑名单用户禁止进入聊天室");
            V2NIMErrorCode v2NIMErrorCode = V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_BANNED;
            put(Integer.valueOf(v2NIMErrorCode.getCode()), v2NIMErrorCode.getDescription());
            V2NIMErrorCode v2NIMErrorCode2 = V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_IN_CHATROOM_BLOCK_LIST;
            put(Integer.valueOf(v2NIMErrorCode2.getCode()), v2NIMErrorCode2.getDescription());
            put(500, a.f15500a);
        }
    };
}
