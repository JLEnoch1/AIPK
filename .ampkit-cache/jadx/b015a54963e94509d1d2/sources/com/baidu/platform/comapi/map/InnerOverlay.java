package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InnerOverlay extends Overlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f5851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Bundle f5852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5853c;
    public AppBaseMap mBaseMap;

    public InnerOverlay() {
        this.mBaseMap = null;
        this.f5851a = null;
        this.f5852b = null;
        this.f5853c = true;
    }

    public boolean IsOverlayShow() {
        AppBaseMap appBaseMap;
        return (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0 || !this.mBaseMap.LayersIsShow(this.mLayerID)) ? false : true;
    }

    public void SetMapParam(long j, AppBaseMap appBaseMap) {
        this.mLayerID = j;
        this.mBaseMap = appBaseMap;
    }

    public void SetOverlayShow(boolean z) {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = l.f5981a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.ShowLayers(this.mLayerID, z);
        if (l.f5981a) {
            l.a("InnerOverlay", "ShowLayer:" + this.mLayerID + Constants.COLON_SEPARATOR + z + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public void UpdateOverlay() {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = l.f5981a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.UpdateLayers(this.mLayerID);
        if (l.f5981a) {
            l.a("InnerOverlay", "UpdateLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public boolean addedToMapView() {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            long jCurrentTimeMillis = l.f5981a ? System.currentTimeMillis() : 0L;
            this.mLayerID = this.mBaseMap.AddLayer(getUpdateType(), getUpdateTimeInterval(), getLayerTag());
            if (l.f5981a) {
                l.a("InnerOverlay", "AddLayer:" + this.mLayerID + " type:" + this.mType + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
            }
            long j = this.mLayerID;
            if (j != 0) {
                this.mBaseMap.SetLayersClickable(j, this.f5853c);
                SetOverlayShow(getDefaultShowStatus());
                return true;
            }
        }
        return false;
    }

    public void clear() {
        long jCurrentTimeMillis = l.f5981a ? System.currentTimeMillis() : 0L;
        if (!TextUtils.isEmpty(this.f5851a)) {
            this.f5851a = null;
            AppBaseMap appBaseMap = this.mBaseMap;
            if (appBaseMap != null) {
                appBaseMap.ClearLayer(this.mLayerID);
            }
        }
        if (l.f5981a) {
            l.a("InnerOverlay", "ClearLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public String getData() {
        return this.f5851a;
    }

    public boolean getDefaultShowStatus() {
        return false;
    }

    public String getLayerTag() {
        return "default";
    }

    public Bundle getParam() {
        return this.f5852b;
    }

    public int getType() {
        return this.mType;
    }

    public int getUpdateTimeInterval() {
        return 0;
    }

    public int getUpdateType() {
        return 0;
    }

    public void setClickAble(boolean z) {
        this.f5853c = z;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        long j = this.mLayerID;
        if (j != 0) {
            this.mBaseMap.SetLayersClickable(j, z);
        }
    }

    public void setData(String str) {
        if (str != null) {
            this.f5851a = str;
        }
    }

    public void setFocus(int i, boolean z, String str) {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("uid", str);
        }
        this.mBaseMap.SetFocus(this.mLayerID, i, z, bundle);
    }

    public void setParam(Bundle bundle) {
        this.f5852b = bundle;
    }

    public void setType(int i) {
        this.mType = i;
    }

    public InnerOverlay(int i) {
        this.mBaseMap = null;
        this.f5851a = null;
        this.f5852b = null;
        this.f5853c = true;
        setType(i);
    }

    public void setFocus(int i, boolean z) {
        setFocus(i, z, null);
    }

    public InnerOverlay(int i, AppBaseMap appBaseMap) {
        this.mBaseMap = null;
        this.f5851a = null;
        this.f5852b = null;
        this.f5853c = true;
        setType(i);
        this.mBaseMap = appBaseMap;
    }
}
