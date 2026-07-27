package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.google.common.collect.ImmutableList;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class i60 {
    public ImmutableList<h60> a(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return pq.b(h60.J, (ArrayList) mf.e(bundle.getParcelableArrayList(bt.aD)));
    }
}
