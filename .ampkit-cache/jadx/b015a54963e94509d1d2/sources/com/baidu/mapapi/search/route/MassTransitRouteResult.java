package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.TransitResultNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MassTransitRouteResult extends SearchResult {
    public static final Parcelable.Creator<MassTransitRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TransitResultNode f5089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TransitResultNode f5090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TaxiInfo f5091c;
    private int d;
    private List<MassTransitRouteLine> e;
    private SuggestAddrInfo f;

    static class a implements Parcelable.Creator<MassTransitRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult createFromParcel(Parcel parcel) {
            return new MassTransitRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteResult[] newArray(int i) {
            return new MassTransitRouteResult[i];
        }
    }

    public MassTransitRouteResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransitResultNode getDestination() {
        return this.f5090b;
    }

    public TransitResultNode getOrigin() {
        return this.f5089a;
    }

    public List<MassTransitRouteLine> getRouteLines() {
        return this.e;
    }

    public SuggestAddrInfo getSuggestAddrInfo() {
        return this.f;
    }

    public TaxiInfo getTaxiInfo() {
        return this.f5091c;
    }

    public int getTotal() {
        return this.d;
    }

    public void setDestination(TransitResultNode transitResultNode) {
        this.f5090b = transitResultNode;
    }

    public void setOrigin(TransitResultNode transitResultNode) {
        this.f5089a = transitResultNode;
    }

    public void setRoutelines(List<MassTransitRouteLine> list) {
        this.e = list;
    }

    public void setSuggestAddrInfo(SuggestAddrInfo suggestAddrInfo) {
        this.f = suggestAddrInfo;
    }

    public void setTaxiInfo(TaxiInfo taxiInfo) {
        this.f5091c = taxiInfo;
    }

    public void setTotal(int i) {
        this.d = i;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f5089a, 1);
        parcel.writeParcelable(this.f5090b, 1);
        parcel.writeParcelable(this.f5091c, 1);
        parcel.writeInt(this.d);
        parcel.writeList(this.e);
        parcel.writeParcelable(this.f, 1);
    }

    MassTransitRouteResult(Parcel parcel) {
        this.f5089a = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f5090b = (TransitResultNode) parcel.readParcelable(TransitResultNode.class.getClassLoader());
        this.f5091c = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
        this.d = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        parcel.readList(arrayList, MassTransitRouteLine.class.getClassLoader());
        this.f = (SuggestAddrInfo) parcel.readParcelable(SuggestAddrInfo.class.getClassLoader());
    }
}
