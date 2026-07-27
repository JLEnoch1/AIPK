package com.netease.nimlib.biz.c.c;

import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import com.netease.nimlib.biz.c.c.d;
import com.netease.nimlib.biz.d.d.k;
import com.netease.nimlib.biz.e.d.n;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.misc.model.NosConfig;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.c.i {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b() {
        com.netease.nimlib.biz.i.a().a(new k());
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.push.packet.b.c cVarA = ((n) aVar).a();
            NosConfig nosConfigA = a(cVarA.c(1), cVarA.c(2), cVarA.e(3), cVarA.c(4));
            com.netease.nimlib.e.a(nosConfigA);
            if (nosConfigA.isValid()) {
                com.netease.nimlib.c.b.a.a(com.netease.nimlib.c.b()).postDelayed(new Runnable() { // from class: i05
                    @Override // java.lang.Runnable
                    public final void run() {
                        d.b();
                    }
                }, nosConfigA.getDeadline() - y.a());
            }
        }
    }

    private NosConfig a(String str, String str2, long j, String str3) {
        if (TextUtils.isEmpty(str2) || j < -1) {
            j = 0;
        }
        return new NosConfig(str, str2, a(j), str3);
    }

    private long a(long j) {
        if (j == -1) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j == 0) {
            return 0L;
        }
        return y.a() + (j * 800);
    }
}
