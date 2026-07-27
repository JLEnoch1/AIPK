package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BikingRouteResult extends SearchResult {
    public static final Parcelable.Creator<BikingRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<BikingRouteLine> f5062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SuggestAddrInfo f5063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5064c = "";

    static class a implements Parcelable.Creator<BikingRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult createFromParcel(Parcel parcel) {
            return new BikingRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteResult[] newArray(int i) {
            return new BikingRouteResult[i];
        }
    }

    public BikingRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMessage() {
        return this.f5064c;
    }

    public List<BikingRouteLine> getRouteLines() {
        return this.f5062a;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f5063b;
    }

    public void setMessage(String str) {
        this.f5064c = str;
    }

    public void setRouteLines(List<BikingRouteLine> list) {
        this.f5062a = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f5063b = suggestAddrInfo;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f5062a);
        parcel.writeParcelable(this.f5063b, 1);
    }

    protected BikingRouteResult(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f5062a = arrayList;
        parcel.readList(arrayList, BikingRouteLine.class.getClassLoader());
        this.f5063b = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }
}
