package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class si3 implements ia2 {

    public static final class a implements oi3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f26212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f26213b;

        a(MethodChannel.Result result) {
            this.f26213b = result;
        }

        @Override // defpackage.oi3
        public void a(int i, String str) {
            MethodChannel.Result result;
            pn1.f(str, "msg");
            if (this.f26212a) {
                this.f26212a = true;
                boolean z = i >= 0;
                if (z) {
                    MethodChannel.Result result2 = this.f26213b;
                    if (result2 != null) {
                        result2.success("分享成功.");
                        return;
                    }
                    return;
                }
                if (z || (result = this.f26213b) == null) {
                    return;
                }
                result.error(String.valueOf(i), str, null);
            }
        }
    }

    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        if (obj instanceof Map) {
            ti3.f26507a.c(new JSONObject((Map) obj), new a(result));
        }
    }
}
