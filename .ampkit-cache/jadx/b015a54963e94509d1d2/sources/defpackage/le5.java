package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class le5 implements Callable<yd1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f23901a;

    public le5(Intent intent) {
        this.f23901a = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yd1 call() {
        byte[] byteArrayExtra;
        String string;
        Intent intent = this.f23901a;
        if (intent == null) {
            return null;
        }
        long longExtra = 0;
        try {
            longExtra = intent.getLongExtra("msg_id", 0L);
        } catch (Exception e) {
            qa5.b("PassByMsgIntentParser", "parserMsgId", e);
        }
        try {
            byteArrayExtra = this.f23901a.getByteArrayExtra("msg_content");
        } catch (Exception e2) {
            qa5.b("PassByMsgIntentParser", "parseMsgContent", e2);
            byteArrayExtra = null;
        }
        if (byteArrayExtra != null && byteArrayExtra.length != 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayExtra);
            InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, new Inflater());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int i = inflaterInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
                string = byteArrayOutputStream.toString("UTF-8");
            } catch (IOException e3) {
                qa5.b("DeflateUtil", "unZipString", e3);
                string = null;
            } finally {
                i55.k(byteArrayInputStream);
                i55.k(inflaterInputStream);
                i55.k(byteArrayOutputStream);
            }
            if (string != null) {
                return null;
            }
            String strOptString = new JSONObject(string).optString("data");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            yd1 yd1Var = new yd1();
            yd1Var.d(longExtra);
            yd1Var.c(strOptString);
            return yd1Var;
        }
        Log.w("DeflateUtil", "un zip data is empty");
        string = null;
        if (string != null) {
        }
    }
}
