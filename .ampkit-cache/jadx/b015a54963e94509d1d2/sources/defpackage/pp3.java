package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class pp3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f25300c = new ReentrantLock();

    @Nullable
    @GuardedBy("sLk")
    private static pp3 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f25301a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("mLk")
    private final SharedPreferences f25302b;

    @VisibleForTesting
    pp3(Context context) {
        this.f25302b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @NonNull
    public static pp3 a(@NonNull Context context) {
        mz2.k(context);
        Lock lock = f25300c;
        lock.lock();
        try {
            if (d == null) {
                d = new pp3(context.getApplicationContext());
            }
            pp3 pp3Var = d;
            lock.unlock();
            return pp3Var;
        } catch (Throwable th) {
            f25300c.unlock();
            throw th;
        }
    }

    private static final String d(String str, String str2) {
        return str + Constants.COLON_SEPARATOR + str2;
    }

    @Nullable
    public GoogleSignInAccount b() {
        String strC;
        String strC2 = c("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strC2) || (strC = c(d("googleSignInAccount", strC2))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.S(strC);
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    protected final String c(@NonNull String str) {
        this.f25301a.lock();
        try {
            return this.f25302b.getString(str, null);
        } finally {
            this.f25301a.unlock();
        }
    }
}
