package defpackage;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Scope;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class mx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Account f24419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f24420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f24421c;
    private final Map d;
    private final int e;

    @Nullable
    private final View f;
    private final String g;
    private final String h;
    private final ll3 i;
    private Integer j;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Account f24422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArraySet f24423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f24424c;
        private String d;
        private final ll3 e = ll3.j;

        @NonNull
        public mx a() {
            return new mx(this.f24422a, this.f24423b, null, 0, null, this.f24424c, this.d, this.e, false);
        }

        @NonNull
        @CanIgnoreReturnValue
        public a b(@NonNull String str) {
            this.f24424c = str;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final a c(@NonNull Collection collection) {
            if (this.f24423b == null) {
                this.f24423b = new ArraySet();
            }
            this.f24423b.addAll(collection);
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final a d(@Nullable Account account) {
            this.f24422a = account;
            return this;
        }

        @NonNull
        @CanIgnoreReturnValue
        public final a e(@NonNull String str) {
            this.d = str;
            return this;
        }
    }

    public mx(@Nullable Account account, @NonNull Set set, @NonNull Map map, int i, @Nullable View view, @NonNull String str, @NonNull String str2, @Nullable ll3 ll3Var, boolean z) {
        this.f24419a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f24420b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.d = map;
        this.f = view;
        this.e = i;
        this.g = str;
        this.h = str2;
        this.i = ll3Var == null ? ll3.j : ll3Var;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((um5) it.next()).f26845a);
        }
        this.f24421c = Collections.unmodifiableSet(hashSet);
    }

    @androidx.annotation.Nullable
    public Account a() {
        return this.f24419a;
    }

    @NonNull
    public Account b() {
        Account account = this.f24419a;
        return account != null ? account : new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
    }

    @NonNull
    public Set<Scope> c() {
        return this.f24421c;
    }

    @NonNull
    public String d() {
        return this.g;
    }

    @NonNull
    public Set<Scope> e() {
        return this.f24420b;
    }

    @NonNull
    public final ll3 f() {
        return this.i;
    }

    @androidx.annotation.Nullable
    public final Integer g() {
        return this.j;
    }

    @androidx.annotation.Nullable
    public final String h() {
        return this.h;
    }

    public final void i(@NonNull Integer num) {
        this.j = num;
    }
}
