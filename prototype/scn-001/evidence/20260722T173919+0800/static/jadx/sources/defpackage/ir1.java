package defpackage;

import io.sentry.SentryLevel;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ir1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final or1 f22841a;

    public ir1(int i) {
        this.f22841a = new or1(i);
    }

    private void b(pl2 pl2Var, mf1 mf1Var, Collection<?> collection) throws IOException {
        pl2Var.g();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            a(pl2Var, mf1Var, it.next());
        }
        pl2Var.e();
    }

    private void c(pl2 pl2Var, mf1 mf1Var, Date date) throws IOException {
        try {
            pl2Var.h(b90.g(date));
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Error when serializing Date", e);
            pl2Var.l();
        }
    }

    private void d(pl2 pl2Var, mf1 mf1Var, Map<?, ?> map) throws IOException {
        pl2Var.beginObject();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                pl2Var.f((String) obj);
                a(pl2Var, mf1Var, map.get(obj));
            }
        }
        pl2Var.endObject();
    }

    private void e(pl2 pl2Var, mf1 mf1Var, TimeZone timeZone) throws IOException {
        try {
            pl2Var.h(timeZone.getID());
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Error when serializing TimeZone", e);
            pl2Var.l();
        }
    }

    public void a(pl2 pl2Var, mf1 mf1Var, Object obj) throws IOException {
        if (obj == null) {
            pl2Var.l();
            return;
        }
        if (obj instanceof Character) {
            pl2Var.h(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            pl2Var.h((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            pl2Var.c(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            pl2Var.j((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            c(pl2Var, mf1Var, (Date) obj);
            return;
        }
        if (obj instanceof TimeZone) {
            e(pl2Var, mf1Var, (TimeZone) obj);
            return;
        }
        if (obj instanceof pr1) {
            ((pr1) obj).serialize(pl2Var, mf1Var);
            return;
        }
        if (obj instanceof Collection) {
            b(pl2Var, mf1Var, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            b(pl2Var, mf1Var, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            d(pl2Var, mf1Var, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            pl2Var.h(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            b(pl2Var, mf1Var, rr1.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            pl2Var.c(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            pl2Var.h(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            pl2Var.h(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            pl2Var.h(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            pl2Var.h(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            d(pl2Var, mf1Var, rr1.c((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            pl2Var.h(obj.toString());
            return;
        }
        try {
            a(pl2Var, mf1Var, this.f22841a.d(obj, mf1Var));
        } catch (Exception e) {
            mf1Var.b(SentryLevel.ERROR, "Failed serializing unknown object.", e);
            pl2Var.h("[OBJECT]");
        }
    }
}
