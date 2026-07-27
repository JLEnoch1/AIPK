package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.apm.b.b<com.netease.nimlib.n.c.d> {
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.netease.nimlib.n.e.d.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i) {
            return new d[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f15599b;

    public d() {
    }

    public void a(com.netease.nimlib.n.b.g gVar) {
        if (gVar == null) {
            this.f15599b = Integer.valueOf(com.netease.nimlib.n.b.g.UNKNOWN.a());
        } else {
            this.f15599b = Integer.valueOf(gVar.a());
        }
    }

    @Override // com.netease.nimlib.apm.b.b
    public void c(String str) {
        super.c(str);
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.netease.nimlib.apm.b.b
    public Integer j() {
        Integer numJ = super.j();
        return numJ == null ? Integer.valueOf(com.netease.nimlib.n.b.h.kUnknown.a()) : numJ;
    }

    @Override // com.netease.nimlib.apm.b.b
    public List<com.netease.nimlib.n.c.d> m() {
        return super.m();
    }

    @Override // com.netease.nimlib.apm.b.b
    public long o() {
        String strG = g();
        return (Objects.equals(strG, String.valueOf(com.netease.nimlib.n.b.f.kTCP.a())) || Objects.equals(strG, String.valueOf(com.netease.nimlib.n.b.f.kBusiness.a()))) ? ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT : this.f15599b == null ? super.o() : (!Objects.equals(strG, String.valueOf(com.netease.nimlib.n.b.f.kHTTP.a())) || this.f15599b.intValue() == com.netease.nimlib.n.b.g.UNKNOWN.a()) ? super.o() : ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "exceptions";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.n.c.d> r() {
        return com.netease.nimlib.n.c.d.CREATOR;
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f15598a);
        parcel.writeValue(this.f15599b);
    }

    protected d(Parcel parcel) {
        a(parcel);
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(List<com.netease.nimlib.n.c.d> list) {
        super.a(list);
    }

    public void a(com.netease.nimlib.n.b.f fVar) {
        if (fVar == null) {
            com.netease.nimlib.log.b.H("EMExceptionActions is null");
        } else {
            c(String.valueOf(fVar.a()));
        }
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        map.put(com.umeng.analytics.pro.f.p, Long.valueOf(c()));
        map.put("duration", Long.valueOf(h()));
        Object objJ = j();
        if (objJ != null) {
            map.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, objJ);
        }
        if (!TextUtils.isEmpty(this.f15598a)) {
            map.put(CrashHianalyticsData.PROCESS_ID, this.f15598a);
        }
        Object obj = this.f15599b;
        if (obj != null) {
            map.put("exception_service", obj);
        }
        List<com.netease.nimlib.n.c.d> listM = m();
        if (listM != null) {
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.n.c.d dVar : listM) {
                if (dVar != null) {
                    arrayList.add(dVar.d());
                }
            }
            map.put("extension", arrayList);
        }
        return map;
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15598a = parcel.readString();
        this.f15599b = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}
