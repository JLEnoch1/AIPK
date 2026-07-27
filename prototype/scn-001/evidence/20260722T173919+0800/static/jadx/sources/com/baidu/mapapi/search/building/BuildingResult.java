package com.baidu.mapapi.search.building;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BuildingResult extends SearchResult {
    public static final Parcelable.Creator<BuildingResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<BuildingInfo> f4961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f4963c;

    static class a implements Parcelable.Creator<BuildingResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult createFromParcel(Parcel parcel) {
            return new BuildingResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult[] newArray(int i) {
            return new BuildingResult[i];
        }
    }

    public BuildingResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<BuildingInfo> getBuildingList() {
        return this.f4961a;
    }

    public double getDistance() {
        return this.f4963c;
    }

    public int getRelation() {
        return this.f4962b;
    }

    public void setBuildingList(List<BuildingInfo> list) {
        this.f4961a = list;
    }

    public void setDistance(double d) {
        this.f4963c = d;
    }

    public void setRelation(int i) {
        this.f4962b = i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("BuidingResult: ");
        List<BuildingInfo> list = this.f4961a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i = 0; i < this.f4961a.size(); i++) {
                stringBuffer.append(" ");
                stringBuffer.append(i);
                stringBuffer.append(" ");
                BuildingInfo buildingInfo = this.f4961a.get(i);
                if (buildingInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(buildingInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.f4961a);
    }

    protected BuildingResult(Parcel parcel) {
        this.f4961a = parcel.createTypedArrayList(BuildingInfo.CREATOR);
    }
}
