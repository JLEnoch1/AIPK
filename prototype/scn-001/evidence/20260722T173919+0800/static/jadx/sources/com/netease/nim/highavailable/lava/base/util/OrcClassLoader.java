package com.netease.nim.highavailable.lava.base.util;

import com.netease.nim.highavailable.lava.base.annotation.Keep;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class OrcClassLoader {
    @Keep
    static Object getClassLoader() {
        return OrcClassLoader.class.getClassLoader();
    }
}
