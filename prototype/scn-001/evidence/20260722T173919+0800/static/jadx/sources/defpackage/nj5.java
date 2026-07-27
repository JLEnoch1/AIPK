package defpackage;

import android.content.Context;
import android.content.Intent;
import com.ss.android.socialbase.downloader.jy.j;

/* JADX INFO: loaded from: classes5.dex */
public class nj5 extends ea5 {
    public nj5(Context context, j jVar, String str) {
        super(context, jVar, str);
    }

    @Override // defpackage.ni5
    public Intent xt() {
        String strCw = this.f20429b.cw("s");
        String strB = iz4.b(this.f20429b.cw("ag"), strCw);
        String strB2 = iz4.b(this.f20429b.cw("ah"), strCw);
        String strB3 = iz4.b(this.f20429b.cw("ai"), strCw);
        String strB4 = iz4.b(this.f20429b.cw("aj"), strCw);
        Intent intent = new Intent();
        intent.putExtra(strB, this.f20430c);
        intent.putExtra(strB2, "*/*");
        intent.putExtra(strB3, true);
        intent.setAction(strB4);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        return intent;
    }
}
