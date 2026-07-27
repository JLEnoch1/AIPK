package freemarker.template;

import defpackage.iq3;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class MalformedTemplateNameException extends IOException {
    private final String malformednessDescription;
    private final String templateName;

    public MalformedTemplateNameException(String str, String str2) {
        super("Malformed template name, " + iq3.G(str) + ": " + str2);
        this.templateName = str;
        this.malformednessDescription = str2;
    }

    public String getMalformednessDescription() {
        return this.malformednessDescription;
    }

    public String getTemplateName() {
        return this.templateName;
    }
}
