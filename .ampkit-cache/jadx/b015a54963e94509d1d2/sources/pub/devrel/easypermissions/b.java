package pub.devrel.easypermissions;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f25339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f25340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f25341c;
    int d;
    String e;
    String[] f;

    b(@NonNull String str, @NonNull String str2, @NonNull String str3, @StyleRes int i, int i2, @NonNull String[] strArr) {
        this.f25339a = str;
        this.f25340b = str2;
        this.e = str3;
        this.f25341c = i;
        this.d = i2;
        this.f = strArr;
    }

    AlertDialog a(Context context, DialogInterface.OnClickListener onClickListener) {
        return (this.f25341c > 0 ? new AlertDialog.Builder(context, this.f25341c) : new AlertDialog.Builder(context)).setCancelable(false).setPositiveButton(this.f25339a, onClickListener).setNegativeButton(this.f25340b, onClickListener).setMessage(this.e).create();
    }

    androidx.appcompat.app.AlertDialog b(Context context, DialogInterface.OnClickListener onClickListener) {
        int i = this.f25341c;
        return (i > 0 ? new AlertDialog.Builder(context, i) : new AlertDialog.Builder(context)).setCancelable(false).setPositiveButton(this.f25339a, onClickListener).setNegativeButton(this.f25340b, onClickListener).setMessage(this.e).create();
    }

    Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("positiveButton", this.f25339a);
        bundle.putString("negativeButton", this.f25340b);
        bundle.putString("rationaleMsg", this.e);
        bundle.putInt("theme", this.f25341c);
        bundle.putInt("requestCode", this.d);
        bundle.putStringArray("permissions", this.f);
        return bundle;
    }

    b(Bundle bundle) {
        this.f25339a = bundle.getString("positiveButton");
        this.f25340b = bundle.getString("negativeButton");
        this.e = bundle.getString("rationaleMsg");
        this.f25341c = bundle.getInt("theme");
        this.d = bundle.getInt("requestCode");
        this.f = bundle.getStringArray("permissions");
    }
}
