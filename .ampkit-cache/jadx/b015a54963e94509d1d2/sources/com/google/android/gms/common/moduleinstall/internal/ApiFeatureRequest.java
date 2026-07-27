package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import defpackage.cn5;
import defpackage.jb3;
import defpackage.jo2;
import defpackage.mz2;
import defpackage.rl2;
import defpackage.wb2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new cn5();
    private static final Comparator e = new Comparator() { // from class: rm5
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj;
            Feature feature2 = (Feature) obj2;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature.q().equals(feature2.q()) ? feature.q().compareTo(feature2.q()) : (feature.w() > feature2.w() ? 1 : (feature.w() == feature2.w() ? 0 : -1));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f10548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10549c;

    @Nullable
    private final String d;

    public ApiFeatureRequest(@NonNull List list, boolean z, @Nullable String str, @Nullable String str2) {
        mz2.k(list);
        this.f10547a = list;
        this.f10548b = z;
        this.f10549c = str;
        this.d = str2;
    }

    @NonNull
    public static ApiFeatureRequest d(@NonNull wb2 wb2Var) {
        return r(wb2Var.a(), true);
    }

    static ApiFeatureRequest r(List list, boolean z) {
        TreeSet treeSet = new TreeSet(e);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((jo2) it.next()).h());
        }
        return new ApiFeatureRequest(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f10548b == apiFeatureRequest.f10548b && rl2.a(this.f10547a, apiFeatureRequest.f10547a) && rl2.a(this.f10549c, apiFeatureRequest.f10549c) && rl2.a(this.d, apiFeatureRequest.d);
    }

    public final int hashCode() {
        return rl2.b(Boolean.valueOf(this.f10548b), this.f10547a, this.f10549c, this.d);
    }

    @NonNull
    public List<Feature> q() {
        return this.f10547a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.u(parcel, 1, q(), false);
        jb3.c(parcel, 2, this.f10548b);
        jb3.q(parcel, 3, this.f10549c, false);
        jb3.q(parcel, 4, this.d, false);
        jb3.b(parcel, iA);
    }
}
