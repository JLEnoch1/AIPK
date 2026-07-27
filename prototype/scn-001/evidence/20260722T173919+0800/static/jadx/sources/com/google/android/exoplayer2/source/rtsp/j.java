package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import anet.channel.util.HttpConstant;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.m;
import com.google.android.exoplayer2.source.rtsp.n;
import com.google.android.exoplayer2.source.rtsp.t;
import com.google.android.exoplayer2.source.rtsp.v;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import defpackage.ba3;
import defpackage.lq1;
import defpackage.mf;
import defpackage.p54;
import defpackage.yy1;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes3.dex */
final class j implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f9915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9917c;
    private final SocketFactory d;
    private final boolean e;
    private Uri i;

    @Nullable
    private v.a k;

    @Nullable
    private String l;

    @Nullable
    private b m;

    @Nullable
    private i n;
    private boolean p;
    private boolean q;
    private boolean r;
    private final ArrayDeque<n.d> f = new ArrayDeque<>();
    private final SparseArray<y> g = new SparseArray<>();
    private final d h = new d();
    private t j = new t(new c());
    private long s = -9223372036854775807L;
    private int o = -1;

    private final class b implements Runnable, Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f9918a = p54.w();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f9919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9920c;

        public b(long j) {
            this.f9919b = j;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f9920c = false;
            this.f9918a.removeCallbacks(this);
        }

        public void h() {
            if (this.f9920c) {
                return;
            }
            this.f9920c = true;
            this.f9918a.postDelayed(this, this.f9919b);
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.h.e(j.this.i, j.this.l);
            this.f9918a.postDelayed(this, this.f9919b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements t.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f9921a = p54.w();

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void h(List<String> list) {
            j.this.K0(list);
            if (v.d(list)) {
                g(list);
            } else {
                f(list);
            }
        }

        private void f(List<String> list) {
            j.this.h.d(Integer.parseInt((String) mf.e(v.j(list).f9980c.d("CSeq"))));
        }

        private void g(List<String> list) {
            int i;
            ImmutableList<c0> immutableListOf;
            z zVarK = v.k(list);
            int i2 = Integer.parseInt((String) mf.e(zVarK.f9982b.d("CSeq")));
            y yVar = (y) j.this.g.get(i2);
            if (yVar == null) {
                return;
            }
            j.this.g.remove(i2);
            int i3 = yVar.f9979b;
            try {
                i = zVarK.f9981a;
            } catch (ParserException e) {
                j.this.F0(new RtspMediaSource.RtspPlaybackException(e));
                return;
            }
            if (i == 200) {
                switch (i3) {
                    case 1:
                    case 3:
                    case 7:
                    case 8:
                    case 9:
                    case 11:
                    case 12:
                        return;
                    case 2:
                        i(new l(i, e0.b(zVarK.f9983c)));
                        return;
                    case 4:
                        j(new w(i, v.i(zVarK.f9982b.d("Public"))));
                        return;
                    case 5:
                        k();
                        return;
                    case 6:
                        String strD = zVarK.f9982b.d(Headers.KEY_RANGE);
                        a0 a0VarD = strD == null ? a0.f9873c : a0.d(strD);
                        try {
                            String strD2 = zVarK.f9982b.d("RTP-Info");
                            immutableListOf = strD2 == null ? ImmutableList.of() : c0.a(strD2, j.this.i);
                        } catch (ParserException unused) {
                            immutableListOf = ImmutableList.of();
                        }
                        l(new x(zVarK.f9981a, a0VarD, immutableListOf));
                        return;
                    case 10:
                        String strD3 = zVarK.f9982b.d("Session");
                        String strD4 = zVarK.f9982b.d("Transport");
                        if (strD3 == null || strD4 == null) {
                            throw ParserException.createForMalformedManifest("Missing mandatory session or transport header", null);
                        }
                        m(new b0(zVarK.f9981a, v.l(strD3), strD4));
                        return;
                    default:
                        throw new IllegalStateException();
                }
                j.this.F0(new RtspMediaSource.RtspPlaybackException(e));
                return;
            }
            if (i != 401) {
                if (i == 301 || i == 302) {
                    if (j.this.o != -1) {
                        j.this.o = 0;
                    }
                    String strD5 = zVarK.f9982b.d("Location");
                    if (strD5 == null) {
                        j.this.f9915a.b("Redirection without new location.", null);
                        return;
                    }
                    Uri uri = Uri.parse(strD5);
                    j.this.i = v.o(uri);
                    j.this.k = v.m(uri);
                    j.this.h.c(j.this.i, j.this.l);
                    return;
                }
            } else if (j.this.k != null && !j.this.q) {
                ImmutableList<String> immutableListE = zVarK.f9982b.e("WWW-Authenticate");
                if (immutableListE.isEmpty()) {
                    throw ParserException.createForMalformedManifest("Missing WWW-Authenticate header in a 401 response.", null);
                }
                for (int i4 = 0; i4 < immutableListE.size(); i4++) {
                    j.this.n = v.n(immutableListE.get(i4));
                    if (j.this.n.f9911a == 2) {
                        break;
                    }
                }
                j.this.h.b();
                j.this.q = true;
                return;
            }
            j jVar = j.this;
            String strS = v.s(i3);
            int i5 = zVarK.f9981a;
            StringBuilder sb = new StringBuilder(String.valueOf(strS).length() + 12);
            sb.append(strS);
            sb.append(" ");
            sb.append(i5);
            jVar.F0(new RtspMediaSource.RtspPlaybackException(sb.toString()));
        }

        private void i(l lVar) {
            a0 a0VarD = a0.f9873c;
            String str = lVar.f9929b.f9888a.get("range");
            if (str != null) {
                try {
                    a0VarD = a0.d(str);
                } catch (ParserException e) {
                    j.this.f9915a.b("SDP format error.", e);
                    return;
                }
            }
            ImmutableList<s> immutableListA0 = j.A0(lVar.f9929b, j.this.i);
            if (immutableListA0.isEmpty()) {
                j.this.f9915a.b("No playable track.", null);
            } else {
                j.this.f9915a.g(a0VarD, immutableListA0);
                j.this.p = true;
            }
        }

        private void j(w wVar) {
            if (j.this.m != null) {
                return;
            }
            if (j.O0(wVar.f9974b)) {
                j.this.h.c(j.this.i, j.this.l);
            } else {
                j.this.f9915a.b("DESCRIBE not supported.", null);
            }
        }

        private void k() {
            mf.g(j.this.o == 2);
            j.this.o = 1;
            j.this.r = false;
            if (j.this.s != -9223372036854775807L) {
                j jVar = j.this;
                jVar.R0(p54.i1(jVar.s));
            }
        }

        private void l(x xVar) {
            mf.g(j.this.o == 1);
            j.this.o = 2;
            if (j.this.m == null) {
                j jVar = j.this;
                jVar.m = jVar.new b(30000L);
                j.this.m.h();
            }
            j.this.s = -9223372036854775807L;
            j.this.f9916b.e(p54.E0(xVar.f9976b.f9874a), xVar.f9977c);
        }

        private void m(b0 b0Var) {
            mf.g(j.this.o != -1);
            j.this.o = 1;
            j.this.l = b0Var.f9877b.f9971a;
            j.this.C0();
        }

        @Override // com.google.android.exoplayer2.source.rtsp.t.d
        public /* synthetic */ void a(Exception exc) {
            ba3.a(this, exc);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.t.d
        public /* synthetic */ void b(List list, Exception exc) {
            ba3.b(this, list, exc);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.t.d
        public void c(final List<String> list) {
            this.f9921a.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9926a.h(list);
                }
            });
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y f9924b;

        private d() {
        }

        private y a(int i, @Nullable String str, Map<String, String> map, Uri uri) {
            String str2 = j.this.f9917c;
            int i2 = this.f9923a;
            this.f9923a = i2 + 1;
            m.b bVar = new m.b(str2, str, i2);
            if (j.this.n != null) {
                mf.i(j.this.k);
                try {
                    bVar.b(HttpConstant.AUTHORIZATION, j.this.n.a(j.this.k, uri, i));
                } catch (ParserException e) {
                    j.this.F0(new RtspMediaSource.RtspPlaybackException(e));
                }
            }
            bVar.d(map);
            return new y(uri, i, bVar.e(), "");
        }

        private void h(y yVar) {
            int i = Integer.parseInt((String) mf.e(yVar.f9980c.d("CSeq")));
            mf.g(j.this.g.get(i) == null);
            j.this.g.append(i, yVar);
            ImmutableList<String> immutableListP = v.p(yVar);
            j.this.K0(immutableListP);
            j.this.j.q(immutableListP);
            this.f9924b = yVar;
        }

        private void i(z zVar) {
            ImmutableList<String> immutableListQ = v.q(zVar);
            j.this.K0(immutableListQ);
            j.this.j.q(immutableListQ);
        }

        public void b() {
            mf.i(this.f9924b);
            ImmutableListMultimap<String, String> immutableListMultimapB = this.f9924b.f9980c.b();
            HashMap map = new HashMap();
            for (String str : immutableListMultimapB.keySet()) {
                if (!str.equals("CSeq") && !str.equals("User-Agent") && !str.equals("Session") && !str.equals(HttpConstant.AUTHORIZATION)) {
                    map.put(str, (String) com.google.common.collect.b0.g(immutableListMultimapB.get(str)));
                }
            }
            h(a(this.f9924b.f9979b, j.this.l, map, this.f9924b.f9978a));
        }

        public void c(Uri uri, @Nullable String str) {
            h(a(2, str, ImmutableMap.of(), uri));
        }

        public void d(int i) {
            i(new z(405, new m.b(j.this.f9917c, j.this.l, i).e()));
            this.f9923a = Math.max(this.f9923a, i + 1);
        }

        public void e(Uri uri, @Nullable String str) {
            h(a(4, str, ImmutableMap.of(), uri));
        }

        public void f(Uri uri, String str) {
            mf.g(j.this.o == 2);
            h(a(5, str, ImmutableMap.of(), uri));
            j.this.r = true;
        }

        public void g(Uri uri, long j, String str) {
            boolean z = true;
            if (j.this.o != 1 && j.this.o != 2) {
                z = false;
            }
            mf.g(z);
            h(a(6, str, ImmutableMap.of(Headers.KEY_RANGE, a0.b(j)), uri));
        }

        public void j(Uri uri, String str, @Nullable String str2) {
            j.this.o = 0;
            h(a(10, str2, ImmutableMap.of("Transport", str), uri));
        }

        public void k(Uri uri, String str) {
            if (j.this.o == -1 || j.this.o == 0) {
                return;
            }
            j.this.o = 0;
            h(a(12, str, ImmutableMap.of(), uri));
        }
    }

    public interface e {
        void c(RtspMediaSource.RtspPlaybackException rtspPlaybackException);

        void d();

        void e(long j, ImmutableList<c0> immutableList);
    }

    public interface f {
        void b(String str, @Nullable Throwable th);

        void g(a0 a0Var, ImmutableList<s> immutableList);
    }

    public j(f fVar, e eVar, String str, Uri uri, SocketFactory socketFactory, boolean z) {
        this.f9915a = fVar;
        this.f9916b = eVar;
        this.f9917c = str;
        this.d = socketFactory;
        this.e = z;
        this.i = v.o(uri);
        this.k = v.m(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList<s> A0(d0 d0Var, Uri uri) {
        ImmutableList.a aVar = new ImmutableList.a();
        for (int i = 0; i < d0Var.f9889b.size(); i++) {
            com.google.android.exoplayer2.source.rtsp.a aVar2 = d0Var.f9889b.get(i);
            if (h.b(aVar2)) {
                aVar.a(new s(aVar2, uri));
            }
        }
        return aVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        n.d dVarPollFirst = this.f.pollFirst();
        if (dVarPollFirst == null) {
            this.f9916b.d();
        } else {
            this.h.j(dVarPollFirst.c(), dVarPollFirst.d(), this.l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0(Throwable th) {
        RtspMediaSource.RtspPlaybackException rtspPlaybackException = th instanceof RtspMediaSource.RtspPlaybackException ? (RtspMediaSource.RtspPlaybackException) th : new RtspMediaSource.RtspPlaybackException(th);
        if (this.p) {
            this.f9916b.c(rtspPlaybackException);
        } else {
            this.f9915a.b(com.google.common.base.j.e(th.getMessage()), th);
        }
    }

    private Socket I0(Uri uri) throws IOException {
        mf.a(uri.getHost() != null);
        return this.d.createSocket((String) mf.e(uri.getHost()), uri.getPort() > 0 ? uri.getPort() : MediaPlayer.MEDIA_PLAYER_OPTION_SAMPLE_RATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(List<String> list) {
        if (this.e) {
            yy1.b("RtspClient", lq1.h("\n").d(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean O0(List<Integer> list) {
        return list.isEmpty() || list.contains(2);
    }

    public int J0() {
        return this.o;
    }

    public void L0(int i, t.b bVar) {
        this.j.m(i, bVar);
    }

    public void M0() {
        try {
            close();
            t tVar = new t(new c());
            this.j = tVar;
            tVar.h(I0(this.i));
            this.l = null;
            this.q = false;
            this.n = null;
        } catch (IOException e2) {
            this.f9916b.c(new RtspMediaSource.RtspPlaybackException(e2));
        }
    }

    public void N0(long j) {
        if (this.o == 2 && !this.r) {
            this.h.f(this.i, (String) mf.e(this.l));
        }
        this.s = j;
    }

    public void P0(List<n.d> list) {
        this.f.addAll(list);
        C0();
    }

    public void Q0() throws IOException {
        try {
            this.j.h(I0(this.i));
            this.h.e(this.i, this.l);
        } catch (IOException e2) {
            p54.n(this.j);
            throw e2;
        }
    }

    public void R0(long j) {
        this.h.g(this.i, j, (String) mf.e(this.l));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.m;
        if (bVar != null) {
            bVar.close();
            this.m = null;
            this.h.k(this.i, (String) mf.e(this.l));
        }
        this.j.close();
    }
}
