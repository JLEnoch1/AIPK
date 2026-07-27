package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TransitRouteResult extends SearchResult {
    public static final Parcelable.Creator<TransitRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TaxiInfo f5102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<TransitRouteLine> f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SuggestAddrInfo f5104c;

    static class a implements Parcelable.Creator<TransitRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult createFromParcel(Parcel parcel) {
            return new TransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteResult[] newArray(int i) {
            return new TransitRouteResult[i];
        }
    }

    public TransitRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TransitRouteLine> getRouteLines() {
        return this.f5103b;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f5104c;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f5102a;
    }

    public void setRoutelines(List<TransitRouteLine> list) {
        this.f5103b = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f5104c = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f5102a = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f5102a, 1);
        parcel.writeList(this.f5103b);
        parcel.writeParcelable(this.f5104c, 1);
    }

    protected TransitRouteResult(Parcel parcel) {
        this.f5102a = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.f5103b = arrayList;
        parcel.readList(arrayList, TransitRouteLine.class.getClassLoader());
        this.f5104c = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }
}
