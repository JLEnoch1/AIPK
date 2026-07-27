package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ep extends en {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19444a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Bitmap f468a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RemoteViews f469a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected CharSequence f470a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f471a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, String> f472a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected CharSequence f19445b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f474b;

    public ep(Context context, int i, String str) {
        super(context);
        this.f471a = str;
        this.f19444a = i;
        m420c();
    }

    public ep(Context context, String str) {
        super(context);
        this.f471a = str;
        m420c();
    }

    private Bitmap a() {
        return com.xiaomi.push.service.ac.a(g.m474a(a(), this.f471a));
    }

    private String c() {
        boolean zE = e();
        this.f474b = zE;
        return zE ? b() : mo424a();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private void m420c() {
        int iA = a(a().getResources(), c(), ResIdentify.RES_TYPE_LAYOUT, a().getPackageName());
        if (iA == 0) {
            com.xiaomi.channel.commonutils.logger.b.m148a("create RemoteViews failed, no such layout resource was found");
        } else {
            this.f469a = new RemoteViews(a().getPackageName(), iA);
            this.f473a = mo419a();
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m421c() {
        Map<String, String> map = this.f472a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    private void d() {
        super.setContentTitle(this.f470a);
        super.setContentText(this.f19445b);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m422d() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(this.f471a)) ? false : true;
    }

    private boolean e() {
        return m422d() && f();
    }

    private boolean f() {
        List<StatusBarNotification> listM735b = com.xiaomi.push.service.ao.a(a(), this.f471a).m735b();
        if (listM735b != null && !listM735b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM735b) {
                if (statusBarNotification.getId() == this.f19444a) {
                    if (statusBarNotification.getNotification() == null) {
                        return false;
                    }
                    return !r0.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    protected int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected Bitmap a(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final RemoteViews m423a() {
        return this.f469a;
    }

    @Override // com.xiaomi.push.en
    public en a(Map<String, String> map) {
        this.f472a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ep addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ep addAction(Notification.Action action) {
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ep setLargeIcon(Bitmap bitmap) {
        this.f468a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ep setContentTitle(CharSequence charSequence) {
        this.f470a = charSequence;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected abstract String mo424a();

    @Override // com.xiaomi.push.en
    /* JADX INFO: renamed from: a */
    protected void mo418a() {
        super.mo418a();
        Bundle bundle = new Bundle();
        if (m422d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f474b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        addExtras(bundle);
        if (m421c() || !com.xiaomi.push.service.ap.m736a(a().getContentResolver())) {
            d();
        }
    }

    protected void a(int i) {
        Bitmap bitmapA = a();
        if (bitmapA != null) {
            m423a().setImageViewBitmap(i, bitmapA);
            return;
        }
        int iB = g.b(a(), this.f471a);
        if (iB != 0) {
            m423a().setImageViewResource(i, iB);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo419a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected final boolean m425a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ep setContentText(CharSequence charSequence) {
        this.f19445b = charSequence;
        return this;
    }

    protected abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final void m426b() {
        super.setContentTitle(this.f470a);
        super.setContentText(this.f19445b);
        Bitmap bitmap = this.f468a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final boolean m427b() {
        return this.f473a;
    }
}
