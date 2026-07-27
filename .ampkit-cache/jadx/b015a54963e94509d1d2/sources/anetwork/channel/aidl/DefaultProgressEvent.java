package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anetwork.channel.NetworkEvent;

/* JADX INFO: loaded from: classes.dex */
public class DefaultProgressEvent implements Parcelable, NetworkEvent.ProgressEvent {
    public static final Parcelable.Creator<DefaultProgressEvent> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f1771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1773c;
    Object d;
    byte[] e;

    public DefaultProgressEvent() {
    }

    public DefaultProgressEvent(int i, int i2, int i3, byte[] bArr) {
        this.f1771a = i;
        this.f1772b = i2;
        this.f1773c = i3;
        this.e = bArr;
    }

    public static DefaultProgressEvent readFromParcel(Parcel parcel) {
        DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent();
        try {
            defaultProgressEvent.f1771a = parcel.readInt();
            defaultProgressEvent.f1772b = parcel.readInt();
            defaultProgressEvent.f1773c = parcel.readInt();
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArr = new byte[i];
                parcel.readByteArray(bArr);
                defaultProgressEvent.e = bArr;
            }
        } catch (Exception unused) {
        }
        return defaultProgressEvent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anetwork.channel.NetworkEvent.ProgressEvent
    public byte[] getBytedata() {
        return this.e;
    }

    public Object getContext() {
        return this.d;
    }

    @Override // anetwork.channel.NetworkEvent.ProgressEvent
    public String getDesc() {
        return "";
    }

    @Override // anetwork.channel.NetworkEvent.ProgressEvent
    public int getIndex() {
        return this.f1771a;
    }

    @Override // anetwork.channel.NetworkEvent.ProgressEvent
    public int getSize() {
        return this.f1772b;
    }

    @Override // anetwork.channel.NetworkEvent.ProgressEvent
    public int getTotal() {
        return this.f1773c;
    }

    public void setContext(Object obj) {
        this.d = obj;
    }

    public String toString() {
        return "DefaultProgressEvent [index=" + this.f1771a + ", size=" + this.f1772b + ", total=" + this.f1773c + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1771a);
        parcel.writeInt(this.f1772b);
        parcel.writeInt(this.f1773c);
        byte[] bArr = this.e;
        parcel.writeInt(bArr != null ? bArr.length : 0);
        parcel.writeByteArray(this.e);
    }
}
