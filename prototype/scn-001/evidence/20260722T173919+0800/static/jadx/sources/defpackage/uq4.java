package defpackage;

import android.content.Context;
import android.content.Intent;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.xt.up;

/* JADX INFO: loaded from: classes5.dex */
public class uq4 extends ea5 {
    public uq4(Context context, j jVar, String str) {
        super(context, jVar, str);
    }

    @Override // defpackage.ni5
    public Intent xt() {
        Intent intent = new Intent(up.cw + ".filemanager.intent.action.BROWSER_FILE");
        intent.putExtra("CurrentDir", this.f20430c);
        intent.putExtra("CurrentMode", 1);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
