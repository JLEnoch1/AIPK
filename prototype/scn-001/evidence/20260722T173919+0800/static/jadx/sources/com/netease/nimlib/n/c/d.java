package com.netease.nimlib.n.c;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.s;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.util.UriUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.apm.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15571c;
    private String d;
    private String e;
    private Boolean f = null;
    private Boolean g = null;
    private static final AtomicLong h = new AtomicLong(0);
    private static Pair<Long, Long> i = null;
    private static final AtomicLong j = new AtomicLong(0);
    private static Pair<Boolean, Boolean> k = null;
    public static final Parcelable.Creator<d> CREATOR = new Parcelable.Creator<d>() { // from class: com.netease.nimlib.n.c.d.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i2) {
            return new d[i2];
        }
    };

    public d() {
    }

    protected static JSONObject j() {
        boolean zA;
        boolean zA2;
        boolean zEquals;
        boolean zEquals2;
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.netease.nimlib.c.b();
        if (contextB == null) {
            return jSONObject;
        }
        long jE = com.netease.nimlib.biz.a.e();
        AtomicLong atomicLong = j;
        long jA = a(atomicLong.get());
        int i2 = 1;
        String str = "";
        if (atomicLong.get() <= 0 || jA >= jE) {
            try {
                zA2 = s.a(contextB, "android.permission.READ_EXTERNAL_STORAGE");
                try {
                    zA = s.a(contextB, "android.permission.WRITE_EXTERNAL_STORAGE");
                    try {
                        k = new Pair<>(Boolean.valueOf(zA2), Boolean.valueOf(zA));
                    } catch (Throwable th) {
                        th = th;
                        com.netease.nimlib.log.c.b.a.d("ExceptionEventExtension", "get permission info with error, e=" + th.getMessage(), th);
                        str = "get permission info with error, e=" + th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    zA = false;
                }
            } catch (Throwable th3) {
                th = th3;
                zA = false;
                zA2 = false;
            }
            boolean z = zA2;
            zEquals = zA;
            zEquals2 = z;
            j.set(SystemClock.elapsedRealtime());
        } else {
            Pair<Boolean, Boolean> pair = k;
            if (pair != null) {
                Boolean bool = Boolean.TRUE;
                zEquals2 = bool.equals(pair.first);
                zEquals = bool.equals(k.second);
            } else {
                str = String.format("have not reached frequency control while permission info is null. currentDelay: %s, targetDelay: %s", Long.valueOf(jA), Long.valueOf(jE));
                zEquals2 = false;
                zEquals = false;
            }
        }
        try {
            jSONObject.put("permission_read_storage", zEquals2 ? 1 : 0);
            if (!zEquals) {
                i2 = 0;
            }
            jSONObject.put("permission_write_storage", i2);
            long j2 = j.get();
            if (j2 > 0) {
                jSONObject.put("permission_info_delayed", a(j2));
            }
            if (w.b((CharSequence) str)) {
                jSONObject.put("update_permission_info_failed_reason", str);
            }
        } catch (Throwable th4) {
            com.netease.nimlib.log.c.b.a.d("ExceptionEventExtension", "generatePermissionInfo failed, e=" + th4.getMessage(), th4);
        }
        return jSONObject;
    }

    public void a(Integer num) {
        this.f15569a = num.intValue();
    }

    public void b(String str) {
        this.f15570b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.e = str;
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer e() {
        return Integer.valueOf(this.f15569a);
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return super.equals(obj) && this.f15569a == dVar.f15569a && this.f15571c == dVar.f15571c && Objects.equals(this.f15570b, dVar.f15570b) && Objects.equals(this.d, dVar.d) && Objects.equals(this.e, dVar.e) && Objects.equals(this.f, dVar.f) && Objects.equals(this.g, dVar.g);
    }

    public String f() {
        return this.f15570b;
    }

    public Integer g() {
        return Integer.valueOf(this.f15571c);
    }

    public String h() {
        return this.d;
    }

    @Override // com.netease.nimlib.apm.b.a
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), Integer.valueOf(this.f15569a), this.f15570b, Integer.valueOf(this.f15571c), this.d, this.e, this.f, this.g);
    }

    public Boolean i() {
        return this.f;
    }

    @Override // com.netease.nimlib.apm.b.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f15569a);
        parcel.writeString(this.f15570b);
        parcel.writeInt(this.f15571c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        Boolean bool = this.f;
        if (bool == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(Boolean.TRUE.equals(bool) ? 1 : 0);
        }
        Boolean bool2 = this.g;
        if (bool2 == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(Boolean.TRUE.equals(bool2) ? 1 : 0);
        }
    }

    @NonNull
    protected static JSONObject e(String str) {
        long fileSizeFromUri;
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
        long jLongValue2 = -1;
        if (file.isFile()) {
            fileSizeFromUri = file.length();
        } else if (UriUtils.isFileOrContentUri(str)) {
            fileSizeFromUri = UriUtils.getFileSizeFromUri(com.netease.nimlib.c.b(), UriUtils.string2Uri(str));
        } else {
            arrayList.add("target is not a file or content uri: " + str);
            fileSizeFromUri = -1L;
        }
        long jE = com.netease.nimlib.biz.a.e();
        AtomicLong atomicLong = h;
        long jA = a(atomicLong.get());
        if (atomicLong.get() <= 0 || jA >= jE) {
            try {
                i = com.netease.nimlib.o.b.c.b();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("ExceptionEventExtension", "get disk info with error, e=" + th.getMessage(), th);
                arrayList.add("get disk info with error, e=" + th);
            }
            h.set(SystemClock.elapsedRealtime());
            jLongValue2 = ((Long) i.first).longValue();
            jLongValue = ((Long) i.second).longValue();
        } else {
            Pair<Long, Long> pair = i;
            if (pair != null) {
                jLongValue2 = ((Long) pair.first).longValue();
                jLongValue = ((Long) i.second).longValue();
            } else {
                arrayList.add(String.format("have not reached frequency control while disk info is null. currentDelay: %s, targetDelay: %s", Long.valueOf(jA), Long.valueOf(jE)));
                jLongValue = -1;
            }
        }
        if (fileSizeFromUri >= 0) {
            try {
                jSONObject.put("target_file_size", fileSizeFromUri);
            } catch (Throwable th2) {
                com.netease.nimlib.log.c.b.a.d("ExceptionEventExtension", "generateContext failed, e=" + th2.getMessage(), th2);
            }
        }
        if (jLongValue2 >= 0) {
            jSONObject.put("disk_total_size", jLongValue2);
        }
        if (jLongValue >= 0) {
            jSONObject.put("disk_free_size", jLongValue);
        }
        long j2 = h.get();
        if (j2 > 0) {
            jSONObject.put("disk_info_delayed", a(j2));
        }
        String strA = com.netease.nimlib.o.f.a(arrayList, "; ");
        if (w.b((CharSequence) strA)) {
            jSONObject.put("update_disk_info_failed_reason", strA);
        }
        return jSONObject;
    }

    public void a(boolean z) {
        this.f = Boolean.valueOf(z);
    }

    public void b(Integer num) {
        this.f15571c = num.intValue();
    }

    @Override // com.netease.nimlib.apm.b.a
    public Map<String, Object> d() {
        Map<String, Object> mapD = super.d();
        mapD.put("operation_type", Integer.valueOf(this.f15569a));
        String str = this.f15570b;
        if (str != null) {
            mapD.put("target", str);
        }
        mapD.put("code", Integer.valueOf(this.f15571c));
        String str2 = this.d;
        if (str2 != null) {
            mapD.put("description", str2);
        }
        String str3 = this.e;
        if (str3 != null) {
            mapD.put(com.umeng.analytics.pro.f.X, str3);
        }
        Boolean bool = this.f;
        if (bool != null) {
            mapD.put("foreground", bool);
        }
        Boolean bool2 = this.g;
        if (bool2 != null) {
            mapD.put("foreg_backg_switch", bool2);
        }
        return mapD;
    }

    private static long a(long j2) {
        return TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - j2);
    }

    public void b(boolean z) {
        this.g = Boolean.valueOf(z);
    }

    protected d(Parcel parcel) {
        a(parcel);
    }

    @Override // com.netease.nimlib.apm.b.a
    public boolean a(com.netease.nimlib.apm.b.a aVar) {
        if (aVar instanceof d) {
            return super.a(aVar) && equals((d) aVar);
        }
        return false;
    }

    @Override // com.netease.nimlib.apm.b.a
    public void a(Parcel parcel) {
        super.a(parcel);
        this.f15569a = parcel.readInt();
        this.f15570b = parcel.readString();
        this.f15571c = parcel.readInt();
        this.d = parcel.readString();
        this.e = parcel.readString();
        int i2 = parcel.readInt();
        if (i2 == -1) {
            this.f = null;
        } else if (i2 == 0) {
            this.f = Boolean.FALSE;
        } else if (i2 == 1) {
            this.f = Boolean.TRUE;
        }
        int i3 = parcel.readInt();
        if (i3 == -1) {
            this.g = null;
        } else if (i3 == 0) {
            this.g = Boolean.FALSE;
        } else {
            if (i3 != 1) {
                return;
            }
            this.g = Boolean.TRUE;
        }
    }
}
