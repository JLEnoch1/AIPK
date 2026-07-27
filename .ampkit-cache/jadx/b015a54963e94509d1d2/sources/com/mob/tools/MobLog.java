package com.mob.tools;

import com.mob.MobSDK;
import com.mob.commons.l;
import com.mob.tools.log.NLog;
import com.mob.tools.proguard.EverythingKeeper;

/* JADX INFO: loaded from: classes4.dex */
public class MobLog implements EverythingKeeper {
    public static synchronized NLog getInstance() {
        return NLog.getInstance(l.a("006]jefmhhgnhnke"), MobSDK.SDK_VERSION_CODE, l.a("009=fhfmhhfnTkQfmfmAi_hk"));
    }
}
