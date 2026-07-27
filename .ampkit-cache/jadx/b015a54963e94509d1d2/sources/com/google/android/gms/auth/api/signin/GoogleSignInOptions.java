package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.jb3;
import defpackage.tc1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractSafeParcelable implements a.d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    @NonNull
    public static final GoogleSignInOptions l;

    @NonNull
    public static final GoogleSignInOptions m;

    @NonNull
    @VisibleForTesting
    public static final Scope n = new Scope("profile");

    @NonNull
    @VisibleForTesting
    public static final Scope o = new Scope(NotificationCompat.CATEGORY_EMAIL);

    @NonNull
    @VisibleForTesting
    public static final Scope p = new Scope("openid");

    @NonNull
    @VisibleForTesting
    public static final Scope q;

    @NonNull
    @VisibleForTesting
    public static final Scope r;
    private static final Comparator s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f10317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Account f10318c;
    private boolean d;
    private final boolean e;
    private final boolean f;

    @Nullable
    private String g;

    @Nullable
    private String h;
    private ArrayList i;

    @Nullable
    private String j;
    private Map k;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10321c;
        private boolean d;

        @Nullable
        private String e;

        @Nullable
        private Account f;

        @Nullable
        private String g;

        @Nullable
        private String i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set f10319a = new HashSet();
        private Map h = new HashMap();

        @NonNull
        public GoogleSignInOptions a() {
            if (this.f10319a.contains(GoogleSignInOptions.r)) {
                Set set = this.f10319a;
                Scope scope = GoogleSignInOptions.q;
                if (set.contains(scope)) {
                    this.f10319a.remove(scope);
                }
            }
            if (this.d && (this.f == null || !this.f10319a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f10319a), this.f, this.d, this.f10320b, this.f10321c, this.e, this.g, this.h, this.i);
        }

        @NonNull
        @CanIgnoreReturnValue
        public a b() {
            this.f10319a.add(GoogleSignInOptions.p);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a c() {
            this.f10319a.add(GoogleSignInOptions.n);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public a d(@NonNull Scope scope, @NonNull Scope... scopeArr) {
            this.f10319a.add(scope);
            this.f10319a.addAll(Arrays.asList(scopeArr));
            return this;
        }
    }

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        q = scope;
        r = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.c();
        l = aVar.a();
        a aVar2 = new a();
        aVar2.d(scope, new Scope[0]);
        m = aVar2.a();
        CREATOR = new c();
        s = new b();
    }

    GoogleSignInOptions(int i, ArrayList arrayList, @Nullable Account account, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2, ArrayList arrayList2, @Nullable String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, I(arrayList2), str3);
    }

    private static Map I(@Nullable List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.getType()), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    @NonNull
    public ArrayList<Scope> A() {
        return new ArrayList<>(this.f10317b);
    }

    @Nullable
    public String D() {
        return this.g;
    }

    public boolean E() {
        return this.f;
    }

    public boolean F() {
        return this.d;
    }

    public boolean H() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.i.isEmpty() && googleSignInOptions.i.isEmpty() && this.f10317b.size() == googleSignInOptions.A().size() && this.f10317b.containsAll(googleSignInOptions.A())) {
                Account account = this.f10318c;
                if (account == null) {
                    if (googleSignInOptions.getAccount() == null) {
                        if (TextUtils.isEmpty(this.g)) {
                            if (this.g.equals(googleSignInOptions.D())) {
                                if (this.f == googleSignInOptions.E()) {
                                    if (!TextUtils.equals(this.j, googleSignInOptions.w())) {
                                    }
                                }
                            }
                        } else if (TextUtils.isEmpty(googleSignInOptions.D())) {
                            if (this.f == googleSignInOptions.E() && this.d == googleSignInOptions.F() && this.e == googleSignInOptions.H()) {
                                if (!TextUtils.equals(this.j, googleSignInOptions.w())) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.getAccount())) {
                    if (TextUtils.isEmpty(this.g)) {
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    @Nullable
    public Account getAccount() {
        return this.f10318c;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f10317b;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((Scope) arrayList2.get(i)).q());
        }
        Collections.sort(arrayList);
        tc1 tc1Var = new tc1();
        tc1Var.a(arrayList);
        tc1Var.a(this.f10318c);
        tc1Var.a(this.g);
        tc1Var.c(this.f);
        tc1Var.c(this.d);
        tc1Var.c(this.e);
        tc1Var.a(this.j);
        return tc1Var.b();
    }

    @NonNull
    public ArrayList<GoogleSignInOptionsExtensionParcelable> q() {
        return this.i;
    }

    @Nullable
    public String w() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10316a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.u(parcel, 2, A(), false);
        jb3.o(parcel, 3, getAccount(), i, false);
        jb3.c(parcel, 4, F());
        jb3.c(parcel, 5, H());
        jb3.c(parcel, 6, E());
        jb3.q(parcel, 7, D(), false);
        jb3.q(parcel, 8, this.h, false);
        jb3.u(parcel, 9, q(), false);
        jb3.q(parcel, 10, w(), false);
        jb3.b(parcel, iA);
    }

    private GoogleSignInOptions(int i, ArrayList arrayList, @Nullable Account account, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2, Map map, @Nullable String str3) {
        this.f10316a = i;
        this.f10317b = arrayList;
        this.f10318c = account;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str;
        this.h = str2;
        this.i = new ArrayList(map.values());
        this.k = map;
        this.j = str3;
    }
}
