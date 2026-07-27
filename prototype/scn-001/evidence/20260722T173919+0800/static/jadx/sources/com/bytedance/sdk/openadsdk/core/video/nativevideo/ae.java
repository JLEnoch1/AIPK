package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.widget.az;
import com.bytedance.sdk.openadsdk.widget.RoundImageView;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private m j;

    public ae(m mVar) {
        this.j = mVar;
    }

    public boolean j() {
        az azVar = this.j.f8178a;
        boolean zJ = azVar != null ? azVar.j() : false;
        StringBuilder sb = new StringBuilder("isVisible=");
        sb.append(zJ);
        sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
        sb.append(this.j.cw.getVisibility() == 0);
        vl.j("ClickCreativeListener", sb.toString());
        return zJ || this.j.cw.getVisibility() == 0;
    }

    public boolean xt() {
        View view;
        RoundImageView roundImageView;
        TextView textView;
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.j.ch)) {
            return true;
        }
        View view2 = this.j.tl;
        return (view2 != null && view2.getVisibility() == 0) || ((view = this.j.oq) != null && view.getVisibility() == 0) || (((roundImageView = this.j.qv) != null && roundImageView.getVisibility() == 0) || ((textView = this.j.vl) != null && textView.getVisibility() == 0));
    }
}
