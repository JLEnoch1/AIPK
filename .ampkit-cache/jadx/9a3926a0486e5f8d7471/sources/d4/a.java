package d4;

import android.os.AsyncTask;
import com.secret.prettyhezi.j;
import g4.b;
import g4.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f9405a = b.g();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(String... strArr) {
        String str = strArr[0];
        String strD = str.startsWith("/") ? str : f9405a.d(str);
        if (strD != null) {
            return strD;
        }
        String strN = c.n();
        if (j.e(str, strN) == 200) {
            return f9405a.a(str, strN, true);
        }
        return null;
    }
}
