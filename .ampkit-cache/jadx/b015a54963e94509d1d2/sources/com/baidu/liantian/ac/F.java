package com.baidu.liantian.ac;

import android.content.ContentValues;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.liantian.b;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.core.c;
import com.baidu.liantian.core.f;
import com.baidu.liantian.core.g;
import com.baidu.liantian.g.a;
import com.baidu.liantian.g.e;
import com.baidu.liantian.g.h;
import com.baidu.liantian.g.i;
import com.baidu.liantian.g.u;
import com.baidu.liantian.jni.Asc;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class F implements FI {
    private static F instance;
    private static Asc sAsc;

    private F() {
    }

    public static synchronized F getInstance() {
        if (instance == null) {
            instance = new F();
        }
        return instance;
    }

    @Override // com.baidu.liantian.ac.FI
    public byte[] ad(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    e.e("3");
                    byte[] bArrA = a.a(bArr2, bArr, true);
                    if (bArrA != null && bArrA.length > 0) {
                        return bArrA;
                    }
                    if (sAsc == null) {
                        sAsc = new Asc();
                    }
                    e.e("4");
                    try {
                        byte[] bArrDc = sAsc.dc(bArr, bArr2);
                        if (bArrDc == null || bArrDc.length == 0) {
                            e.e("5");
                        }
                        return bArrDc;
                    } catch (Throwable unused) {
                        e.a();
                        e.e("5");
                        return null;
                    }
                }
            } catch (Throwable unused2) {
                e.a();
            }
        }
        return null;
    }

    @Override // com.baidu.liantian.ac.FI
    public byte[] ae(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    e.e("0");
                    byte[] bArrA = a.a(bArr2, bArr);
                    if (bArrA != null && bArrA.length > 0) {
                        return bArrA;
                    }
                    if (sAsc == null) {
                        sAsc = new Asc();
                    }
                    e.e("1");
                    try {
                        byte[] bArrAc = sAsc.ac(bArr, bArr2);
                        if (bArrAc == null || bArrAc.length == 0) {
                            e.e("2");
                        }
                        return bArrAc;
                    } catch (Throwable unused) {
                        e.a();
                        e.e("2");
                        return null;
                    }
                }
            } catch (Throwable unused2) {
                e.a();
            }
        }
        return null;
    }

    @Override // com.baidu.liantian.ac.FI
    public boolean chh(Context context, String str) {
        return true;
    }

    @Override // com.baidu.liantian.ac.FI
    public void cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr) {
        try {
            Objects.toString(callback);
            b.a();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                f fVarA = f.a();
                if (fVarA == null) {
                    if (callback != null) {
                        callback.onEnd(new Object[0]);
                        return;
                    }
                    return;
                }
                ApkInfo apkInfoD = fVarA.d(str2);
                if (fVarA.d(str) == null || apkInfoD == null) {
                    if (callback != null) {
                        callback.onEnd(new Object[0]);
                        return;
                    }
                    return;
                }
                try {
                    Class<?> clsA = ((com.baidu.liantian.core.e) apkInfoD.classLoader).a("com.baidu.liantian.engine.EngineImpl");
                    Object objA = e.a(clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, null), str3, clsArr, objArr);
                    Objects.toString(objA);
                    b.a();
                    if (callback != null) {
                        callback.onEnd(objA);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    b.c();
                    if (callback != null) {
                        callback.onEnd(new Object[0]);
                        return;
                    }
                    return;
                }
            }
            if (callback != null) {
                callback.onEnd(new Object[0]);
            }
        } catch (Throwable unused) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public Pair<Integer, Object> cmsi(int i, String str, Class<?>[] clsArr, Object... objArr) {
        try {
            c cVarA = c.a();
            return cVarA == null ? new Pair<>(4, null) : cVarA.a(i, str, clsArr, objArr);
        } catch (Throwable unused) {
            e.a();
            return new Pair<>(3, null);
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public Map<Integer, String> gpd() {
        try {
            com.baidu.liantian.a.a aVar = com.baidu.liantian.a.a.d;
            if (aVar != null) {
                return aVar.b();
            }
            return null;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public String gs(String str) {
        ApkInfo apkInfoD;
        try {
            f fVarA = f.a();
            return (fVarA == null || (apkInfoD = fVarA.d(str)) == null) ? "" : apkInfoD.libPath;
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public String gta(Context context) {
        try {
            u.a(context);
            return u.a();
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public String gzd(Context context) {
        return h.b(context);
    }

    @Override // com.baidu.liantian.ac.FI
    public String p(String str) {
        try {
            ApkInfo apkInfo = f.a().f3918a.get(str);
            if (apkInfo == null) {
                return null;
            }
            return apkInfo.pkgPath;
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public void r(String str, IntentFilter intentFilter, String str2, String str3) {
        try {
            Objects.toString(intentFilter);
            b.a();
            if (!TextUtils.isEmpty(str) && intentFilter != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                f fVarA = f.a();
                Objects.toString(fVarA);
                b.a();
                if (fVarA != null) {
                    fVarA.a(new g(str, intentFilter, str2, str3));
                }
            }
        } catch (Throwable unused) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public byte[] rd(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrA = i.a(bArr, bArr2);
                    if (bArrA != null && bArrA.length > 0) {
                        return bArrA;
                    }
                    if (sAsc == null) {
                        sAsc = new Asc();
                    }
                    try {
                        return sAsc.dr(bArr, bArr2);
                    } catch (Throwable unused) {
                        e.a();
                        return null;
                    }
                }
            } catch (Throwable unused2) {
                e.a();
            }
        }
        return null;
    }

    @Override // com.baidu.liantian.ac.FI
    public byte[] re(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    e.e(GlobalSetting.NATIVE_UNIFIED_AD);
                    byte[] bArrA = i.a(bArr, bArr2);
                    if (bArrA != null && bArrA.length > 0) {
                        return bArrA;
                    }
                    if (sAsc == null) {
                        sAsc = new Asc();
                    }
                    e.e(GlobalSetting.UNIFIED_BANNER_AD);
                    try {
                        byte[] bArrAr = sAsc.ar(bArr, bArr2);
                        if (bArrAr == null || bArrAr.length == 0) {
                            e.e("8");
                        }
                        return bArrAr;
                    } catch (Throwable unused) {
                        e.a();
                        e.e("8");
                        return null;
                    }
                }
            } catch (Throwable unused2) {
                e.a();
            }
        }
        return null;
    }

    @Override // com.baidu.liantian.ac.FI
    public void rf(Context context) {
        try {
            new U(context.getApplicationContext(), 5, true).start();
        } catch (Throwable unused) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public void s(int i, boolean z) {
        try {
            com.baidu.liantian.a.a aVar = com.baidu.liantian.a.a.d;
            if (aVar != null) {
                int i2 = z ? 1 : 0;
                ContentValues contentValues = new ContentValues();
                contentValues.put("s", Integer.valueOf(i2));
                try {
                    aVar.f3872c.update("tbchliantian", contentValues, "k=" + i + " and n=1", null);
                } catch (Throwable unused) {
                    e.a();
                }
            }
        } catch (Throwable unused2) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public void sp(String str, boolean z) {
        try {
            com.baidu.liantian.a.a aVar = com.baidu.liantian.a.a.d;
            if (aVar != null) {
                int i = z ? 1 : 0;
                ContentValues contentValues = new ContentValues();
                contentValues.put("s", Integer.valueOf(i));
                try {
                    aVar.f3872c.update("tbchliantian", contentValues, "p=? and n=1", new String[]{str});
                } catch (Throwable unused) {
                    e.a();
                }
            }
        } catch (Throwable unused2) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public void u(String str) {
        try {
            c.a().a(str);
        } catch (Throwable unused) {
            e.a();
        }
    }

    @Override // com.baidu.liantian.ac.FI
    public void ur(String str, IntentFilter intentFilter, String str2, String str3) {
        f fVarA;
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (fVarA = f.a()) == null) {
                return;
            }
            fVarA.b(new g(str, intentFilter, str2, str3));
        } catch (Throwable unused) {
            e.a();
        }
    }
}
