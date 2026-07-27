package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WalkingRouteResult extends SearchResult {
    public static final Parcelable.Creator<WalkingRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WalkingRouteLine> f5105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TaxiInfo f5106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SuggestAddrInfo f5107c;

    static class a implements Parcelable.Creator<WalkingRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteResult createFromParcel(Parcel parcel) {
            return new WalkingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteResult[] newArray(int i) {
            return new WalkingRouteResult[i];
        }
    }

    public WalkingRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WalkingRouteLine> getRouteLines() {
        return this.f5105a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f5107c;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f5106b;
    }

    public void setRouteLines(List<WalkingRouteLine> list) {
        this.f5105a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f5107c = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f5106b = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f5105a);
        parcel.writeParcelable(this.f5106b, 1);
        parcel.writeParcelable(this.f5107c, 1);
    }

    protected WalkingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f5105a = arrayList;
        parcel.readList(arrayList, WalkingRouteLine.class.getClassLoader());
        this.f5106b = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        this.f5107c = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }
}
