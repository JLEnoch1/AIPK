package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes5.dex */
public class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XmlPullParser f19476a;

    ff() {
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f19476a = xmlPullParserNewPullParser;
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    gc a(byte[] bArr, fl flVar) throws XmlPullParserException, fw, IOException {
        String name;
        String str;
        this.f19476a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f19476a.next();
        int eventType = this.f19476a.getEventType();
        String name2 = this.f19476a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name2.equals("message")) {
            return gk.a(this.f19476a);
        }
        if (name2.equals("iq")) {
            return gk.a(this.f19476a, flVar);
        }
        if (name2.equals("presence")) {
            return gk.m490a(this.f19476a);
        }
        if (this.f19476a.getName().equals("stream")) {
            return null;
        }
        if (this.f19476a.getName().equals("error")) {
            throw new fw(gk.m491a(this.f19476a));
        }
        if (this.f19476a.getName().equals("warning")) {
            this.f19476a.next();
            name = this.f19476a.getName();
            str = "multi-login";
        } else {
            name = this.f19476a.getName();
            str = "bind";
        }
        name.equals(str);
        return null;
    }
}
