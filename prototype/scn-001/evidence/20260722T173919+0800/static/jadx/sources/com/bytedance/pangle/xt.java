package com.bytedance.pangle;

import android.os.Build;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.bytedance.pangle.flipped.FlippedV2Impl;
import com.bytedance.pangle.log.IZeusReporter;
import com.umeng.analytics.pro.cj;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static boolean cw() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static void j() {
        GlobalParam.getInstance().getReporter().saveRecord(IZeusReporter.ZEUS_STAGE_FLIPPED, cj.r);
        xt().invokeHiddenApiRestrictions();
        GlobalParam.getInstance().getReporter().saveRecord(IZeusReporter.ZEUS_STAGE_FLIPPED, ConstantHelper.LOG_FINISH);
    }

    private static boolean r() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    private static com.bytedance.pangle.flipped.cw xt() {
        return cw() ? new FlippedV2Impl() : r() ? new com.bytedance.pangle.flipped.xt() : new com.bytedance.pangle.flipped.j();
    }
}
