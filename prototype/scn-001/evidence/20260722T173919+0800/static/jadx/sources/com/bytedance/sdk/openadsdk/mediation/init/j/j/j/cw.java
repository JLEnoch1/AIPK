package com.bytedance.sdk.openadsdk.mediation.init.j.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;
import defpackage.xy4;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static final SparseArray<Object> j(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
        xy4 xy4VarA = xy4.a();
        if (mediationConfigUserInfoForSegment == null) {
            return null;
        }
        xy4VarA.g(265007, mediationConfigUserInfoForSegment.getCustomInfos());
        xy4VarA.h(265001, mediationConfigUserInfoForSegment.getUserId());
        xy4VarA.h(265002, mediationConfigUserInfoForSegment.getChannel());
        xy4VarA.h(265003, mediationConfigUserInfoForSegment.getSubChannel());
        xy4VarA.e(265004, mediationConfigUserInfoForSegment.getAge());
        xy4VarA.h(265005, mediationConfigUserInfoForSegment.getGender());
        xy4VarA.h(265006, mediationConfigUserInfoForSegment.getUserValueGroup());
        return xy4VarA.k().sparseArray();
    }
}
