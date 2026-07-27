package com.bytedance.sdk.openadsdk.upie;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.ae.r;
import com.bytedance.sdk.component.g.xt.cw;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.az;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.m;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static final String j;
    private static volatile xt r;
    private static final String xt;
    private final com.bytedance.sdk.component.r.j.xt cw = new r.j().j("lottie_tpl_info").j(com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext()).j(1).j(com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl()).j();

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
        sb.append(MediaFormat.KEY_AUDIO);
        j = sb.toString();
        xt = "tt_derive" + str + "lottie" + str + "anim_img";
    }

    private xt() {
    }

    public void xt(String str, final j<Bitmap> jVar) {
        az azVarUp = com.bytedance.sdk.component.adexpress.j.j.j.j().up();
        if (azVarUp != null) {
            azVarUp.j(str).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.upie.xt.3
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv<Bitmap> qvVar) {
                    j jVar2;
                    try {
                        Bitmap bitmapCw = qvVar.cw();
                        if (bitmapCw == null || (jVar2 = jVar) == null) {
                            return;
                        }
                        jVar2.j(bitmapCw);
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str2, Throwable th) {
                    j jVar2 = jVar;
                    if (jVar2 != null) {
                        jVar2.j(i, "load ad pic fail: ".concat(String.valueOf(str2)));
                    }
                }
            }, 4);
        } else if (jVar != null) {
            jVar.j(-1, "imageCenter is null");
        }
    }

    public static xt j() {
        if (r == null) {
            synchronized (xt.class) {
                if (r == null) {
                    r = new xt();
                }
            }
        }
        return r;
    }

    public void j(Context context, com.bytedance.sdk.openadsdk.upie.j jVar) {
        if (jVar != null) {
            String strCw = jVar.cw();
            if (!TextUtils.isEmpty(strCw)) {
                xt(strCw, null);
            }
            String strJ = jVar.j();
            if (TextUtils.isEmpty(strJ) || !TextUtils.isEmpty(j(strJ))) {
                return;
            }
            j(strJ, (j<String>) null);
        }
    }

    public void j(final String str, final j<String> jVar) {
        cw cwVarUp = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().up();
        if (cwVarUp == null) {
            return;
        }
        cwVarUp.j(str);
        cwVarUp.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.upie.xt.1
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                String strR;
                boolean z = false;
                if (xtVar != null) {
                    try {
                        if (xtVar.tl() && (strR = xtVar.r()) != null) {
                            try {
                                vl.j("TTDeriveTplManager", "lottie content is ok, version: " + new JSONObject(strR).optString("v"));
                                xt.this.j(str, strR);
                                j jVar2 = jVar;
                                if (jVar2 != null) {
                                    jVar2.j(strR);
                                    return;
                                }
                                return;
                            } catch (JSONException e) {
                                vl.j(e);
                                if (jVar != null) {
                                    String message = e.getMessage();
                                    if (message != null && message.length() > 100) {
                                        message = message.substring(0, 100);
                                    }
                                    jVar.j(10006, "lottieJsonUrl加载失败0, " + message);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        vl.j(th);
                        j jVar3 = jVar;
                        if (jVar3 != null) {
                            jVar3.j(10001, "lottieJsonUrl加载失败2, " + th.getMessage());
                            return;
                        }
                        return;
                    }
                }
                j jVar4 = jVar;
                if (jVar4 != null) {
                    StringBuilder sb = new StringBuilder("lottieJsonUrl加载失败1, response is not null:");
                    sb.append(xtVar != null);
                    sb.append(", isSuccess:");
                    if (xtVar != null && xtVar.tl()) {
                        z = true;
                    }
                    sb.append(z);
                    jVar4.j(10001, sb.toString());
                }
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j(10001, "lottieJsonUrl加载失败3, " + iOException.getMessage());
                }
            }
        });
    }

    public void j(Context context, String str, final j<Bitmap> jVar) {
        az azVarUp = com.bytedance.sdk.component.adexpress.j.j.j.j().up();
        if (azVarUp != null) {
            azVarUp.j(str).cw(j(context)).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.upie.xt.2
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv<Bitmap> qvVar) {
                    j jVar2;
                    try {
                        Bitmap bitmapCw = qvVar.cw();
                        if (bitmapCw == null || (jVar2 = jVar) == null) {
                            return;
                        }
                        jVar2.j(bitmapCw);
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str2, Throwable th) {
                    j jVar2 = jVar;
                    if (jVar2 != null) {
                        jVar2.j(i, "load lottie pic fail: ".concat(String.valueOf(str2)));
                    }
                }
            }, 4);
        } else if (jVar != null) {
            jVar.j(-1, "imageCenter is null");
        }
    }

    public String j(String str) {
        String strXt = up.xt(str);
        if (TextUtils.isEmpty(strXt)) {
            return null;
        }
        return this.cw.xt(strXt, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2) {
        String strXt = up.xt(str);
        if (TextUtils.isEmpty(strXt)) {
            return;
        }
        this.cw.j(strXt, str2);
    }

    public String j(Context context) {
        return m.j(context, com.bytedance.sdk.component.adexpress.j.j.j.j().cw().vl(), xt).getAbsolutePath();
    }
}
