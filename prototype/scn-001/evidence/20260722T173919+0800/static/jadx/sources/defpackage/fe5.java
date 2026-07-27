package defpackage;

import android.content.Context;
import android.content.Intent;
import com.ss.android.socialbase.downloader.jy.j;

/* JADX INFO: loaded from: classes5.dex */
public class fe5 extends ea5 {
    public fe5(Context context, j jVar, String str) {
        super(context, jVar, str);
    }

    @Override // defpackage.ni5
    public Intent xt() {
        Intent intent = new Intent("com.android.filemanager.FILE_OPEN");
        intent.putExtra("FilePathToBeOpenAfterScan", this.f20430c);
        intent.putExtra("com.iqoo.secure", true);
        intent.putExtra("OpenParentAndLocationDestFile", true);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        intent.addFlags(1073741824);
        return intent;
    }
}
