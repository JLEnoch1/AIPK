package com.bytedance.sdk.openadsdk.core.v.j;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.ws;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.v.j.j$j, reason: collision with other inner class name */
    public static class C0366j implements xt {
        C0366j() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.v.j.j.xt
        public void j(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.v.j.j.xt
        public void j(qv qvVar, com.bytedance.sdk.openadsdk.core.v.j.xt xtVar) {
        }
    }

    public interface xt {
        void j(int i, String str, Throwable th);

        void j(qv qvVar, com.bytedance.sdk.openadsdk.core.v.j.xt xtVar);
    }

    public static C0366j xt() {
        return new C0366j();
    }

    protected void j() {
    }

    public void j(com.bytedance.sdk.openadsdk.ws.xt xtVar, xt xtVar2, int i, int i2, String str) {
        j(xtVar, xtVar2, i, i2, ImageView.ScaleType.CENTER_INSIDE, str);
    }

    public void j(com.bytedance.sdk.openadsdk.ws.xt xtVar, xt xtVar2, int i, int i2, String str, int i3, ws wsVar, boolean z) {
        j(xtVar, xtVar2, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, wsVar, z);
    }

    public void j(com.bytedance.sdk.openadsdk.ws.xt xtVar, final xt xtVar2, int i, int i2, ImageView.ScaleType scaleType, String str) {
        com.bytedance.sdk.openadsdk.g.xt.j(xtVar.j).xt(xtVar.xt).j(i).xt(i2).cw(str).j(Bitmap.Config.RGB_565).j(scaleType).xt(!TextUtils.isEmpty(str)).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.v.j.j.1
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv qvVar) {
                j.this.j(qvVar, xtVar2);
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i3, String str2, Throwable th) {
                j.this.j(i3, str2, th, xtVar2);
            }
        });
        j();
    }

    public void j(com.bytedance.sdk.openadsdk.ws.xt xtVar, final xt xtVar2, int i, int i2, ImageView.ScaleType scaleType, String str, int i3, ws wsVar, boolean z) {
        com.bytedance.sdk.openadsdk.g.xt.j(xtVar.j).xt(xtVar.xt).j(i).xt(i2).cw(str).j(Bitmap.Config.RGB_565).j(scaleType).j(wsVar).j(z).xt(!TextUtils.isEmpty(str)).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.v.j.j.2
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv qvVar) {
                j.this.j(qvVar, xtVar2);
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i4, String str2, Throwable th) {
                j.this.j(i4, str2, th, xtVar2);
            }
        }, i3);
        j();
    }

    protected void j(qv qvVar, xt xtVar) {
        if (xtVar != null) {
            Object objCw = qvVar.cw();
            int iJ = j(qvVar);
            if (objCw instanceof byte[]) {
                xtVar.j(qvVar, new com.bytedance.sdk.openadsdk.core.v.j.xt((byte[]) objCw, iJ));
            } else if (objCw instanceof Bitmap) {
                xtVar.j(qvVar, new com.bytedance.sdk.openadsdk.core.v.j.xt((Bitmap) objCw, iJ));
            } else {
                xtVar.j(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int j(qv qvVar) {
        Map<String, String> mapAe = qvVar.ae();
        if (mapAe == null) {
            return 0;
        }
        try {
            String str = mapAe.get("image_size");
            if (str == null || !(str instanceof String)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    protected void j(int i, String str, Throwable th, xt xtVar) {
        if (xtVar != null) {
            xtVar.j(i, str, th);
        }
    }
}
