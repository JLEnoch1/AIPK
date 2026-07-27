package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jb3;
import defpackage.rl2;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f10469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f10470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10471c;
    private final int d;

    WebImage(int i, Uri uri, int i2, int i3) {
        this.f10469a = i;
        this.f10470b = uri;
        this.f10471c = i2;
        this.d = i3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (rl2.a(this.f10470b, webImage.f10470b) && this.f10471c == webImage.f10471c && this.d == webImage.d) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.d;
    }

    public int getWidth() {
        return this.f10471c;
    }

    public int hashCode() {
        return rl2.b(this.f10470b, Integer.valueOf(this.f10471c), Integer.valueOf(this.d));
    }

    @NonNull
    public Uri q() {
        return this.f10470b;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f10471c), Integer.valueOf(this.d), this.f10470b.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int i2 = this.f10469a;
        int iA = jb3.a(parcel);
        jb3.j(parcel, 1, i2);
        jb3.o(parcel, 2, q(), i, false);
        jb3.j(parcel, 3, getWidth());
        jb3.j(parcel, 4, getHeight());
        jb3.b(parcel, iA);
    }

    public WebImage(@NonNull Uri uri, int i, int i2) throws IllegalArgumentException {
        this(1, uri, i, i2);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebImage(@NonNull JSONObject jSONObject) throws IllegalArgumentException {
        Uri uri = Uri.EMPTY;
        if (jSONObject.has("url")) {
            try {
                uri = Uri.parse(jSONObject.getString("url"));
            } catch (JSONException unused) {
            }
        }
        this(uri, jSONObject.optInt(MediaFormat.KEY_WIDTH, 0), jSONObject.optInt(MediaFormat.KEY_HEIGHT, 0));
    }
}
