package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static volatile com.bykv.vk.openvk.component.video.api.j.xt cw = null;
    public static String j = null;
    private static int m = 1;
    private static String r;
    private static String up;
    public static volatile com.bykv.vk.openvk.component.video.api.j.xt xt;

    private static com.bykv.vk.openvk.component.video.api.j.xt ae() {
        if (xt == null) {
            synchronized (g.class) {
                if (xt == null) {
                    com.bykv.vk.openvk.component.video.j.j.j.j jVar = new com.bykv.vk.openvk.component.video.j.j.j.j();
                    xt = jVar;
                    jVar.j(g());
                    xt.up();
                }
            }
        }
        return xt;
    }

    public static long[] cw() {
        return new long[]{10485760, 20971520, 31457280, 20971520, 10485760, 20971520, 31457280, 20971520};
    }

    private static String g() {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        int iGr = v.xt().gr();
        m = iGr;
        String strXt = xt(iGr);
        j = strXt;
        return strXt;
    }

    public static com.bykv.vk.openvk.component.video.api.j.xt j(int i) {
        return i == 1 ? tl() : ae();
    }

    public static String m() {
        if (up == null) {
            up = j("image");
        }
        return up;
    }

    public static int r() {
        return m;
    }

    private static com.bykv.vk.openvk.component.video.api.j.xt tl() {
        if (cw == null) {
            synchronized (g.class) {
                if (cw == null) {
                    com.bytedance.sdk.component.vl.xt.j.j jVar = new com.bytedance.sdk.component.vl.xt.j.j();
                    cw = jVar;
                    jVar.j(g());
                    cw.up();
                }
            }
        }
        return cw;
    }

    public static String up() {
        if (r == null) {
            r = j("splash_image");
        }
        return r;
    }

    private static String xt(int i) {
        File fileJ;
        Context context = v.getContext();
        if (i == 1) {
            vl.j("CacheDirConstants", "使用内部存储");
            fileJ = com.bytedance.sdk.component.utils.m.xt(context, com.bytedance.sdk.openadsdk.core.multipro.xt.cw(), "tt_ad");
        } else {
            vl.j("CacheDirConstants", "使用外部存储");
            fileJ = com.bytedance.sdk.component.utils.m.j(context, com.bytedance.sdk.openadsdk.core.multipro.xt.cw(), "tt_ad");
        }
        if (fileJ.isFile()) {
            fileJ.delete();
        }
        if (!fileJ.exists()) {
            fileJ.mkdirs();
        }
        return fileJ.getAbsolutePath();
    }

    public static String j() {
        return g() + File.separator + "video_brand";
    }

    public static String j(String str) {
        return g() + File.separator + str;
    }

    public static String[] xt() {
        String strXt = xt(1);
        com.bytedance.sdk.component.vl.xt.j.j jVar = new com.bytedance.sdk.component.vl.xt.j.j();
        jVar.j(strXt);
        String strXt2 = xt(0);
        com.bytedance.sdk.component.vl.xt.j.j jVar2 = new com.bytedance.sdk.component.vl.xt.j.j();
        jVar2.j(strXt2);
        return new String[]{jVar.xt(), jVar.cw(), jVar.j(), jVar.r(), jVar2.xt(), jVar2.cw(), jVar2.j(), jVar2.r()};
    }
}
