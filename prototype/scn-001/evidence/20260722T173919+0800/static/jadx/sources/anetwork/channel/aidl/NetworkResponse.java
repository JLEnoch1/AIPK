package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.Response;
import anetwork.channel.statist.StatisticData;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NetworkResponse implements Parcelable, Response {
    public static final Parcelable.Creator<NetworkResponse> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f1776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1777c;
    private Map<String, List<String>> d;
    private Throwable e;
    private StatisticData f;

    public NetworkResponse() {
    }

    public static NetworkResponse readFromParcel(Parcel parcel) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            networkResponse.f1775a = parcel.readInt();
            networkResponse.f1777c = parcel.readString();
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArr = new byte[i];
                networkResponse.f1776b = bArr;
                parcel.readByteArray(bArr);
            }
            networkResponse.d = parcel.readHashMap(NetworkResponse.class.getClassLoader());
            try {
                networkResponse.f = (StatisticData) parcel.readSerializable();
            } catch (Throwable unused) {
                ALog.i("anet.NetworkResponse", "[readFromParcel] source.readSerializable() error", null, new Object[0]);
            }
        } catch (Exception e) {
            ALog.w("anet.NetworkResponse", "[readFromParcel]", null, e, new Object[0]);
        }
        return networkResponse;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anetwork.channel.Response
    public byte[] getBytedata() {
        return this.f1776b;
    }

    @Override // anetwork.channel.Response
    public Map<String, List<String>> getConnHeadFields() {
        return this.d;
    }

    @Override // anetwork.channel.Response
    public String getDesc() {
        return this.f1777c;
    }

    @Override // anetwork.channel.Response
    public Throwable getError() {
        return this.e;
    }

    @Override // anetwork.channel.Response
    public StatisticData getStatisticData() {
        return this.f;
    }

    @Override // anetwork.channel.Response
    public int getStatusCode() {
        return this.f1775a;
    }

    public void setBytedata(byte[] bArr) {
        this.f1776b = bArr;
    }

    public void setConnHeadFields(Map<String, List<String>> map) {
        this.d = map;
    }

    public void setDesc(String str) {
        this.f1777c = str;
    }

    public void setError(Throwable th) {
        this.e = th;
    }

    public void setStatisticData(StatisticData statisticData) {
        this.f = statisticData;
    }

    public void setStatusCode(int i) {
        this.f1775a = i;
        this.f1777c = ErrorConstant.getErrMsg(i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse [");
        sb.append("statusCode=");
        sb.append(this.f1775a);
        sb.append(", desc=");
        sb.append(this.f1777c);
        sb.append(", connHeadFields=");
        sb.append(this.d);
        sb.append(", bytedata=");
        byte[] bArr = this.f1776b;
        sb.append(bArr != null ? new String(bArr) : "");
        sb.append(", error=");
        sb.append(this.e);
        sb.append(", statisticData=");
        sb.append(this.f);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1775a);
        parcel.writeString(this.f1777c);
        byte[] bArr = this.f1776b;
        int length = bArr != null ? bArr.length : 0;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(this.f1776b);
        }
        parcel.writeMap(this.d);
        StatisticData statisticData = this.f;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }

    public NetworkResponse(int i) {
        this.f1775a = i;
        this.f1777c = ErrorConstant.getErrMsg(i);
    }
}
