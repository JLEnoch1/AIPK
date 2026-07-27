package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IntegralRouteResult extends SearchResult {
    public static final Parcelable.Creator<IntegralRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WalkingRouteLine> f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<IndoorRouteLine> f5079b;

    static class a implements Parcelable.Creator<IntegralRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntegralRouteResult createFromParcel(Parcel parcel) {
            return new IntegralRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public IntegralRouteResult[] newArray(int i) {
            return new IntegralRouteResult[i];
        }
    }

    public IntegralRouteResult() {
    }

    public List<IndoorRouteLine> getIndoorRouteLines() {
        return this.f5079b;
    }

    public List<WalkingRouteLine> getRouteLines() {
        return this.f5078a;
    }

    public void setIndoorRouteLines(List<IndoorRouteLine> list) {
        this.f5079b = list;
    }

    public void setRouteLines(List<WalkingRouteLine> list) {
        this.f5078a = list;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.f5078a);
        parcel.writeTypedList(this.f5079b);
    }

    protected IntegralRouteResult(Parcel parcel) {
        super(parcel);
        ArrayList arrayList = new ArrayList();
        this.f5078a = arrayList;
        parcel.readList(arrayList, WalkingRouteLine.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.f5079b = arrayList2;
        parcel.readList(arrayList2, IndoorRouteLine.class.getClassLoader());
    }
}
