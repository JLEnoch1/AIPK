package com.bytedance.sdk.openadsdk.core.ugeno.component.countdown;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.adsdk.ugeno.r;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends com.bytedance.adsdk.ugeno.xt.cw<CycleCountDownView> {
    private String j;
    private String ll;
    private String oy;
    private String yl;

    public xt(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public CycleCountDownView j() {
        return new CycleCountDownView(this.xt);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "boxImage":
                ((CycleCountDownView) this.up).setBoxImage(null);
                r.j().xt().j(this.g, str2, new j.InterfaceC0198j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt.1
                    @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                    public void j(Bitmap bitmap) {
                        ((CycleCountDownView) ((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up).setBoxImage(bitmap);
                    }
                });
                break;
            case "before":
                this.j = str2;
                break;
            case "finish":
                this.yl = str2;
                break;
            case "text":
                this.oy = str2;
                break;
            case "after":
                this.ll = str2;
                break;
            case "boxFinishImage":
                r.j().xt().j(this.g, str2, new j.InterfaceC0198j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt.2
                    @Override // com.bytedance.adsdk.ugeno.j.InterfaceC0198j
                    public void j(Bitmap bitmap) {
                        ((CycleCountDownView) ((com.bytedance.adsdk.ugeno.xt.cw) xt.this).up).setBoxFinish(bitmap);
                    }
                });
                break;
        }
        ((CycleCountDownView) this.up).j(this.j, this.ll, this.oy, this.yl);
    }

    public void j(int i, int i2, int i3, boolean z) {
        T t = this.up;
        if (t != 0) {
            ((CycleCountDownView) t).j(i, i2, i3);
            ((CycleCountDownView) this.up).setCanSkip(z);
            ((CycleCountDownView) this.up).setClickable(z);
            ((CycleCountDownView) this.up).setEnabled(z);
        }
    }
}
