package com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationViewBinder;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up implements Function<SparseArray<Object>, Object> {
    private final IMediationViewBinder j;

    public up(IMediationViewBinder iMediationViewBinder) {
        this.j = iMediationViewBinder;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        switch (xy4.j(sparseArray).k().intValue(-99999987)) {
            case 271021:
                return Integer.class.cast(Integer.valueOf(this.j.getLayoutId()));
            case 271022:
                return Integer.class.cast(Integer.valueOf(this.j.getTitleId()));
            case 271023:
                return Integer.class.cast(Integer.valueOf(this.j.getDecriptionTextId()));
            case 271024:
                return Integer.class.cast(Integer.valueOf(this.j.getCallToActionId()));
            case 271025:
                return Integer.class.cast(Integer.valueOf(this.j.getIconImageId()));
            case 271026:
                return Integer.class.cast(Integer.valueOf(this.j.getMainImageId()));
            case 271027:
                return Integer.class.cast(Integer.valueOf(this.j.getMediaViewId()));
            case 271028:
                return Integer.class.cast(Integer.valueOf(this.j.getSourceId()));
            case 271029:
                return Integer.class.cast(Integer.valueOf(this.j.getGroupImage1Id()));
            case 271030:
                return Integer.class.cast(Integer.valueOf(this.j.getGroupImage2Id()));
            case 271031:
                return Integer.class.cast(Integer.valueOf(this.j.getGroupImage3Id()));
            case 271032:
                return Integer.class.cast(Integer.valueOf(this.j.getLogoLayoutId()));
            case 271033:
                return Integer.class.cast(Integer.valueOf(this.j.getShakeViewContainerId()));
            case 271034:
                return this.j.getExtras();
            default:
                return xy4.e.apply(sparseArray);
        }
    }
}
