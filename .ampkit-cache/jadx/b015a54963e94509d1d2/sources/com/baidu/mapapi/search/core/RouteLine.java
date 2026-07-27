package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.route.BikingRouteLine;
import com.baidu.mapapi.search.route.DrivingRouteLine;
import com.baidu.mapapi.search.route.TransitRouteLine;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RouteLine<T extends RouteStep> implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouteNode f4991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RouteNode f4992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4993c;
    private List<T> d;
    private int e;
    private int f;
    private a g;
    TYPE h;

    protected enum TYPE {
        DRIVESTEP(0),
        TRANSITSTEP(1),
        WALKSTEP(2),
        BIKINGSTEP(3);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4995b;

        TYPE(int i) {
            this.f4995b = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a() {
            return this.f4995b;
        }
    }

    protected RouteLine() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<T> getAllStep() {
        return this.d;
    }

    public int getDistance() {
        return this.e;
    }

    public int getDuration() {
        return this.f;
    }

    public a getLegLinked() {
        return this.g;
    }

    public RouteNode getStarting() {
        return this.f4991a;
    }

    public RouteNode getTerminal() {
        return this.f4992b;
    }

    public String getTitle() {
        return this.f4993c;
    }

    protected TYPE getType() {
        return this.h;
    }

    public void setDistance(int i) {
        this.e = i;
    }

    public void setDuration(int i) {
        this.f = i;
    }

    public void setLegLinked(a aVar) {
        this.g = aVar;
    }

    public void setStarting(RouteNode routeNode) {
        this.f4991a = routeNode;
    }

    public void setSteps(List<T> list) {
        this.d = list;
    }

    public void setTerminal(RouteNode routeNode) {
        this.f4992b = routeNode;
    }

    public void setTitle(String str) {
        this.f4993c = str;
    }

    protected void setType(TYPE type) {
        this.h = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        TYPE type = this.h;
        if (type != null) {
            parcel.writeInt(type.a());
        } else {
            parcel.writeInt(10);
        }
        parcel.writeValue(this.f4991a);
        parcel.writeValue(this.f4992b);
        parcel.writeString(this.f4993c);
        if (this.h != null) {
            parcel.writeTypedList(this.d);
        }
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
    }

    protected RouteLine(Parcel parcel) {
        int i = parcel.readInt();
        this.f4991a = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f4992b = (RouteNode) parcel.readValue(RouteNode.class.getClassLoader());
        this.f4993c = parcel.readString();
        if (i == 0) {
            this.d = parcel.createTypedArrayList(DrivingRouteLine.DrivingStep.CREATOR);
        } else if (i == 1) {
            this.d = parcel.createTypedArrayList(TransitRouteLine.TransitStep.CREATOR);
        } else if (i == 2) {
            this.d = parcel.createTypedArrayList(WalkingRouteLine.WalkingStep.CREATOR);
        } else if (i == 3) {
            this.d = parcel.createTypedArrayList(BikingRouteLine.BikingStep.CREATOR);
        }
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }
}
