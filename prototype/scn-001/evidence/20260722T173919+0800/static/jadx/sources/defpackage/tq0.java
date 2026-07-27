package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class tq0 implements au3 {
    @Override // defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        StringBuilder sb = new StringBuilder();
        if (list.size() < 1) {
            throw new TemplateModelException("Need an argument to execute");
        }
        try {
            InputStream inputStream = Runtime.getRuntime().exec((String) list.get(0)).getInputStream();
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                char[] cArr = new char[1024];
                for (int i = inputStreamReader.read(cArr); i > 0; i = inputStreamReader.read(cArr)) {
                    sb.append(cArr, 0, i);
                }
                return sb.toString();
            } finally {
                inputStream.close();
            }
        } catch (IOException e) {
            throw new TemplateModelException(e.getMessage());
        }
    }
}
