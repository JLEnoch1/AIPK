package com.bytedance.adsdk.lottie.up;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final String j;
    private static final String xt;

    public interface j<T> {
        void j(int i, String str);

        void j(T t);
    }

    static {
        StringBuilder sb = new StringBuilder("tt_derive");
        String str = File.separator;
        sb.append(str);
        sb.append("lottie");
        sb.append(str);
        sb.append("anim_img");
        j = sb.toString();
        xt = "tt_derive" + str + "lottie" + str + "anim_video";
    }

    public static String j(Context context) {
        return com.bytedance.sdk.component.utils.m.j(context, com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl(), j).getAbsolutePath();
    }

    public static String xt(Context context) {
        return com.bytedance.sdk.component.utils.m.j(context, com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl(), xt).getAbsolutePath();
    }

    public static void j(String str, Context context, final j<File> jVar) {
        if (context == null || TextUtils.isEmpty(str)) {
            if (jVar != null) {
                jVar.j(2, "url is empty");
                return;
            }
            return;
        }
        com.bytedance.sdk.component.g.xt.xt xtVarR = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().r();
        if (xtVarR == null) {
            if (jVar != null) {
                jVar.j(3, "exec is null");
            }
        } else {
            final String strJ = j(context);
            final String strXt = com.bytedance.sdk.component.utils.up.xt(str);
            xtVarR.j(str);
            xtVarR.j(strJ, strXt);
            xtVarR.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.adsdk.lottie.up.xt.1
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    if (jVar != null) {
                        File file = new File(strJ, strXt);
                        if (file.exists()) {
                            jVar.j(file);
                        } else {
                            jVar.j(4, "file not exist");
                        }
                    }
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                    j jVar2 = jVar;
                    if (jVar2 != null) {
                        jVar2.j(1, "net err: " + iOException.getMessage());
                    }
                }
            });
        }
    }
}
