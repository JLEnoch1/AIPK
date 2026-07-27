package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class eo extends ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19441a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19442b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Bitmap f466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19443c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private CharSequence f467c;

    public eo(Context context, int i, String str) {
        super(context, i, str);
        this.f19441a = 16777216;
        this.f19442b = 16777216;
        this.f19443c = 16777216;
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int iA = a(6.0f);
        remoteViews.setViewPadding(i, iA, 0, iA, 0);
        int i4 = z ? -1 : ViewCompat.MEASURED_STATE_MASK;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    public eo setLargeIcon(Bitmap bitmap) {
        if (m427b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                com.xiaomi.channel.commonutils.logger.b.m148a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f466b = bitmap;
            }
        }
        return this;
    }

    public eo a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (m427b()) {
            this.f467c = charSequence;
            this.f465a = pendingIntent;
        }
        return this;
    }

    public eo a(String str) {
        if (m427b() && !TextUtils.isEmpty(str)) {
            try {
                this.f19442b = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    protected String mo424a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.ep, com.xiaomi.push.en
    /* JADX INFO: renamed from: a */
    public void mo418a() {
        RemoteViews remoteViewsM423a;
        Bitmap bitmapA;
        boolean zM425a;
        RemoteViews remoteViewsM423a2;
        RemoteViews remoteViewsM423a3;
        Drawable drawableA;
        if (!m427b()) {
            m426b();
            return;
        }
        super.mo418a();
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        int iA = a(resources, RemoteMessageConst.Notification.ICON, "id", packageName);
        if (((ep) this).f468a == null) {
            a(iA);
        } else {
            m423a().setImageViewBitmap(iA, ((ep) this).f468a);
        }
        int iA2 = a(resources, "title", "id", packageName);
        int iA3 = a(resources, "content", "id", packageName);
        m423a().setTextViewText(iA2, ((ep) this).f470a);
        m423a().setTextViewText(iA3, ((ep) this).f19445b);
        if (!TextUtils.isEmpty(this.f467c)) {
            int iA4 = a(resources, "buttonContainer", "id", packageName);
            int iA5 = a(resources, "button", "id", packageName);
            int iA6 = a(resources, "buttonBg", "id", packageName);
            m423a().setViewVisibility(iA4, 0);
            m423a().setTextViewText(iA5, this.f467c);
            m423a().setOnClickPendingIntent(iA4, this.f465a);
            if (this.f19442b != 16777216) {
                int iA7 = a(70.0f);
                int iA8 = a(29.0f);
                m423a().setImageViewBitmap(iA6, com.xiaomi.push.service.ac.a(a(this.f19442b, iA7, iA8, iA8 / 2.0f)));
                m423a().setTextColor(iA5, m425a(this.f19442b) ? -1 : ViewCompat.MEASURED_STATE_MASK);
            }
        }
        int iA9 = a(resources, "bg", "id", packageName);
        int iA10 = a(resources, "container", "id", packageName);
        if (this.f19441a != 16777216) {
            if (l.a(a()) >= 10) {
                remoteViewsM423a3 = m423a();
                drawableA = a(this.f19441a, 984, 192, 30.0f);
            } else {
                remoteViewsM423a3 = m423a();
                drawableA = a(this.f19441a, 984, 192, 0.0f);
            }
            remoteViewsM423a3.setImageViewBitmap(iA9, com.xiaomi.push.service.ac.a(drawableA));
            remoteViewsM423a2 = m423a();
            zM425a = m425a(this.f19441a);
        } else {
            if (this.f466b == null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    m423a().setViewVisibility(iA, 8);
                    m423a().setViewVisibility(iA9, 8);
                    try {
                        bh.a((Object) this, "setStyle", t.a(a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.m148a("load class DecoratedCustomViewStyle failed");
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("miui.customHeight", true);
                addExtras(bundle);
                setCustomContentView(m423a());
            }
            if (l.a(a()) >= 10) {
                remoteViewsM423a = m423a();
                bitmapA = a(this.f466b, 30.0f);
            } else {
                remoteViewsM423a = m423a();
                bitmapA = this.f466b;
            }
            remoteViewsM423a.setImageViewBitmap(iA9, bitmapA);
            Map<String, String> map = ((ep) this).f472a;
            if (map != null && this.f19443c == 16777216) {
                c(map.get("notification_image_text_color"));
            }
            int i = this.f19443c;
            zM425a = i == 16777216 || !m425a(i);
            remoteViewsM423a2 = m423a();
        }
        a(remoteViewsM423a2, iA10, iA2, iA3, zM425a);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("miui.customHeight", true);
        addExtras(bundle2);
        setCustomContentView(m423a());
    }

    @Override // com.xiaomi.push.ep
    /* JADX INFO: renamed from: a */
    protected boolean mo419a() {
        if (!l.m675a(a())) {
            return false;
        }
        Resources resources = a().getResources();
        String packageName = a().getPackageName();
        return (a(resources, RemoteMessageConst.Notification.ICON, "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || a(resources, "content", "id", packageName) == 0) ? false : true;
    }

    public eo b(String str) {
        if (m427b() && !TextUtils.isEmpty(str)) {
            try {
                this.f19441a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.ep
    protected String b() {
        return "notification_colorful_copy";
    }

    public eo c(String str) {
        if (m427b() && !TextUtils.isEmpty(str)) {
            try {
                this.f19443c = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("parse colorful notification image text color error");
            }
        }
        return this;
    }
}
