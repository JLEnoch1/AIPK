package io.sentry;

import defpackage.gg1;
import defpackage.gm1;
import defpackage.if3;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.qw2;
import defpackage.sf3;
import defpackage.ze2;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPOutputStream;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class SpotlightIntegration implements gm1, SentryOptions.c, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SentryOptions f22362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private mf1 f22363b = ze2.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gg1 f22364c = v.e();

    private void g(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
        httpURLConnection.disconnect();
    }

    private HttpURLConnection h(String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setReadTimeout(1000);
        httpURLConnection.setConnectTimeout(1000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void r(if3 if3Var) {
        try {
            if (this.f22362a == null) {
                throw new IllegalArgumentException("SentryOptions are required to send envelopes.");
            }
            HttpURLConnection httpURLConnectionH = h(q());
            try {
                OutputStream outputStream = httpURLConnectionH.getOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        this.f22362a.getSerializer().a(if3Var, gZIPOutputStream);
                        gZIPOutputStream.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        this.f22363b.c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionH.getResponseCode()));
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    this.f22363b.b(SentryLevel.ERROR, "An exception occurred while submitting the envelope to the Sentry server.", th);
                    this.f22363b.c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionH.getResponseCode()));
                } catch (Throwable th2) {
                    this.f22363b.c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionH.getResponseCode()));
                    g(httpURLConnectionH);
                    throw th2;
                }
            }
            g(httpURLConnectionH);
        } catch (Exception e) {
            this.f22363b.b(SentryLevel.ERROR, "An exception occurred while creating the connection to spotlight.", e);
        }
    }

    @Override // io.sentry.SentryOptions.c
    public void b(final if3 if3Var, jd1 jd1Var) {
        try {
            this.f22364c.submit(new Runnable() { // from class: tn3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26542a.r(if3Var);
                }
            });
        } catch (RejectedExecutionException e) {
            this.f22363b.b(SentryLevel.WARNING, "Spotlight envelope submission rejected.", e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f22364c.a(0L);
        SentryOptions sentryOptions = this.f22362a;
        if (sentryOptions == null || sentryOptions.getBeforeEnvelopeCallback() != this) {
            return;
        }
        this.f22362a.setBeforeEnvelopeCallback(null);
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.f22362a = sentryOptions;
        this.f22363b = sentryOptions.getLogger();
        if (sentryOptions.getBeforeEnvelopeCallback() != null || !sentryOptions.isEnableSpotlight()) {
            this.f22363b.c(SentryLevel.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", new Object[0]);
            return;
        }
        this.f22364c = new sf3();
        sentryOptions.setBeforeEnvelopeCallback(this);
        this.f22363b.c(SentryLevel.DEBUG, "SpotlightIntegration enabled.", new Object[0]);
    }

    public String q() {
        SentryOptions sentryOptions = this.f22362a;
        return (sentryOptions == null || sentryOptions.getSpotlightConnectionUrl() == null) ? qw2.a() ? "http://10.0.2.2:8969/stream" : "http://localhost:8969/stream" : this.f22362a.getSpotlightConnectionUrl();
    }
}
