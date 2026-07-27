package com.bouncycastle;

import com.bouncycastle.util.Strings;
import com.cntrust.securecore.utils.PHlog;
import defpackage.ko4;

/* JADX INFO: loaded from: classes2.dex */
public class LICENSE {
    public static String licenseText;

    static {
        StringBuilder sbA = ko4.a("Copyright (c) 2000-2017 The Legion of the Bouncy Castle Inc. (http://www.bouncycastle.org) ");
        sbA.append(Strings.lineSeparator());
        sbA.append(Strings.lineSeparator());
        sbA.append("Permission is hereby granted, free of charge, to any person obtaining a copy of this software ");
        sbA.append(Strings.lineSeparator());
        sbA.append("and associated documentation files (the \"Software\"), to deal in the Software without restriction, ");
        sbA.append(Strings.lineSeparator());
        sbA.append("including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, ");
        sbA.append(Strings.lineSeparator());
        sbA.append("and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so,");
        sbA.append(Strings.lineSeparator());
        sbA.append("subject to the following conditions:");
        sbA.append(Strings.lineSeparator());
        sbA.append(Strings.lineSeparator());
        sbA.append("The above copyright notice and this permission notice shall be included in all copies or substantial");
        sbA.append(Strings.lineSeparator());
        sbA.append("portions of the Software.");
        sbA.append(Strings.lineSeparator());
        sbA.append(Strings.lineSeparator());
        sbA.append("THE SOFTWARE IS PROVIDED \"AS IS\", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,");
        sbA.append(Strings.lineSeparator());
        sbA.append("INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR");
        sbA.append(Strings.lineSeparator());
        sbA.append("PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE");
        sbA.append(Strings.lineSeparator());
        sbA.append("LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR");
        sbA.append(Strings.lineSeparator());
        sbA.append("OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER");
        sbA.append(Strings.lineSeparator());
        sbA.append("DEALINGS IN THE SOFTWARE.");
        licenseText = sbA.toString();
    }

    public static void main(String[] strArr) {
        PHlog.d(licenseText);
    }
}
