package anet.channel.e;

import android.content.SharedPreferences;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IStrategyListener;
import anet.channel.strategy.l;

/* JADX INFO: loaded from: classes.dex */
final class c implements IStrategyListener {
    c() {
    }

    @Override // anet.channel.strategy.IStrategyListener
    public void onStrategyUpdated(l.d dVar) {
        String str;
        if (dVar == null || dVar.f1726b == null) {
            return;
        }
        int i = 0;
        loop0: while (true) {
            l.b[] bVarArr = dVar.f1726b;
            if (i >= bVarArr.length) {
                return;
            }
            l.b bVar = bVarArr[i];
            str = bVar.f1720a;
            l.a[] aVarArr = bVar.h;
            if (aVarArr != null && aVarArr.length > 0) {
                for (l.a aVar : aVarArr) {
                    String str2 = aVar.f1718b;
                    if (ConnType.HTTP3.equals(str2) || ConnType.HTTP3_PLAIN.equals(str2)) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        if (!str.equals(a.f1561b)) {
            String unused = a.f1561b = str;
            SharedPreferences.Editor editorEdit = a.f.edit();
            editorEdit.putString("http3_detector_host", a.f1561b);
            editorEdit.apply();
        }
        a.a(NetworkStatusHelper.getStatus());
    }
}
