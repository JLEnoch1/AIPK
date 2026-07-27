package defpackage;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import java.io.File;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class oi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er3<File> f24838c;
    private final long d;
    private final long e;
    private final long f;
    private final wo0 g;
    private final CacheErrorLogger h;
    private final CacheEventListener i;
    private final bj0 j;
    private final Context k;
    private final boolean l;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f24839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f24840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private er3<File> f24841c;
        private long d;
        private long e;
        private long f;
        private wo0 g;
        private CacheErrorLogger h;
        private CacheEventListener i;
        private bj0 j;
        private boolean k;

        @Nullable
        private final Context l;

        class a implements er3<File> {
            a() {
            }

            @Override // defpackage.er3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public File get() {
                return b.this.l.getApplicationContext().getCacheDir();
            }
        }

        public oi0 m() {
            kz2.j((this.f24841c == null && this.l == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
            if (this.f24841c == null && this.l != null) {
                this.f24841c = new a();
            }
            return new oi0(this);
        }

        private b(@Nullable Context context) {
            this.f24839a = 1;
            this.f24840b = "image_cache";
            this.d = 41943040L;
            this.e = 10485760L;
            this.f = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
            this.g = new com.facebook.cache.disk.a();
            this.l = context;
        }
    }

    public static b l(@Nullable Context context) {
        return new b(context);
    }

    public String a() {
        return this.f24837b;
    }

    public er3<File> b() {
        return this.f24838c;
    }

    public CacheErrorLogger c() {
        return this.h;
    }

    public CacheEventListener d() {
        return this.i;
    }

    public long e() {
        return this.d;
    }

    public bj0 f() {
        return this.j;
    }

    public wo0 g() {
        return this.g;
    }

    public Context getContext() {
        return this.k;
    }

    public boolean h() {
        return this.l;
    }

    public long i() {
        return this.e;
    }

    public long j() {
        return this.f;
    }

    public int k() {
        return this.f24836a;
    }

    private oi0(b bVar) {
        this.f24836a = bVar.f24839a;
        this.f24837b = (String) kz2.g(bVar.f24840b);
        this.f24838c = (er3) kz2.g(bVar.f24841c);
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = (wo0) kz2.g(bVar.g);
        this.h = bVar.h == null ? com.facebook.cache.common.b.b() : bVar.h;
        this.i = bVar.i == null ? re2.h() : bVar.i;
        this.j = bVar.j == null ? ue2.b() : bVar.j;
        this.k = bVar.l;
        this.l = bVar.k;
    }
}
