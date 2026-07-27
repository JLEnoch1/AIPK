package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresPermission;
import com.beizi.fusion.c.j;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SplashAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f7193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f7194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7195c = false;

    @RequiresPermission("android.permission.INTERNET")
    public SplashAd(Context context, View view, String str, AdListener adListener, long j) {
        Log.d("BeiZis", " request SplashAd adUnitId:" + str);
        this.f7193a = new j(context, str, view, adListener, j);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f7194b = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public void cancel(Context context) {
        j jVar = this.f7193a;
        if (jVar != null) {
            jVar.j();
        }
    }

    public String getCustomExtraData() {
        j jVar = this.f7193a;
        if (jVar == null) {
            return null;
        }
        return jVar.t();
    }

    public String getCustomExtraJsonData() {
        j jVar = this.f7193a;
        if (jVar == null) {
            return null;
        }
        return jVar.v();
    }

    public int getECPM() {
        j jVar = this.f7193a;
        if (jVar != null) {
            return jVar.B();
        }
        return -1;
    }

    public Map getExtraData() {
        j jVar = this.f7193a;
        if (jVar == null) {
            return null;
        }
        return jVar.D();
    }

    public void loadAd(int i, int i2) {
        j jVar = this.f7193a;
        if (jVar == null || this.f7194b == null) {
            return;
        }
        jVar.b(i);
        this.f7193a.c(i2);
        this.f7193a.a(this.f7194b);
    }

    public void reportNotShow() {
        j jVar = this.f7193a;
        if (jVar != null) {
            jVar.C();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        j jVar = this.f7193a;
        if (jVar == null || map == null) {
            return;
        }
        jVar.b(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        j jVar = this.f7193a;
        if (jVar == null || map == null) {
            return;
        }
        jVar.a(map);
    }

    public void setBidResponse(String str) {
        j jVar = this.f7193a;
        if (jVar == null) {
            return;
        }
        jVar.g(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        j jVar = this.f7193a;
        if (jVar == null) {
            return;
        }
        jVar.c(map);
    }

    public void setSupportRegionClick(boolean z) {
        j jVar = this.f7193a;
        if (jVar != null) {
            jVar.a(z);
        }
    }

    public void show(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (this.f7195c) {
            return;
        }
        if (viewGroup == null) {
            Log.e("BeiZis", "parent can't be null !");
            return;
        }
        if (this.f7193a == null || (viewGroup2 = this.f7194b) == null) {
            return;
        }
        try {
            if (!(viewGroup2.getContext() instanceof Activity)) {
                this.f7193a.a(viewGroup.getContext());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        viewGroup.addView(this.f7194b);
        this.f7193a.A();
        this.f7195c = true;
    }

    @Deprecated
    public void loadAd() {
        ViewGroup viewGroup;
        j jVar = this.f7193a;
        if (jVar == null || (viewGroup = this.f7194b) == null) {
            return;
        }
        jVar.a(viewGroup);
    }
}
