package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.b;
import android.support.v4.media.e;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence f154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CharSequence f155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bitmap f156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f159h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f160k;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.e(android.support.v4.media.b.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i6) {
            return new MediaDescriptionCompat[i6];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CharSequence f162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Uri f166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Uri f168h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f161a, this.f162b, this.f163c, this.f164d, this.f165e, this.f166f, this.f167g, this.f168h);
        }

        public b b(CharSequence charSequence) {
            this.f164d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f167g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f165e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f166f = uri;
            return this;
        }

        public b f(String str) {
            this.f161a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f168h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f163c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f162b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f152a = str;
        this.f153b = charSequence;
        this.f154c = charSequence2;
        this.f155d = charSequence3;
        this.f156e = bitmap;
        this.f157f = uri;
        this.f158g = bundle;
        this.f159h = uri2;
    }

    public static MediaDescriptionCompat e(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        int i6 = Build.VERSION.SDK_INT;
        b bVar = new b();
        bVar.f(android.support.v4.media.b.f(obj));
        bVar.i(android.support.v4.media.b.h(obj));
        bVar.h(android.support.v4.media.b.g(obj));
        bVar.b(android.support.v4.media.b.b(obj));
        bVar.d(android.support.v4.media.b.d(obj));
        bVar.e(android.support.v4.media.b.e(obj));
        Bundle bundleC = android.support.v4.media.b.c(obj);
        if (bundleC != null) {
            MediaSessionCompat.a(bundleC);
            uri = (Uri) bundleC.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = bundleC;
        } else if (!bundleC.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleC.size() != 2) {
            bundleC.remove("android.support.v4.media.description.MEDIA_URI");
            bundleC.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleC;
        }
        bVar.c(bundle);
        if (uri != null) {
            bVar.g(uri);
        } else if (i6 >= 23) {
            bVar.g(e.a(obj));
        }
        MediaDescriptionCompat mediaDescriptionCompatA = bVar.a();
        mediaDescriptionCompatA.f160k = obj;
        return mediaDescriptionCompatA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object f() {
        Object obj = this.f160k;
        if (obj != null) {
            return obj;
        }
        int i6 = Build.VERSION.SDK_INT;
        Object objB = b.a.b();
        b.a.g(objB, this.f152a);
        b.a.i(objB, this.f153b);
        b.a.h(objB, this.f154c);
        b.a.c(objB, this.f155d);
        b.a.e(objB, this.f156e);
        b.a.f(objB, this.f157f);
        Bundle bundle = this.f158g;
        if (i6 < 23 && this.f159h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f159h);
        }
        b.a.d(objB, bundle);
        if (i6 >= 23) {
            e.a.a(objB, this.f159h);
        }
        Object objA = b.a.a(objB);
        this.f160k = objA;
        return objA;
    }

    public String toString() {
        return ((Object) this.f153b) + ", " + ((Object) this.f154c) + ", " + ((Object) this.f155d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        android.support.v4.media.b.i(f(), parcel, i6);
    }
}
