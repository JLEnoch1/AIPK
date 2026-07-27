package defpackage;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class zl5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28736b;

    public zl5(String str) {
        String strB = b(str);
        this.f28735a = strB;
        this.f28736b = a(strB);
    }

    public static int a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static zl5 c(String str) {
        return new zl5(str);
    }

    public final String b(String str) {
        str.hashCode();
        switch (str) {
            case "up_msg_turn_on_push":
            case "up_msg_query_push_status":
            case "up_msg_request_push_token":
            case "up_msg_turn_off_push":
            case "up_msg_unregister_push_token":
                return "push_type_default";
            default:
                return str;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zl5.class != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f28735a, ((zl5) obj).f28735a);
    }

    public final int hashCode() {
        return this.f28736b;
    }
}
