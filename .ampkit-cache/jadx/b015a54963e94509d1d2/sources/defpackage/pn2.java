package defpackage;

import androidx.webkit.ProxyConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import freemarker.core.Environment;
import freemarker.core._MiscTemplateException;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.utility.ClassUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class pn2 implements it3 {
    private final Set d;
    private final List e;
    private final Set f;

    public pn2(Set set, List list) {
        this.d = set == null ? Collections.EMPTY_SET : set;
        if (list == null) {
            this.f = Collections.EMPTY_SET;
            this.e = Collections.EMPTY_LIST;
            return;
        }
        this.f = new HashSet();
        this.e = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strSubstring = (String) it.next();
            strSubstring = strSubstring.startsWith(HXBridgeUtil.SPLIT_MARK) ? strSubstring.substring(1) : strSubstring;
            if (strSubstring.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                this.e.add(strSubstring.substring(0, strSubstring.length() - 1));
            } else {
                this.f.add(strSubstring);
            }
        }
    }

    private boolean b(String str) {
        for (int i = 0; i < this.e.size(); i++) {
            if (str.startsWith((String) this.e.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.it3
    public Class a(String str, Environment environment, Template template) throws TemplateException {
        String strC = c(template);
        if (strC != null && (this.f.contains(strC) || b(strC))) {
            return it3.f22858b.a(str, environment, template);
        }
        if (!this.d.contains(str)) {
            throw new _MiscTemplateException(environment, "Instantiating ", str, " is not allowed in the template for security reasons. (If you run into this problem when using ?new in a template, you may want to check the \"", "new_builtin_class_resolver", "\" setting in the FreeMarker configuration.)");
        }
        try {
            return ClassUtil.d(str);
        } catch (ClassNotFoundException e) {
            throw new _MiscTemplateException(e, environment);
        }
    }

    protected String c(Template template) {
        String strW1;
        if (template == null || (strW1 = template.W1()) == null) {
            return null;
        }
        String strS = strW1.indexOf(37) != -1 ? iq3.S(iq3.S(iq3.S(iq3.S(iq3.S(iq3.S(strW1, "%2e", ".", false, false), "%2E", ".", false, false), "%2f", HXBridgeUtil.SPLIT_MARK, false, false), "%2F", HXBridgeUtil.SPLIT_MARK, false, false), "%5c", "\\", false, false), "%5C", "\\", false, false) : strW1;
        int iIndexOf = strS.indexOf("..");
        if (iIndexOf != -1) {
            int i = iIndexOf - 1;
            byte bCharAt = i >= 0 ? strS.charAt(i) : (byte) -1;
            int i2 = iIndexOf + 2;
            byte bCharAt2 = i2 < strS.length() ? strS.charAt(i2) : (byte) -1;
            if ((bCharAt == -1 || bCharAt == 47 || bCharAt == 92) && (bCharAt2 == -1 || bCharAt2 == 47 || bCharAt2 == 92)) {
                return null;
            }
        }
        return strW1.startsWith(HXBridgeUtil.SPLIT_MARK) ? strW1.substring(1) : strW1;
    }
}
