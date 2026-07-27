package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class em extends ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f19438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f19439c;

    public em(Context context, String str) {
        super(context, str);
        this.f19437a = 16777216;
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public em setLargeIcon(Bitmap bitmap) {
        if (m427b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                com.xiaomi.channel.commonutils.logger.b.m148a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.f19438b = bitmap;
            }
        }
        return this;
    }

    public em a(String str) {
        if (m427b() && !TextUtils.isEmpty(str)) {
            try {
                this.f19437a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.ep, android.app.Notification.Builder
    /* JADX INFO: renamed from: a */
    public ep setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    protected String mo424a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.ep, com.xiaomi.push.en
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo418a() {
        RemoteViews remoteViewsM423a;
        Bitmap bitmapA;
        if (!m427b() || this.f19438b == null) {
            m426b();
            return;
        }
        super.mo418a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(resources, "bg", "id", packageName);
        if (l.a(a()) >= 10) {
            remoteViewsM423a = m423a();
            bitmapA = a(this.f19438b, 30.0f);
        } else {
            remoteViewsM423a = m423a();
            bitmapA = this.f19438b;
        }
        remoteViewsM423a.setImageViewBitmap(iA, bitmapA);
        int iA2 = a(resources, RemoteMessageConst.Notification.ICON, "id", packageName);
        if (this.f19439c != null) {
            m423a().setImageViewBitmap(iA2, this.f19439c);
        } else {
            a(iA2);
        }
        int iA3 = a(resources, "title", "id", packageName);
        m423a().setTextViewText(iA3, ((ep) this).f470a);
        Map<String, String> map = ((ep) this).f472a;
        if (map != null && this.f19437a == 16777216) {
            a(map.get("notification_image_text_color"));
        }
        RemoteViews remoteViewsM423a2 = m423a();
        int i = this.f19437a;
        remoteViewsM423a2.setTextColor(iA3, (i == 16777216 || !m425a(i)) ? -1 : ViewCompat.MEASURED_STATE_MASK);
        setCustomContentView(m423a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean mo419a() {
        if (!l.m675a(a())) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(a().getResources(), "bg", "id", a().getPackageName()) == 0 || a(resources, RemoteMessageConst.Notification.ICON, "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || l.a(a()) < 9) ? false : true;
    }

    public em b(Bitmap bitmap) {
        if (m427b() && bitmap != null) {
            this.f19439c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.ep
    protected String b() {
        return null;
    }
}
