package defpackage;

import io.sentry.SentryLevel;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class e12 implements pl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, Object> f20345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayDeque<Object> f20346b;

    public e12(Map<String, Object> map) {
        this.f20345a = map;
        ArrayDeque<Object> arrayDeque = new ArrayDeque<>();
        this.f20346b = arrayDeque;
        arrayDeque.addLast(map);
    }

    private Map<String, Object> s() {
        Object objPeekLast = this.f20346b.peekLast();
        if (objPeekLast == null) {
            throw new IllegalStateException("Stack is empty.");
        }
        if (objPeekLast instanceof Map) {
            return (Map) objPeekLast;
        }
        throw new IllegalStateException("Stack element is not a Map.");
    }

    private void t(Object obj) {
        Object objPeekLast = this.f20346b.peekLast();
        if (objPeekLast instanceof List) {
            ((List) objPeekLast).add(obj);
        } else {
            if (!(objPeekLast instanceof String)) {
                throw new IllegalStateException("Invalid stack state, expected array or string on top");
            }
            s().put((String) this.f20346b.removeLast(), obj);
        }
    }

    private void u(mf1 mf1Var, Collection<?> collection) throws IOException {
        g();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            d(mf1Var, it.next());
        }
        e();
    }

    private void v(mf1 mf1Var, Date date) throws IOException {
        try {
            h(b90.g(date));
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Error when serializing Date", e);
            l();
        }
    }

    private void w(mf1 mf1Var, Map<?, ?> map) throws IOException {
        beginObject();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                f((String) obj);
                d(mf1Var, map.get(obj));
            }
        }
        endObject();
    }

    private void x(mf1 mf1Var, TimeZone timeZone) throws IOException {
        try {
            h(timeZone.getID());
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Error when serializing TimeZone", e);
            l();
        }
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public e12 d(mf1 mf1Var, Object obj) throws IOException {
        if (obj == null) {
            l();
        } else if (obj instanceof Character) {
            h(Character.toString(((Character) obj).charValue()));
        } else if (obj instanceof String) {
            h((String) obj);
        } else if (obj instanceof Boolean) {
            c(((Boolean) obj).booleanValue());
        } else if (obj instanceof Number) {
            j((Number) obj);
        } else if (obj instanceof Date) {
            v(mf1Var, (Date) obj);
        } else if (obj instanceof TimeZone) {
            x(mf1Var, (TimeZone) obj);
        } else if (obj instanceof pr1) {
            ((pr1) obj).serialize(this, mf1Var);
        } else if (obj instanceof Collection) {
            u(mf1Var, (Collection) obj);
        } else if (obj.getClass().isArray()) {
            u(mf1Var, Arrays.asList((Object[]) obj));
        } else if (obj instanceof Map) {
            w(mf1Var, (Map) obj);
        } else if (obj instanceof Locale) {
            h(obj.toString());
        } else if (obj instanceof AtomicIntegerArray) {
            u(mf1Var, rr1.a((AtomicIntegerArray) obj));
        } else if (obj instanceof AtomicBoolean) {
            c(((AtomicBoolean) obj).get());
        } else if ((obj instanceof URI) || (obj instanceof InetAddress) || (obj instanceof UUID) || (obj instanceof Currency)) {
            h(obj.toString());
        } else if (obj instanceof Calendar) {
            w(mf1Var, rr1.c((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            h(obj.toString());
        } else {
            mf1Var.c(SentryLevel.WARNING, "Failed serializing unknown object.", obj);
        }
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public e12 k(Boolean bool) throws IOException {
        t(bool);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public e12 j(Number number) throws IOException {
        t(number);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public e12 h(String str) throws IOException {
        t(str);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public e12 c(boolean z) throws IOException {
        t(Boolean.valueOf(z));
        return this;
    }

    @Override // defpackage.pl2
    public pl2 i(String str) throws IOException {
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e12 g() throws IOException {
        this.f20346b.add(new ArrayList());
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e12 beginObject() throws IOException {
        this.f20346b.addLast(new HashMap());
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e12 e() throws IOException {
        endObject();
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e12 endObject() throws IOException {
        t(this.f20346b.removeLast());
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e12 f(String str) throws IOException {
        this.f20346b.add(str);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e12 l() throws IOException {
        t(null);
        return this;
    }

    @Override // defpackage.pl2
    public void setLenient(boolean z) {
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public e12 b(double d) throws IOException {
        t(Double.valueOf(d));
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public e12 a(long j) throws IOException {
        t(Long.valueOf(j));
        return this;
    }
}
