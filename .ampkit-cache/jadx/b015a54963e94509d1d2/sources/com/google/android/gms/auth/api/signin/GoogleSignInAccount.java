package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.mz2;
import defpackage.qx;
import defpackage.yd0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    @NonNull
    @VisibleForTesting
    public static final qx n = yd0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f10314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f10315c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @Nullable
    private final Uri f;

    @Nullable
    private String g;
    private final long h;
    private final String i;
    final List j;

    @Nullable
    private final String k;

    @Nullable
    private final String l;
    private final Set m = new HashSet();

    GoogleSignInAccount(int i, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Uri uri, @Nullable String str5, long j, String str6, List list, @Nullable String str7, @Nullable String str8) {
        this.f10313a = i;
        this.f10314b = str;
        this.f10315c = str2;
        this.d = str3;
        this.e = str4;
        this.f = uri;
        this.g = str5;
        this.h = j;
        this.i = str6;
        this.j = list;
        this.k = str7;
        this.l = str8;
    }

    @NonNull
    public static GoogleSignInAccount J(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Uri uri, @Nullable Long l, @NonNull String str7, @NonNull Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l.longValue(), mz2.e(str7), new ArrayList((Collection) mz2.k(set)), str5, str6);
    }

    @Nullable
    public static GoogleSignInAccount S(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        GoogleSignInAccount googleSignInAccountJ = J(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has(NotificationCompat.CATEGORY_EMAIL) ? jSONObject.optString(NotificationCompat.CATEGORY_EMAIL) : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountJ.g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountJ;
    }

    @Nullable
    public String A() {
        return this.l;
    }

    @Nullable
    public String D() {
        return this.k;
    }

    @Nullable
    public String E() {
        return this.f10315c;
    }

    @Nullable
    public Uri F() {
        return this.f;
    }

    @NonNull
    public Set<Scope> H() {
        HashSet hashSet = new HashSet(this.j);
        hashSet.addAll(this.m);
        return hashSet;
    }

    @Nullable
    public String I() {
        return this.g;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.i.equals(this.i) && googleSignInAccount.H().equals(H());
    }

    @Nullable
    public Account getAccount() {
        String str = this.d;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    @Nullable
    public String getId() {
        return this.f10314b;
    }

    public int hashCode() {
        return ((this.i.hashCode() + 527) * 31) + H().hashCode();
    }

    @Nullable
    public String q() {
        return this.e;
    }

    @Nullable
    public String w() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, this.f10313a);
        jb3.q(parcel, 2, getId(), false);
        jb3.q(parcel, 3, E(), false);
        jb3.q(parcel, 4, w(), false);
        jb3.q(parcel, 5, q(), false);
        jb3.o(parcel, 6, F(), i, false);
        jb3.q(parcel, 7, I(), false);
        jb3.l(parcel, 8, this.h);
        jb3.q(parcel, 9, this.i, false);
        jb3.u(parcel, 10, this.j, false);
        jb3.q(parcel, 11, D(), false);
        jb3.q(parcel, 12, A(), false);
        jb3.b(parcel, iA);
    }
}
