package freemarker.core;

import defpackage.iq3;
import defpackage.rd3;
import freemarker.template.Template;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ParseException extends IOException implements h5 {
    private static volatile Boolean jbossToolsMode;
    public int columnNumber;
    public Token currentToken;
    private String description;
    public int endColumnNumber;
    public int endLineNumber;
    protected String eol;
    public int[][] expectedTokenSequences;
    public int lineNumber;
    private String message;
    private boolean messageAndDescriptionRendered;

    @Deprecated
    protected boolean specialConstructor;
    private String templateName;
    public String[] tokenImage;

    public ParseException(Token token, int[][] iArr, String[] strArr) {
        super("");
        this.eol = rd3.c("line.separator", "\n");
        this.currentToken = token;
        this.specialConstructor = true;
        this.expectedTokenSequences = iArr;
        this.tokenImage = strArr;
        Token token2 = token.next;
        this.lineNumber = token2.beginLine;
        this.columnNumber = token2.beginColumn;
        this.endLineNumber = token2.endLine;
        this.endColumnNumber = token2.endColumn;
    }

    private String concatWithOrs(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() != 0) {
                sb.append(" or ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private String getCustomTokenErrorDescription() {
        Token token = this.currentToken.next;
        int i = token.kind;
        if (i != 0) {
            if (i == 54) {
                return "Unexpected directive, \"#else\". Check if you have a valid #if-#elseif-#else or #list-#else structure.";
            }
            if (i != 36 && i != 9) {
                return null;
            }
            return "Unexpected directive, " + iq3.F(token) + ". Check if you have a valid #if-#elseif-#else structure.";
        }
        HashSet hashSet = new HashSet();
        int i2 = 0;
        while (true) {
            int[][] iArr = this.expectedTokenSequences;
            if (i2 >= iArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected end of file reached.");
                sb.append(hashSet.size() == 0 ? "" : " You have an unclosed " + concatWithOrs(hashSet) + ".");
                return sb.toString();
            }
            for (int i3 : iArr[i2]) {
                if (i3 == 36) {
                    hashSet.add("#if");
                } else if (i3 == 37) {
                    hashSet.add("#list");
                } else if (i3 == 71) {
                    hashSet.add("#escape");
                } else if (i3 == 73) {
                    hashSet.add("#noescape");
                } else if (i3 == 75) {
                    hashSet.add("@...");
                } else if (i3 == 134) {
                    hashSet.add("\"[\"");
                } else if (i3 == 136) {
                    hashSet.add("\"(\"");
                } else if (i3 != 138) {
                    switch (i3) {
                        case 41:
                            hashSet.add("#attempt");
                            break;
                        case 42:
                            hashSet.add("#foreach");
                            break;
                        case 43:
                            hashSet.add("#local");
                            break;
                        case 44:
                            hashSet.add("#global");
                            break;
                        case 45:
                            hashSet.add("#assign");
                            break;
                        case 47:
                            hashSet.add("#macro");
                        case 46:
                            hashSet.add("#function");
                            break;
                        default:
                            switch (i3) {
                                case 51:
                                    hashSet.add("#compress");
                                    break;
                                case 52:
                                    hashSet.add("#transform");
                                    break;
                                case 53:
                                    hashSet.add("#switch");
                                    break;
                            }
                            break;
                    }
                } else {
                    hashSet.add("\"{\"");
                }
            }
            i2++;
        }
    }

    private String getDescription() {
        String str;
        synchronized (this) {
            if (this.messageAndDescriptionRendered) {
                return this.description;
            }
            renderMessageAndDescription();
            synchronized (this) {
                str = this.description;
            }
            return str;
        }
    }

    private String getOrRenderDescription() {
        synchronized (this) {
            String str = this.description;
            if (str != null) {
                return str;
            }
            if (this.currentToken == null) {
                return null;
            }
            String customTokenErrorDescription = getCustomTokenErrorDescription();
            if (customTokenErrorDescription != null) {
                return customTokenErrorDescription;
            }
            StringBuilder sb = new StringBuilder();
            int length = 0;
            for (int i = 0; i < this.expectedTokenSequences.length; i++) {
                if (i != 0) {
                    sb.append(this.eol);
                }
                sb.append("    ");
                int[] iArr = this.expectedTokenSequences[i];
                if (length < iArr.length) {
                    length = iArr.length;
                }
                for (int i2 = 0; i2 < this.expectedTokenSequences[i].length; i2++) {
                    if (i2 != 0) {
                        sb.append(' ');
                    }
                    sb.append(this.tokenImage[this.expectedTokenSequences[i][i2]]);
                }
            }
            String str2 = "Encountered \"";
            Token token = this.currentToken.next;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                if (i3 != 0) {
                    str2 = str2 + " ";
                }
                if (token.kind == 0) {
                    str2 = str2 + this.tokenImage[0];
                    break;
                }
                str2 = str2 + add_escapes(token.image);
                token = token.next;
                i3++;
            }
            String str3 = str2 + "\", but ";
            return (this.expectedTokenSequences.length == 1 ? str3 + "was expecting:" + this.eol : str3 + "was expecting one of:" + this.eol) + ((Object) sb);
        }
    }

    private boolean isInJBossToolsMode() {
        if (jbossToolsMode == null) {
            try {
                jbossToolsMode = Boolean.valueOf(ParseException.class.getClassLoader().toString().indexOf("[org.jboss.ide.eclipse.freemarker:") != -1);
            } catch (Throwable unused) {
                jbossToolsMode = Boolean.FALSE;
            }
        }
        return jbossToolsMode.booleanValue();
    }

    private void renderMessageAndDescription() {
        String str;
        String orRenderDescription = getOrRenderDescription();
        if (isInJBossToolsMode()) {
            str = "[col. " + this.columnNumber + "] ";
        } else {
            str = "Syntax error " + k8.g(this.templateName, this.lineNumber, this.columnNumber) + ":\n";
        }
        String str2 = str + orRenderDescription;
        String strSubstring = str2.substring(str.length());
        synchronized (this) {
            this.message = str2;
            this.description = strSubstring;
            this.messageAndDescriptionRendered = true;
        }
    }

    protected String add_escapes(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != 0) {
                if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt == '\'') {
                    sb.append("\\'");
                } else if (cCharAt == '\\') {
                    sb.append("\\\\");
                } else if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt != '\r') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            char cCharAt2 = str.charAt(i);
                            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                                String str2 = "0000" + Integer.toString(cCharAt2, 16);
                                sb.append("\\u" + str2.substring(str2.length() - 4, str2.length()));
                            } else {
                                sb.append(cCharAt2);
                            }
                            break;
                    }
                } else {
                    sb.append("\\r");
                }
            }
        }
        return sb.toString();
    }

    public int getColumnNumber() {
        return this.columnNumber;
    }

    public String getEditorMessage() {
        return getDescription();
    }

    public int getEndColumnNumber() {
        return this.endColumnNumber;
    }

    public int getEndLineNumber() {
        return this.endLineNumber;
    }

    public int getLineNumber() {
        return this.lineNumber;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        synchronized (this) {
            if (this.messageAndDescriptionRendered) {
                return this.message;
            }
            renderMessageAndDescription();
            synchronized (this) {
                str = this.message;
            }
            return str;
        }
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public void setTemplateName(String str) {
        this.templateName = str;
        synchronized (this) {
            this.messageAndDescriptionRendered = false;
            this.message = null;
        }
    }

    @Deprecated
    protected ParseException() {
        this.eol = rd3.c("line.separator", "\n");
    }

    @Deprecated
    public ParseException(String str, int i, int i2) {
        this(str, null, i, i2, null);
    }

    public ParseException(String str, Template template, int i, int i2, int i3, int i4) {
        this(str, template, i, i2, i3, i4, (Throwable) null);
    }

    public ParseException(String str, Template template, int i, int i2, int i3, int i4, Throwable th) {
        this(str, template == null ? null : template.d2(), i, i2, i3, i4, th);
    }

    @Deprecated
    public ParseException(String str, Template template, int i, int i2) {
        this(str, template, i, i2, null);
    }

    @Deprecated
    public ParseException(String str, Template template, int i, int i2, Throwable th) {
        this(str, template == null ? null : template.d2(), i, i2, 0, 0, th);
    }

    public ParseException(String str, Template template, Token token) {
        this(str, template, token, (Throwable) null);
    }

    public ParseException(String str, Template template, Token token, Throwable th) {
        this(str, template == null ? null : template.d2(), token.beginLine, token.beginColumn, token.endLine, token.endColumn, th);
    }

    public ParseException(String str, z7 z7Var) {
        this(str, z7Var, (Throwable) null);
    }

    public ParseException(String str, z7 z7Var, Throwable th) {
        this(str, z7Var.y() == null ? null : z7Var.y().d2(), z7Var.f21203c, z7Var.f21202b, z7Var.e, z7Var.d, th);
    }

    private ParseException(String str, String str2, int i, int i2, int i3, int i4, Throwable th) {
        super(str);
        this.eol = rd3.c("line.separator", "\n");
        try {
            initCause(th);
        } catch (Exception unused) {
        }
        this.description = str;
        this.templateName = str2;
        this.lineNumber = i;
        this.columnNumber = i2;
        this.endLineNumber = i3;
        this.endColumnNumber = i4;
    }
}
