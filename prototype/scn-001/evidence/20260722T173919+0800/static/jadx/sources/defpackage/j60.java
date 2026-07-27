package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j60 {
    public byte[] a(List<h60> list) {
        ArrayList<Bundle> arrayListD = pq.d(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(bt.aD, arrayListD);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
