package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;
import com.baidu.platform.comapi.util.EglConfigUtils;

/* JADX INFO: loaded from: classes2.dex */
public class t {

    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    public static s a(SurfaceView surfaceView, a aVar, boolean z, Context context) {
        int i;
        int i2;
        f fVar = new f(surfaceView);
        fVar.a(3);
        if (z) {
            i = 1;
            i2 = 4;
        } else {
            i = 0;
            i2 = 0;
        }
        try {
            if (EglConfigUtils.isSupportConfig(8, 8, 8, 8, 24, 8)) {
                fVar.a(8, 8, 8, 8, 24, 8, i, i2);
            } else {
                fVar.a(true);
            }
        } catch (IllegalArgumentException unused) {
            fVar.a(true);
        }
        fVar.b(true);
        return fVar;
    }
}
