package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.beizi.fusion.c.i;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RewardedVideoAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f7190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7192c;

    public RewardedVideoAd(Context context, String str, RewardedVideoAdListener rewardedVideoAdListener, long j, int i) {
        Log.d("BeiZis", " request RewardedVideoAd adUnitId:" + str);
        this.f7190a = new i(context, str, rewardedVideoAdListener, j, i);
    }

    public void destroy() {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.B();
        }
    }

    public String getCustomExtraData() {
        i iVar = this.f7190a;
        if (iVar == null) {
            return null;
        }
        return iVar.t();
    }

    public String getCustomExtraJsonData() {
        i iVar = this.f7190a;
        if (iVar == null) {
            return null;
        }
        return iVar.v();
    }

    public int getECPM() {
        i iVar = this.f7190a;
        if (iVar != null) {
            return iVar.A();
        }
        return -1;
    }

    public String getExtra() {
        return this.f7192c;
    }

    public String getUserId() {
        return this.f7191b;
    }

    public boolean isLoaded() {
        i iVar = this.f7190a;
        if (iVar != null) {
            return iVar.y();
        }
        return false;
    }

    public void loadAd() {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.z();
        }
    }

    public void sendLossNotificationWithInfo(Map map) {
        i iVar = this.f7190a;
        if (iVar == null || map == null) {
            return;
        }
        iVar.b(map);
    }

    public void sendWinNotificationWithInfo(Map map) {
        i iVar = this.f7190a;
        if (iVar == null || map == null) {
            return;
        }
        iVar.a(map);
    }

    public void setBidResponse(String str) {
        i iVar = this.f7190a;
        if (iVar == null) {
            return;
        }
        iVar.g(str);
    }

    public void setExtra(String str) {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.i(str);
        }
    }

    public void setRewardedVideoAdListener(RewardedVideoAdListener rewardedVideoAdListener) {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.a(rewardedVideoAdListener);
        }
    }

    public void setSpaceParam(Map<String, Object> map) {
        i iVar = this.f7190a;
        if (iVar == null) {
            return;
        }
        iVar.c(map);
    }

    public void setUserId(String str) {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.h(str);
        }
    }

    public void showAd(@NonNull Activity activity) {
        i iVar = this.f7190a;
        if (iVar != null) {
            iVar.a(activity);
        }
    }
}
