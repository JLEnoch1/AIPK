package com.netease.nimlib.chatroom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.agoo.a.a.b;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Parcelable, Serializable {
    public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.netease.nimlib.chatroom.model.a.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i) {
            return new a[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15006c;
    private int d;
    private int e;
    private int f;

    public a() {
        this.f15004a = 0;
        this.f15005b = 0;
        this.f15006c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
    }

    public void a(boolean z, int i) {
        if (z) {
            this.f15004a++;
            this.f15006c += i;
            this.e = Math.max(this.e, i);
        } else {
            this.f15005b++;
            this.d += i;
            this.f = Math.max(this.f, i);
        }
        com.netease.nimlib.log.c.b.a.d("CdnURLRequestData", String.format("after record, data=%s", a()));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return a().toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15004a);
        parcel.writeInt(this.f15005b);
        parcel.writeInt(this.f15006c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
    }

    protected a(Parcel parcel) {
        this.f15004a = 0;
        this.f15005b = 0;
        this.f15006c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.f15004a = parcel.readInt();
        this.f15005b = parcel.readInt();
        this.f15006c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(b.JSON_SUCCESS, this.f15004a);
            jSONObject.put("fail", this.f15005b);
            int i = this.f15004a;
            double d = 0.0d;
            jSONObject.put("sr", i <= 0 ? 0.0d : ((double) this.f15006c) / ((double) i));
            int i2 = this.f15005b;
            if (i2 > 0) {
                d = ((double) this.d) / ((double) i2);
            }
            jSONObject.put("fr", d);
            jSONObject.put("smr", this.e);
            jSONObject.put("fmr", this.f);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
