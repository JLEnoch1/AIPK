package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.beizi.fusion.c.k;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UnifiedCustomAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f7196a;

    public UnifiedCustomAd(Context context, String str, NativeAdListener nativeAdListener, long j, int i) {
        this.f7196a = new k(context, str, nativeAdListener, j, i);
    }

    public void destroy() {
        k kVar = this.f7196a;
        if (kVar != null) {
            kVar.A();
        }
    }

    public String getCustomExtraData() {
        k kVar = this.f7196a;
        if (kVar == null) {
            return null;
        }
        return kVar.t();
    }

    public String getCustomExtraJsonData() {
        k kVar = this.f7196a;
        if (kVar == null) {
            return null;
        }
        return kVar.v();
    }

    public boolean isLoaded() {
        k kVar = this.f7196a;
        if (kVar != null) {
            return kVar.z();
        }
        return false;
    }

    public void loadAd() {
        k kVar = this.f7196a;
        if (kVar != null) {
            kVar.y();
        }
    }

    public void resume() {
        k kVar = this.f7196a;
        if (kVar != null) {
            kVar.B();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        k kVar = this.f7196a;
        if (kVar == null || map == null) {
            return;
        }
        kVar.b(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        k kVar = this.f7196a;
        if (kVar == null || map == null) {
            return;
        }
        kVar.a(map);
    }

    public void setBidResponse(String str) {
        k kVar = this.f7196a;
        if (kVar == null) {
            return;
        }
        kVar.g(str);
    }

    public void setSpaceParam(Map<String, Object> map) {
        k kVar = this.f7196a;
        if (kVar == null) {
            return;
        }
        kVar.c(map);
    }

    public void showAd(@NonNull Activity activity) {
        k kVar = this.f7196a;
        if (kVar != null) {
            kVar.a(activity);
        }
    }
}
