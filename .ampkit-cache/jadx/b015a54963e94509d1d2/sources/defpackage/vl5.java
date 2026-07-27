package defpackage;

import android.util.Log;
import com.hihonor.push.sdk.h;
import com.hihonor.push.sdk.l;

/* JADX INFO: loaded from: classes4.dex */
public class vl5 extends cm5<u23> {
    public vl5(String str, ey4 ey4Var) {
        super(str, ey4Var);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.cm5
    public void a(h hVar, Object obj) {
        if (hVar == null) {
            hVar = l.ERROR_UNKNOWN.a();
        }
        int i = hVar.f11969a;
        l lVar = l.SUCCESS;
        if (i == 0) {
            if (obj instanceof u23) {
                this.f2533a.b((TResult) ((u23) obj));
                return;
            }
            hVar = l.ERROR_INTERNAL_ERROR.a();
        }
        Log.e("GetPushTokenTask", "task execute failed. error:" + hVar.f11969a);
        this.f2533a.a(hVar);
    }
}
