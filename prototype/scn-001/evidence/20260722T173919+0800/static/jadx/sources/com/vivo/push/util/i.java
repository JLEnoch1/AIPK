package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import androidx.core.view.ViewCompat;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements BaseNotifyLayoutAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f19150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19151b;

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getNotificationLayout() {
        return this.f19150a.getIdentifier("push_notify", ResIdentify.RES_TYPE_LAYOUT, this.f19151b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getSuitIconId() {
        Resources resources;
        String str;
        if (j.f19154c) {
            resources = this.f19150a;
            str = "notify_icon_rom30";
        } else if (j.f19153b) {
            resources = this.f19150a;
            str = "notify_icon_rom20";
        } else {
            resources = this.f19150a;
            str = "notify_icon";
        }
        return resources.getIdentifier(str, "id", this.f19151b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getTitleColor() {
        int iIntValue;
        try {
            iIntValue = ((Integer) z.a("com.android.internal.R$color", "vivo_notification_title_text_color")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            return this.f19150a.getColor(iIntValue);
        }
        boolean z = j.f19154c;
        if (z) {
            return -1;
        }
        if (!j.f19153b) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (z) {
            return Color.parseColor("#ff999999");
        }
        return -1;
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final void init(Context context) {
        this.f19151b = context.getPackageName();
        this.f19150a = context.getResources();
    }
}
