package com.netease.mobsec.grow;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.core.view.PointerIconCompat;
import com.icinfo.fastjson.parser.JSONLexer;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class GrowDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14104a = ae4f51(new char[]{'8', 'd', 186, 169, 243, 210, 133, '`'}, "̱ͣ͝˻ʖɡ");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f14105b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CountDownLatch f14106c = new CountDownLatch(2);
    public static volatile String d = null;
    public static volatile String e = null;
    public static final boolean f;
    public static volatile String g;
    public volatile boolean h = false;
    public q i;
    public c0 j;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GrowCallback f14107a;

        public a(GrowCallback growCallback) {
            this.f14107a = growCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            s sVarA;
            Pair pair;
            int i;
            GrowDevice growDevice = GrowDevice.this;
            String str = GrowDevice.f14104a;
            growDevice.getClass();
            if (GrowDevice.f) {
                try {
                    CountDownLatch countDownLatch = GrowDevice.f14106c;
                    if (countDownLatch != null) {
                        countDownLatch.await(3L, TimeUnit.SECONDS);
                    }
                } catch (InterruptedException unused) {
                }
            }
            String str2 = GrowDevice.d;
            if (!((TextUtils.isEmpty(str2) || str2.length() != 36) ? false : str2.matches(h.m(new char[]{228, ',', 'E', 212, '\n', 222, 210, 178, '\'', 188, 1, '`', 'y', 'x', 159, 164, '^', 180, 210, '(', 218, 204, 164, 194, 178, 174, 'k', 234, 'J', ',', 178, 213, 204, '\\', JSONLexer.EOI, '^', 'R', ':', 31, 'D', 1, 225, 137, '\t', 167, ',', 167, 'L', 'R', 169, 234, 'T', ',', 'J', 'R', 'N', 'k', 242, 'Z', 181, '2', 221, 180, '$', JSONLexer.EOI, 223, 211, 195, '\'', 205, 1, '`', 136, 'i', 132, 171, 137}, "˔ʟ˽ɧ̻̍")))) {
                GrowDevice.d = "";
            }
            String str3 = GrowDevice.e;
            if (!((TextUtils.isEmpty(str3) || str3.length() < 16) ? false : !str3.startsWith(h.m(new char[]{136, 218, 222, 192, 167, 'a', 'x', 194}, "ʗɪʪəʰ͞")))) {
                GrowDevice.e = "";
            }
            q qVar = growDevice.i;
            String str4 = GrowDevice.d;
            String str5 = GrowDevice.e;
            Context context = qVar.f14150a;
            String strWwy66f7bc987 = null;
            byte[] bArrAec4f0df9b91 = context == null ? null : com.netease.mobsec.grow.poly.a.aec4f0df9b91(context, str4, str5);
            if (bArrAec4f0df9b91 == null || bArrAec4f0df9b91.length <= 0) {
                sVarA = s.a(1000);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(qVar.a(bArrAec4f0df9b91));
                    int i2 = jSONObject.getInt(q.a(new char[]{'Y', 246, 172, 148}, "̱͉̐̉̋Ͱ"));
                    if (i2 != 200) {
                        sVarA = s.a(i2);
                    } else {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(q.a(new char[]{197, 4, 203, 2}, "ˑ˖ʑͩͦʿ"));
                        if (TextUtils.isEmpty(jSONObject2.optString(q.a(new char[]{'D', 189, 251}, "˜̑̎ɾɹ˜"), ""))) {
                            sVarA = s.a(1007);
                        } else {
                            String string = jSONObject2.toString();
                            Context context2 = qVar.f14150a;
                            if (context2 != null && !string.isEmpty()) {
                                strWwy66f7bc987 = com.netease.mobsec.grow.poly.a.wwy66f7bc987(context2, string);
                            }
                            if (TextUtils.isEmpty(strWwy66f7bc987)) {
                                sVarA = s.a(1005);
                            } else {
                                String strOptString = jSONObject2.optString(q.a(new char[]{'o', 23}, "ɦ̓ˏͽʤʎ"), "");
                                sVarA = !b0.a(strWwy66f7bc987, strOptString) ? s.a(PointerIconCompat.TYPE_TEXT) : new s(i2, strWwy66f7bc987, strOptString);
                            }
                        }
                    }
                } catch (JSONException unused2) {
                    i = 1002;
                    sVarA = s.a(i);
                } catch (Exception unused3) {
                    i = 1004;
                    sVarA = s.a(i);
                }
            }
            if (sVarA.f14151a != 200) {
                pair = new Pair(Integer.valueOf(sVarA.f14151a), "");
            } else {
                String str6 = sVarA.f14152b;
                String str7 = sVarA.f14153c;
                GrowDevice.g = str6;
                c0 c0Var = growDevice.j;
                if (c0Var != null) {
                    try {
                        SharedPreferences.Editor editorEdit = c0Var.e.edit();
                        editorEdit.putString(c0.f14117a, str6);
                        editorEdit.putString(c0.f14118b, str7);
                        editorEdit.putLong(c0.f14119c, System.currentTimeMillis());
                        editorEdit.commit();
                    } catch (Exception unused4) {
                    }
                }
                pair = new Pair(200, str6);
            }
            GrowCallback growCallback = this.f14107a;
            if (growCallback != null) {
                growCallback.onResult(((Integer) pair.first).intValue(), (String) pair.second);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final GrowDevice f14109a = new GrowDevice();
    }

    static {
        f = Build.VERSION.SDK_INT >= 28;
        g = null;
    }

    public static String ae4f51(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 7) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 249) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public static GrowDevice get() {
        return b.f14109a;
    }

    public final Pair<Integer, String> a(Context context) {
        String string;
        try {
            if (c0.d == null) {
                synchronized (c0.class) {
                    if (c0.d == null) {
                        c0.d = new c0(context);
                    }
                }
            }
            c0 c0Var = c0.d;
            this.j = c0Var;
            c0Var.getClass();
            String string2 = null;
            try {
                string = c0Var.e.getString(c0.f14117a, null);
            } catch (Exception unused) {
                string = null;
            }
            if (TextUtils.isEmpty(string)) {
                return new Pair<>(0, "");
            }
            if (string.length() != 72) {
                return new Pair<>(-1, "");
            }
            c0 c0Var2 = this.j;
            c0Var2.getClass();
            try {
                string2 = c0Var2.e.getString(c0.f14118b, null);
            } catch (Exception unused2) {
            }
            if (TextUtils.isEmpty(string2)) {
                return new Pair<>(-2, "");
            }
            c0 c0Var3 = this.j;
            c0Var3.getClass();
            long j = -1;
            try {
                j = c0Var3.e.getLong(c0.f14119c, -1L);
            } catch (Exception unused3) {
            }
            if (j <= 0) {
                return new Pair<>(-3, "");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            return j > jCurrentTimeMillis ? new Pair<>(-6, "") : jCurrentTimeMillis - j >= 604800000 ? new Pair<>(-4, "") : !b0.a(string, string2) ? new Pair<>(-5, "") : new Pair<>(1, string);
        } catch (Exception unused4) {
            return new Pair<>(100, "");
        }
    }

    public final synchronized String getToken() {
        if (!this.h) {
            return null;
        }
        if (TextUtils.isEmpty(g)) {
            return null;
        }
        return g;
    }

    public void init(Context context, String str) {
        init(context, str, "");
    }

    public void init(Context context, String str, String str2) {
        init(context, str, str2, null);
    }

    public synchronized void init(Context context, String str, String str2, GrowCallback growCallback) {
        String strTrim;
        int iIntValue;
        char c2;
        char c3;
        char c4;
        char c5;
        boolean zE6615a3e4d79;
        c0 c0Var;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(h.b(new char[]{166, ' ', '\t', 224, 'b', '9', '!', 'b', 'F', 193, 186, 147, '.', 'j', '>', 'c', 194, ':'}, "̶͓̘͓͆͘"))));
                    strTrim = bufferedReader.readLine().trim();
                    bufferedReader.close();
                } catch (Exception unused) {
                    strTrim = null;
                }
                if (strTrim == null) {
                    try {
                        Method declaredMethod = Class.forName(h.b(new char[]{210, 226, '!', '`', ')', 149, 'm', 194, '_', 160, '.', 230, 182, 'B', 230, 129, 22, 149, '3', '{', 11, 'a', 142, 14, 178, 227}, "ʹ̗͏͗ʄʷ")).getDeclaredMethod(h.b(new char[]{138, ';', 221, 173, 19, 133, 213, 196, 229, 245, '-', '^', '|', 1, 'Y', '/', 18, 30}, "˵ə̳ʭʿ̰"), new Class[0]);
                        declaredMethod.setAccessible(true);
                        strTrim = (String) declaredMethod.invoke(null, new Object[0]);
                    } catch (Exception unused2) {
                        strTrim = null;
                    }
                }
                if ((strTrim == null ? false : context.getPackageName().equals(strTrim)) && !h.a()) {
                    if (this.h) {
                        if (growCallback != null) {
                            growCallback.onResult(100, "");
                        }
                        return;
                    }
                    try {
                        Pair<Integer, String> pairA = a(context);
                        iIntValue = ((Integer) pairA.first).intValue();
                        try {
                            String str3 = (String) pairA.second;
                            if (iIntValue == 1) {
                                g = str3;
                                this.h = true;
                                if (growCallback != null) {
                                    growCallback.onResult(200, str3);
                                }
                                return;
                            }
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        iIntValue = 0;
                    }
                    int i = iIntValue;
                    if (i < 0 && (c0Var = this.j) != null) {
                        try {
                            c0Var.e.edit().clear().commit();
                        } catch (Exception unused5) {
                        }
                    }
                    try {
                        new y(new a0(), new t()).a(context, ae4f51(new char[]{'P', '3', 146, 139, 194, 165, 182, 'I'}, "ʴɹʊ\u0379̟̂"), null, null);
                        try {
                            if (f) {
                                new Thread(new f(this, context)).start();
                                new Thread(new g(this, context)).start();
                            }
                            if (str.isEmpty()) {
                                zE6615a3e4d79 = false;
                                c2 = 18;
                                c3 = 0;
                                c4 = '\b';
                                c5 = 1;
                            } else {
                                c3 = 0;
                                c5 = 1;
                                c2 = 18;
                                c4 = '\b';
                                try {
                                    zE6615a3e4d79 = com.netease.mobsec.grow.poly.a.e6615a3e4d79(context, context.getAssets(), str, str2, false, false, i);
                                } catch (Exception e2) {
                                    e = e2;
                                    String str4 = f14104a;
                                    StringBuilder sb = new StringBuilder();
                                    char[] cArr = new char[32];
                                    cArr[c3] = 180;
                                    cArr[c5] = 242;
                                    cArr[2] = 160;
                                    cArr[3] = 'L';
                                    cArr[4] = 192;
                                    cArr[5] = 252;
                                    cArr[6] = 'm';
                                    cArr[7] = 196;
                                    cArr[c4] = 130;
                                    cArr[9] = 11;
                                    cArr[10] = 188;
                                    cArr[11] = 187;
                                    cArr[12] = 216;
                                    cArr[13] = 'g';
                                    cArr[14] = 188;
                                    cArr[15] = '3';
                                    cArr[16] = '\\';
                                    cArr[17] = 'B';
                                    cArr[c2] = 'p';
                                    cArr[19] = 'T';
                                    cArr[20] = 194;
                                    cArr[21] = 153;
                                    cArr[22] = 253;
                                    cArr[23] = 217;
                                    cArr[24] = '1';
                                    cArr[25] = 188;
                                    cArr[26] = 'B';
                                    cArr[27] = 16;
                                    cArr[28] = 133;
                                    cArr[29] = 130;
                                    cArr[30] = 'P';
                                    cArr[31] = '}';
                                    sb.append(ae4f51(cArr, "ʸɝ̓ʠ̔˪"));
                                    sb.append(e.getMessage());
                                    Log.e(str4, sb.toString());
                                    if (growCallback != null) {
                                        growCallback.onResult(PointerIconCompat.TYPE_NO_DROP, "");
                                    }
                                }
                            }
                            this.h = zE6615a3e4d79;
                            this.i = new q(context.getApplicationContext());
                            f14105b.execute(new a(growCallback));
                        } catch (Exception e3) {
                            e = e3;
                            c2 = 18;
                            c3 = 0;
                            c4 = '\b';
                            c5 = 1;
                        }
                        return;
                    } catch (Exception unused6) {
                        if (growCallback != null) {
                            growCallback.onResult(1011, "");
                            return;
                        }
                        return;
                    }
                }
                if (growCallback != null) {
                    growCallback.onResult(1010, "");
                }
                return;
            }
        }
        Log.e(f14104a, ae4f51(new char[]{'e', 130, 189, 196, 169, 'y', 156, 'T', '?', 131, 149, 'G', 233, 22, 161, 187, '%', 198, '!', 164, 143, JSONLexer.EOI, '%', 21, 128, '&', 192, 251, 237, 220, 233, 181, 191, 'b', '['}, "̲ˑ̺ˤɜˎ"));
        if (growCallback != null) {
            growCallback.onResult(PointerIconCompat.TYPE_VERTICAL_TEXT, "");
        }
    }
}
