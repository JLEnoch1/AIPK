package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import defpackage.jb3;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f10586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    final ArrayList f10587c;

    zal(int i, String str, ArrayList arrayList) {
        this.f10585a = i;
        this.f10586b = str;
        this.f10587c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.f10585a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.q(parcel, 2, this.f10586b, false);
        jb3.u(parcel, 3, this.f10587c, false);
        jb3.b(parcel, iA);
    }

    zal(String str, Map map) {
        ArrayList arrayList;
        this.f10585a = 1;
        this.f10586b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f10587c = arrayList;
    }
}
