package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import cn.gov.zcy.gpcclient.R;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public final class md2 implements ia2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24174a = "splash.jpg";

    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        context.getCacheDir().getPath();
        BitmapFactory.decodeResource(context.getResources(), R.drawable.launch_background);
        if (result != null) {
            result.success("");
        }
    }
}
