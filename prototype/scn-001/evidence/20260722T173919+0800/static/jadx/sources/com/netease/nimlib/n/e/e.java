package com.netease.nimlib.n.e;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.apm.b.b<com.netease.nimlib.n.c.i> {
    public static final Parcelable.Creator<e> CREATOR = new Parcelable.Creator<e>() { // from class: com.netease.nimlib.n.e.e.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i) {
            return new e[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15601b = false;

    public e() {
    }

    @Override // com.netease.nimlib.apm.b.b
    public Map<String, Object> a(Map<String, Object> map) {
        if (g() != null) {
            map.put(com.umeng.ccg.a.z, g());
        }
        map.put(com.umeng.analytics.pro.f.p, Long.valueOf(c()));
        map.put("duration", Long.valueOf(h()));
        map.put("succeed", Boolean.valueOf(i()));
        if (!TextUtils.isEmpty(s())) {
            map.put(CrashHianalyticsData.PROCESS_ID, s());
        }
        List<com.netease.nimlib.n.c.i> listM = m();
        if (listM != null) {
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.n.c.i iVar : listM) {
                if (iVar != null) {
                    arrayList.add(iVar.d());
                }
            }
            map.put("extension", arrayList);
        }
        return map;
    }

    public void d(String str) {
        this.f15600a = str;
    }

    @Override // com.netease.nimlib.apm.b.b
    public boolean equals(@Nullable Object obj) {
        return super.equals(obj) && (obj instanceof e) && TextUtils.equals(this.f15600a, ((e) obj).f15600a);
    }

    @Override // com.netease.nimlib.apm.b.b
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f15600a);
    }

    @Override // com.netease.nimlib.apm.b.b
    public long o() {
        return 20000L;
    }

    @Override // com.netease.nimlib.apm.b.b
    public String p() {
        return "login";
    }

    @Override // com.netease.nimlib.apm.b.b
    public Parcelable.Creator<com.netease.nimlib.n.c.i> r() {
        return com.netease.nimlib.n.c.i.CREATOR;
    }

    public String s() {
        return this.f15600a;
    }

    public boolean t() {
        return "auto_login".equals(g());
    }

    @Override // com.netease.nimlib.apm.b.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f15600a);
    }

    public void d(boolean z) {
        this.f15601b = z;
    }

    protected e(Parcel parcel) {
        a(parcel);
    }

    @Override // com.netease.nimlib.apm.b.b
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15600a = parcel.readString();
    }
}
