package com.mob.commons.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.mob.commons.C0759r;
import com.mob.commons.b.h;

/* JADX INFO: loaded from: classes4.dex */
public class b extends h {
    public b(Context context) {
        super(context);
    }

    @Override // com.mob.commons.b.h
    protected Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(C0759r.b("027b=cjceck?bNcjcj6fic$cbckcbFe=ccchFbe3chcbehcf$iiOcjciUh"), C0759r.b("043b%cjceck?bDcjcj-fic8cbckcb-e>ccch'beSchcbehcfWiiXcjci3hMckek3eJccchIbeLddcbdk5eDciccch*be")));
        return intent;
    }

    @Override // com.mob.commons.b.h
    public h.b a(IBinder iBinder) {
        h.b bVar = new h.b();
        bVar.f13348a = a(C0759r.b("004=cjWcVchcb"), iBinder, C0759r.b("044b,cjceckEb]cjcjVficCcbckcbBeOccchYbe$chcbehcf iiGcjci4h,ckddek5eEccch:be]ddcbgb<cdc!di=e2ci"), 2, this.f13343b);
        return bVar;
    }
}
