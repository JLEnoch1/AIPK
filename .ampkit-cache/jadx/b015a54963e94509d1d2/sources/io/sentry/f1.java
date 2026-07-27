package io.sentry;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.SentryItemType;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class f1 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f22658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryItemType f22659c;
    private final int d;
    private final Callable<Integer> e;
    private final String f;
    private Map<String, Object> g;

    public static final class a implements xq1<f1> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            HashMap map = null;
            SentryItemType sentryItemType = null;
            String strF0 = null;
            String strF02 = null;
            String strF03 = null;
            int iNextInt = 0;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "length":
                        iNextInt = kl2Var.nextInt();
                        break;
                    case "filename":
                        strF02 = kl2Var.f0();
                        break;
                    case "attachment_type":
                        strF03 = kl2Var.f0();
                        break;
                    case "type":
                        sentryItemType = (SentryItemType) kl2Var.X(mf1Var, new SentryItemType.a());
                        break;
                    case "content_type":
                        strF0 = kl2Var.f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        kl2Var.a0(mf1Var, map, strNextName);
                        break;
                }
            }
            if (sentryItemType == null) {
                throw c("type", mf1Var);
            }
            f1 f1Var = new f1(sentryItemType, iNextInt, strF0, strF02, strF03);
            f1Var.b(map);
            kl2Var.endObject();
            return f1Var;
        }
    }

    @ApiStatus.Internal
    public f1(SentryItemType sentryItemType, int i, String str, String str2, String str3) {
        this.f22659c = (SentryItemType) tl2.c(sentryItemType, "type is required");
        this.f22657a = str;
        this.d = i;
        this.f22658b = str2;
        this.e = null;
        this.f = str3;
    }

    public int a() {
        Callable<Integer> callable = this.e;
        if (callable == null) {
            return this.d;
        }
        try {
            return callable.call().intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public void b(Map<String, Object> map) {
        this.g = map;
    }

    public SentryItemType getType() {
        return this.f22659c;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22657a != null) {
            pl2Var.f("content_type").h(this.f22657a);
        }
        if (this.f22658b != null) {
            pl2Var.f("filename").h(this.f22658b);
        }
        pl2Var.f("type").d(mf1Var, this.f22659c);
        if (this.f != null) {
            pl2Var.f("attachment_type").h(this.f);
        }
        pl2Var.f("length").a(a());
        Map<String, Object> map = this.g;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.g.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    f1(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2, String str3) {
        this.f22659c = (SentryItemType) tl2.c(sentryItemType, "type is required");
        this.f22657a = str;
        this.d = -1;
        this.f22658b = str2;
        this.e = callable;
        this.f = str3;
    }

    f1(SentryItemType sentryItemType, Callable<Integer> callable, String str, String str2) {
        this(sentryItemType, callable, str, str2, (String) null);
    }
}
