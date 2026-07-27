package io.sentry;

import defpackage.p63;
import defpackage.tl2;
import java.net.URI;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22635a;

    public d0(SentryOptions sentryOptions) {
        this.f22635a = (SentryOptions) tl2.c(sentryOptions, "options is required");
    }

    p63 a() {
        String str;
        g gVarRetrieveParsedDsn = this.f22635a.retrieveParsedDsn();
        URI uriC = gVarRetrieveParsedDsn.c();
        String string = uriC.resolve(uriC.getPath() + "/envelope/").toString();
        String strA = gVarRetrieveParsedDsn.a();
        String strB = gVarRetrieveParsedDsn.b();
        StringBuilder sb = new StringBuilder();
        sb.append("Sentry sentry_version=7,sentry_client=");
        sb.append(this.f22635a.getSentryClientName());
        sb.append(",sentry_key=");
        sb.append(strA);
        if (strB == null || strB.length() <= 0) {
            str = "";
        } else {
            str = ",sentry_secret=" + strB;
        }
        sb.append(str);
        String string2 = sb.toString();
        String sentryClientName = this.f22635a.getSentryClientName();
        HashMap map = new HashMap();
        map.put("User-Agent", sentryClientName);
        map.put("X-Sentry-Auth", string2);
        return new p63(string, map);
    }
}
