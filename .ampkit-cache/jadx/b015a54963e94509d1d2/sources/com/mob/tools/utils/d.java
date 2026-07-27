package com.mob.tools.utils;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.mob.commons.l;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14074a;

    public d(Context context) {
        this.f14074a = context;
    }

    private boolean b() {
        try {
            Object objInvokeStaticMethodNoThrow = ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(l.a("027fg%feflfmfkfefnfmhkfngngehkJkh9fhinflfm_lhVfl4k0fk7h3hk"), null), l.a("003WglYhk"), "", "ro.build.tags");
            String strValueOf = objInvokeStaticMethodNoThrow != null ? String.valueOf(objInvokeStaticMethodNoThrow) : null;
            if (!(strValueOf != null && strValueOf.contains(l.a("009khShk*k^jmgjGh>gehk")))) {
                if (!g()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean c() {
        return "0".equals(com.mob.tools.b.b.a(this.f14074a).a(l.a("020WflfmfnhhfmfmZk'fngh@ifUhk_j3fn@iDfmVe2gj!hVfe")));
    }

    private boolean d() {
        String strA = com.mob.tools.b.b.a(this.f14074a).a(l.a("025$flfmfnhhfmfm)kSfnff$hWflfkghfkLh@fehhfmfm3k*hk<kfkh"));
        if (strA != null) {
            return TextUtils.equals(strA.toLowerCase(), "orange") || TextUtils.equals(strA.toLowerCase(), "red");
        }
        return false;
    }

    private boolean e() {
        String strA = com.mob.tools.b.b.a(this.f14074a).a(l.a("027GflfmfnhhfmfmOkAfnffhhfhHhkf5fnfe9h$fffk!ehXfjhkEkfkh"));
        return strA != null && TextUtils.equals(l.a("008IfiAgi(fmGe_gj+hBfe"), strA.toLowerCase());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean f() {
        Object objC;
        InputStream inputStream;
        ?? bufferedReader;
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        try {
            objC = v.c(l.a("010efkXkhUnlEflfmJen") + (iMyPid + l.a("007nTfhfmfiFgk,hk")));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("0142gl^hk7gg-glIfi*k3gn*k8flQhfSfh"), null, new Object[0]);
                if (inputStream != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                                sb.append("\n");
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    MobLog.getInstance().d(th);
                                    v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objC != null) {
                                    }
                                } catch (Throwable th2) {
                                    v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                    if (objC != null) {
                                        ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BfeHhQhk_kCflfmge"), null, new Object[0]);
                                    }
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = 0;
                    }
                } else {
                    bufferedReader = 0;
                }
                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objC != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BfeHhQhk_kCflfmge"), null, new Object[0]);
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                bufferedReader = inputStream;
                MobLog.getInstance().d(th);
                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objC != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BfeHhQhk_kCflfmge"), null, new Object[0]);
                }
                return sb.toString().contains(l.a("006Ofh)fQglfkhkgj"));
            }
        } catch (Throwable th5) {
            th = th5;
            objC = null;
            inputStream = null;
        }
        return sb.toString().contains(l.a("006Ofh)fQglfkhkgj"));
    }

    private boolean g() {
        try {
            if (new File(l.a("025n_hkgehkJkhDfhVnfllnEgnfi:lh)flfihkBhFflfn@flUgj")).exists()) {
                return true;
            }
            String[] strArr = {l.a("012n>feTfkfniAfm$efin"), l.a("016nXfeDfkfni?fm=efinLhhfk9gn"), l.a("017n%feVfkfni^fm%efinVgkhhfk[gn"), l.a("006nLhkhhfk*gn"), l.a("008nJhkfi n>hhfkYgn"), l.a("012n3hkgehk=khVfh:nWhhfk!gn"), l.a("017nIhkgehk]khUfhPnBhhfk gnVfn3h]gk<kn"), l.a("021nBhkgehkTkhJfh.n_hhfkJgnSghJf?fk8iZhk'f*gh_hn"), l.a("016nUhkgehk*khLfh0n-hkfe_nPgkhhfk,gn"), l.a("025nVhkgehk?khHfh8n%fihkfl8n=hiSh8jm7ghh>fejmflfmfm8kn"), l.a("013n]hkgehk6kh%fhZn1gkhhfk<gn"), l.a("013n5hkgehk*kh+fhKn%hkhhfk3gn"), l.a("012nJff3hg(fefmfl%nBhhfk:gn"), l.a("006nefejh"), l.a("005nJfe:fkf"), l.a("004n*feRhCff")};
            for (int i = 0; i < 16; i++) {
                if (new File(strArr[i], l.a("002Uhkfi")).exists()) {
                    return true;
                }
            }
            for (int i2 = 0; i2 < 16; i2++) {
                if (new File(strArr[i2], l.a("007'hhfihkgehhfmgk")).exists()) {
                    return true;
                }
            }
            for (int i3 = 0; i3 < 16; i3++) {
                if (new File(strArr[i3], l.a("006BfhYf7glfkhkgj")).exists()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
        return false;
    }

    public String a() {
        StringBuilder sb = new StringBuilder("");
        try {
            if (d()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (e()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (c()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (b()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
            if (f()) {
                sb.append("1");
            } else {
                sb.append("0");
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
