package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.jb3;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.a<String, Integer> {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f10572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f10573c;

    public StringToIntConverter() {
        this.f10571a = 1;
        this.f10572b = new HashMap();
        this.f10573c = new SparseArray();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    @NonNull
    public final /* bridge */ /* synthetic */ Object b(@NonNull Object obj) {
        String str = (String) this.f10573c.get(((Integer) obj).intValue());
        return (str == null && this.f10572b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @NonNull
    @CanIgnoreReturnValue
    public StringToIntConverter d(@NonNull String str, int i) {
        this.f10572b.put(str, Integer.valueOf(i));
        this.f10573c.put(i, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10571a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f10572b.keySet()) {
            arrayList.add(new zac(str, ((Integer) this.f10572b.get(str)).intValue()));
        }
        jb3.u(parcel, 2, arrayList, false);
        jb3.b(parcel, iA);
    }

    StringToIntConverter(int i, ArrayList arrayList) {
        this.f10571a = i;
        this.f10572b = new HashMap();
        this.f10573c = new SparseArray();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            zac zacVar = (zac) arrayList.get(i2);
            d(zacVar.f10577b, zacVar.f10578c);
        }
    }
}
