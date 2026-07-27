package com.bytedance.adsdk.lottie;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class kt {
    private final tl cw;
    private final Map<String, String> j;
    private boolean r;
    private final LottieAnimationView xt;

    kt() {
        this.j = new HashMap();
        this.r = true;
        this.xt = null;
        this.cw = null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String cw(String str, String str2) {
        if (this.r && this.j.containsKey(str2)) {
            return this.j.get(str2);
        }
        String strJ = j(str, str2);
        if (this.r) {
            this.j.put(str2, strJ);
        }
        return strJ;
    }

    public String j(String str) {
        return str;
    }

    public String j(String str, String str2) {
        return j(str2);
    }

    public void xt(String str, String str2) {
        this.j.put(str, str2);
        j();
    }

    private void j() {
        LottieAnimationView lottieAnimationView = this.xt;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        tl tlVar = this.cw;
        if (tlVar != null) {
            tlVar.invalidateSelf();
        }
    }

    public kt(LottieAnimationView lottieAnimationView) {
        this.j = new HashMap();
        this.r = true;
        this.xt = lottieAnimationView;
        this.cw = null;
    }
}
