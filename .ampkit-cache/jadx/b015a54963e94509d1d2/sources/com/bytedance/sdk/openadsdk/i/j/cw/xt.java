package com.bytedance.sdk.openadsdk.i.j.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import defpackage.xy4;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class xt {

    public static class j {
        private Function<SparseArray<Object>, Object> j;

        public j(Function<SparseArray<Object>, Object> function) {
            this.j = function;
        }

        public IMediationAdSlot j() {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, 8260031);
            Object objApply = this.j.apply(sparseArray);
            if (objApply instanceof IMediationAdSlot) {
                return (IMediationAdSlot) objApply;
            }
            return null;
        }
    }

    public static final SparseArray<Object> j(final AdSlot adSlot) {
        if (adSlot == null) {
            return new SparseArray<>();
        }
        xy4 xy4VarA = xy4.a();
        xy4VarA.h(260001, adSlot.getAdId());
        xy4VarA.h(260002, adSlot.getCreativeId());
        xy4VarA.h(260003, adSlot.getExt());
        xy4VarA.h(260004, adSlot.getCodeId());
        xy4VarA.i(260005, adSlot.isAutoPlay());
        xy4VarA.e(260006, adSlot.getImgAcceptedWidth());
        xy4VarA.e(260007, adSlot.getImgAcceptedHeight());
        xy4VarA.d(260008, adSlot.getExpressViewAcceptedWidth());
        xy4VarA.d(260009, adSlot.getExpressViewAcceptedHeight());
        xy4VarA.i(260010, adSlot.isSupportDeepLink());
        xy4VarA.i(260011, adSlot.isSupportRenderConrol());
        xy4VarA.e(2600012, adSlot.getAdCount());
        xy4VarA.h(260013, adSlot.getMediaExtra());
        xy4VarA.h(260014, adSlot.getUserID());
        xy4VarA.e(260015, adSlot.getOrientation());
        xy4VarA.e(260016, adSlot.getNativeAdType());
        xy4VarA.g(260017, adSlot.getExternalABVid());
        xy4VarA.e(260018, adSlot.getAdloadSeq());
        xy4VarA.h(260019, adSlot.getPrimeRit());
        xy4VarA.e(260020, adSlot.getAdType());
        xy4VarA.h(260021, adSlot.getBidAdm());
        xy4VarA.h(260022, adSlot.getUserData());
        xy4VarA.g(260023, j(adSlot.getAdLoadType()));
        xy4VarA.g(260024, new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.xt.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return adSlot.getRewardName();
            }
        });
        xy4VarA.g(260025, new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.xt.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adSlot.getRewardAmount());
            }
        });
        xy4VarA.g(260026, new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.j.cw.xt.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(adSlot.isSupportIconStyle());
            }
        });
        if (adSlot.getMediationAdSlot() != null) {
            xy4VarA.g(8260028, new com.bytedance.sdk.openadsdk.mediation.ad.j.j.xt.j(adSlot.getMediationAdSlot()));
        }
        return xy4VarA.k().sparseArray();
    }

    public static AdSlot j(SparseArray<Object> sparseArray) {
        AdSlot.Builder builder = new AdSlot.Builder();
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK != null) {
            builder.setAdId(valueSetK.stringValue(260001)).setCodeId(valueSetK.stringValue(260002)).setExt(valueSetK.stringValue(260003)).setCodeId(valueSetK.stringValue(260004)).setIsAutoPlay(valueSetK.booleanValue(260005)).setImageAcceptedSize(valueSetK.intValue(260006), valueSetK.intValue(260007)).setExpressViewAcceptedSize(valueSetK.floatValue(260008), valueSetK.floatValue(260009)).setSupportDeepLink(valueSetK.booleanValue(260010)).setAdCount(valueSetK.intValue(2600012)).setMediaExtra(valueSetK.stringValue(260013)).setUserID(valueSetK.stringValue(260014)).setExternalABVid((int[]) valueSetK.objectValue(260017, int[].class)).setAdloadSeq(valueSetK.intValue(260018)).setPrimeRit(valueSetK.stringValue(260019)).setAdType(valueSetK.intValue(260020)).withBid(valueSetK.stringValue(260021)).setUserData(valueSetK.stringValue(260022)).setAdLoadType(j(valueSetK.intValue(260023))).setMediationAdSlot(new j(az.j(valueSetK.objectValue(8260028, Object.class))).j()).setOrientation(valueSetK.intValue(260015)).setRewardName((String) valueSetK.objectValue(260024, String.class)).setRewardAmount(valueSetK.intValue(260025));
            if (valueSetK.booleanValue(260011)) {
                builder.supportRenderControl();
            }
        }
        return builder.build();
    }

    private static Integer j(TTAdLoadType tTAdLoadType) {
        if (tTAdLoadType == null) {
            return null;
        }
        if (tTAdLoadType == TTAdLoadType.UNKNOWN) {
            return -1;
        }
        if (tTAdLoadType == TTAdLoadType.LOAD) {
            return 3;
        }
        return tTAdLoadType == TTAdLoadType.PRELOAD ? 1 : null;
    }

    private static TTAdLoadType j(int i) {
        if (i == 3) {
            return TTAdLoadType.LOAD;
        }
        if (i == 1) {
            return TTAdLoadType.PRELOAD;
        }
        return TTAdLoadType.UNKNOWN;
    }
}
