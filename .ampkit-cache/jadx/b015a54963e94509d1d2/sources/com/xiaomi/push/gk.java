package com.xiaomi.push;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.xiaomi.push.ga;
import com.xiaomi.push.ge;
import com.xiaomi.push.gg;
import com.xiaomi.push.service.av;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes5.dex */
public class gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static XmlPullParser f19534a;

    public static fz a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM488a = gj.a().m488a("all", "xm:chat");
        if (objM488a == null || !(objM488a instanceof com.xiaomi.push.service.f)) {
            return null;
        }
        return ((com.xiaomi.push.service.f) objM488a).b(xmlPullParser);
    }

    public static ga a(XmlPullParser xmlPullParser, fl flVar) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", RemoteMessageConst.TO);
        String attributeValue3 = xmlPullParser.getAttributeValue("", RemoteMessageConst.FROM);
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        ga.a aVarA = ga.a.a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        ga gmVar = null;
        gg ggVarM492a = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    ggVarM492a = m492a(xmlPullParser);
                } else {
                    gmVar = new ga();
                    gmVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (gmVar == null) {
            if (ga.a.f19508a == aVarA || ga.a.f19509b == aVarA) {
                gl glVar = new gl();
                glVar.k(attributeValue);
                glVar.m(attributeValue3);
                glVar.n(attributeValue2);
                glVar.a(ga.a.d);
                glVar.l(attributeValue4);
                glVar.a(new gg(gg.a.e));
                flVar.a(glVar);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
            gmVar = new gm();
        }
        gmVar.k(attributeValue);
        gmVar.m(attributeValue2);
        gmVar.l(attributeValue4);
        gmVar.n(attributeValue3);
        gmVar.a(aVarA);
        gmVar.a(ggVarM492a);
        gmVar.a(map);
        return gmVar;
    }

    public static gc a(XmlPullParser xmlPullParser) throws XmlPullParserException, fw, IOException {
        String attributeValue;
        boolean z = false;
        String strNextText = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", RemoteMessageConst.FROM);
            String attributeValue5 = xmlPullParser.getAttributeValue("", RemoteMessageConst.TO);
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            av.b bVarA = com.xiaomi.push.service.av.a().a(attributeValue2, attributeValue5);
            if (bVarA == null) {
                bVarA = com.xiaomi.push.service.av.a().a(attributeValue2, attributeValue4);
            }
            if (bVarA == null) {
                throw new fw("the channel id is wrong while receiving a encrypted message");
            }
            gc gcVarA = null;
            while (!z) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!"s".equals(xmlPullParser.getName())) {
                        throw new fw("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new fw("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || GlobalSetting.NATIVE_UNIFIED_AD.equals(attributeValue2)) {
                        gb gbVar = new gb();
                        gbVar.l(attributeValue2);
                        gbVar.b(true);
                        gbVar.n(attributeValue4);
                        gbVar.m(attributeValue5);
                        gbVar.k(attributeValue3);
                        gbVar.f(attributeValue6);
                        fz fzVar = new fz("s", null, null, null);
                        fzVar.m472a(text);
                        gbVar.a(fzVar);
                        return gbVar;
                    }
                    a(com.xiaomi.push.service.be.a(com.xiaomi.push.service.be.a(bVarA.h, attributeValue3), text));
                    f19534a.next();
                    gcVarA = a(f19534a);
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z = true;
                }
            }
            if (gcVarA != null) {
                return gcVarA;
            }
            throw new fw("error while receiving a encrypted message with wrong format");
        }
        gb gbVar2 = new gb();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        gbVar2.k(attributeValue7);
        gbVar2.m(xmlPullParser.getAttributeValue("", RemoteMessageConst.TO));
        gbVar2.n(xmlPullParser.getAttributeValue("", RemoteMessageConst.FROM));
        gbVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        gbVar2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                gbVar2.b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                gbVar2.c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                gbVar2.d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                gbVar2.e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        gbVar2.a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase(RequestConstant.TRUE));
        gbVar2.f(xmlPullParser.getAttributeValue("", "type"));
        String strB = b(xmlPullParser);
        if (strB == null || "".equals(strB.trim())) {
            gc.q();
        } else {
            gbVar2.j(strB);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    b(xmlPullParser);
                    gbVar2.g(m493a(xmlPullParser));
                } else if (name.equals(AgooConstants.MESSAGE_BODY)) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM493a = m493a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        gbVar2.h(strM493a);
                    } else {
                        gbVar2.a(strM493a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    gbVar2.a(m492a(xmlPullParser));
                } else {
                    gbVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        gbVar2.i(strNextText);
        return gbVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static ge m490a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ge.b bVarValueOf = ge.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = ge.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        ge geVar = new ge(bVarValueOf);
        geVar.m(xmlPullParser.getAttributeValue("", RemoteMessageConst.TO));
        geVar.n(xmlPullParser.getAttributeValue("", RemoteMessageConst.FROM));
        geVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        geVar.k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    geVar.a(xmlPullParser.nextText());
                } else if (name.equals(RemoteMessageConst.Notification.PRIORITY)) {
                    try {
                        geVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        geVar.a(0);
                    }
                } else if (name.equals(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW)) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        geVar.a(ge.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals("error")) {
                    geVar.a(m492a(xmlPullParser));
                } else {
                    geVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return geVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gf m491a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        gf gfVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                gfVar = new gf(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return gfVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gg m492a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String attributeValue = "-1";
        boolean z = false;
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals(MediationConstant.KEY_REASON)) {
                attributeValue2 = xmlPullParser.getAttributeValue("", MediationConstant.KEY_REASON);
            }
        }
        String str = null;
        String strNextText = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        return new gg(Integer.parseInt(attributeValue), attributeValue3 == null ? "cancel" : attributeValue3, attributeValue2, str, strNextText, arrayList);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m493a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    private static void a(byte[] bArr) throws XmlPullParserException {
        if (f19534a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                f19534a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        f19534a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
