package com.netease.nimlib.v2;

import android.util.Pair;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Integer> f17150a;

    static {
        HashSet hashSet = new HashSet();
        f17150a = hashSet;
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_FORBIDDEN.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_NOT_FOUND.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_PARAMETER_ERROR.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_MULTI_LOGIN_FORBIDDEN.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_SERVER_INTERNAL_ERROR.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_IM_DISABLED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_SERVICE_ADDRESS_INVALID.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_APPKEY_NOT_EXIST.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_BUNDLEID_CHECK_FAILED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_TOKEN.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ROBOT_NOT_ALLOWED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_NOT_EXIST.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_CHAT_BANNED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_BANNED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_IN_BLOCK_LIST.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_CHATROOM_CLOSED.getCode()));
        hashSet.add(Integer.valueOf(V2NIMErrorCode.V2NIM_ERROR_CODE_ACCOUNT_IN_CHATROOM_BLOCK_LIST.getCode()));
    }

    public static boolean a(int i) {
        return f17150a.contains(Integer.valueOf(i));
    }

    public static short b(int i) {
        Pair<Integer, Integer> pairC = c(i);
        return pairC == null ? (short) i : g.a(((Integer) pairC.first).intValue(), ((Integer) pairC.second).intValue());
    }

    private static Pair<Integer, Integer> c(int i) {
        if (i / ComplexPt.TEN_THOUSAND != 1) {
            return null;
        }
        int i2 = i % ComplexPt.TEN_THOUSAND;
        return new Pair<>(Integer.valueOf(i2 / 1000), Integer.valueOf(i2 % 1000));
    }
}
