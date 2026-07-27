package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.i65;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class k55 extends Handler {
    public k55(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 256) {
            return;
        }
        int i = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i / 100);
        HashMap<Integer, i65.a> map = i65.f22116c;
        if (map == null) {
            return;
        }
        i65.a aVar = map.containsKey(numValueOf) ? i65.f22116c.get(numValueOf) : null;
        if (aVar != null) {
            aVar.a(obj, i);
        }
    }
}
