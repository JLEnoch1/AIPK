package com.cntrust.securecore.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.cntrust.securecore.utils.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class ECCKeyPairBlob implements Parcelable {
    public static final Parcelable.Creator<ECCKeyPairBlob> CREATOR = new Parcelable.Creator<ECCKeyPairBlob>() { // from class: com.cntrust.securecore.bean.ECCKeyPairBlob.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ECCKeyPairBlob createFromParcel(Parcel parcel) {
            return new ECCKeyPairBlob(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ECCKeyPairBlob[] newArray(int i) {
            return new ECCKeyPairBlob[i];
        }
    };
    private static final String Spliter = ", ";
    private byte[] mPrivateKey;
    private ECCPublicKeyBlob mPublicKey;

    public ECCKeyPairBlob() {
        this.mPublicKey = null;
        this.mPrivateKey = null;
        this.mPublicKey = new ECCPublicKeyBlob();
        this.mPrivateKey = null;
    }

    public static boolean isValid(ECCKeyPairBlob eCCKeyPairBlob) {
        return eCCKeyPairBlob != null && eCCKeyPairBlob.isValid();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final byte[] getPrivateKey() {
        return this.mPrivateKey;
    }

    public final ECCPublicKeyBlob getPublicKey() {
        return this.mPublicKey;
    }

    public final void readFromParcel(Parcel parcel) {
        ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
        this.mPublicKey = eCCPublicKeyBlob;
        eCCPublicKeyBlob.readFromParcel(parcel);
        int i = parcel.readInt();
        if (-1 == i) {
            this.mPrivateKey = null;
            return;
        }
        byte[] bArr = new byte[i];
        this.mPrivateKey = bArr;
        parcel.readByteArray(bArr);
    }

    public final void setPrivateKey(byte[] bArr) {
        this.mPrivateKey = bArr;
    }

    public final void setPublicKey(ECCPublicKeyBlob eCCPublicKeyBlob) {
        this.mPublicKey = eCCPublicKeyBlob;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("");
        sb.append("PubKey:");
        ECCPublicKeyBlob eCCPublicKeyBlob = this.mPublicKey;
        if (eCCPublicKeyBlob == null) {
            sb.append("(null) ");
        } else {
            sb.append(eCCPublicKeyBlob.toString());
        }
        sb.append(Spliter);
        sb.append("PriKey:");
        if (this.mPrivateKey == null) {
            sb.append("(null) ");
        } else {
            sb.append(StringUtils.bytesToHexString(this.mPrivateKey) + "(" + this.mPrivateKey.length + ") ");
        }
        sb.append(Spliter);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.mPublicKey.writeToParcel(parcel, i);
        byte[] bArr = this.mPrivateKey;
        parcel.writeInt(bArr == null ? -1 : bArr.length);
        byte[] bArr2 = this.mPrivateKey;
        if (bArr2 != null) {
            parcel.writeByteArray(bArr2);
        }
    }

    public final boolean isValid() {
        byte[] bArr;
        return (!ECCPublicKeyBlob.isValid(this.mPublicKey) || (bArr = this.mPrivateKey) == null || 32 == bArr.length) ? false : true;
    }

    public ECCKeyPairBlob(Parcel parcel) {
        this.mPublicKey = null;
        this.mPrivateKey = null;
        readFromParcel(parcel);
    }
}
