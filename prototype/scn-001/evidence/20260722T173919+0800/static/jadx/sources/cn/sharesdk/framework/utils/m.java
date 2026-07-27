package cn.sharesdk.framework.utils;

import android.text.TextUtils;
import android.util.Xml;
import java.util.HashMap;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes.dex */
public class m {

    private static class a extends DefaultHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap<String, Object> f2899a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HashMap<String, Object> f2900b;

        public HashMap<String, Object> a() {
            return this.f2899a;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            HashMap<String, Object> map;
            String strTrim = String.valueOf(cArr, i, i2).trim();
            if (TextUtils.isEmpty(strTrim) || (map = this.f2900b) == null) {
                return;
            }
            map.put("value", strTrim);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            this.f2900b = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            if (this.f2900b != null) {
                HashMap<String, Object> map = new HashMap<>();
                this.f2900b.put(str2, map);
                this.f2900b = map;
            } else {
                HashMap<String, Object> map2 = new HashMap<>();
                this.f2900b = map2;
                this.f2899a.put(str2, map2);
            }
            int length = attributes.getLength();
            for (int i = 0; i < length; i++) {
                this.f2900b.put(attributes.getLocalName(i), attributes.getValue(i));
            }
        }
    }

    public HashMap<String, Object> a(String str) throws Throwable {
        a aVar = new a();
        Xml.parse(str, aVar);
        return aVar.a();
    }
}
