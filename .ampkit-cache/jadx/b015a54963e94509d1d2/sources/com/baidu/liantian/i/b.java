package com.baidu.liantian.i;

import com.litepal_n.crud.LitePalSupport;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.bt;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f3983a = {"0", "1", "2", "3", "4", "5", GlobalSetting.NATIVE_UNIFIED_AD, GlobalSetting.UNIFIED_BANNER_AD, "8", "9", bt.at, "b", bt.aD, "d", "e", "f"};

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            return MessageDigest.getInstance(LitePalSupport.MD5).digest(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
