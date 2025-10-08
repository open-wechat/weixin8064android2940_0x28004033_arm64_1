package ym5;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;

/* loaded from: classes6.dex */
public abstract class k {
    static {
        String.valueOf('\"');
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            b(stringWriter, str, true, true);
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new n(e16);
        }
    }

    public static void b(Writer writer, String str, boolean z16, boolean z17) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (str == null) {
            return;
        }
        int length = str.length();
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            if (cCharAt > '\u0fff') {
                StringBuffer stringBuffer = new StringBuffer("\\u");
                stringBuffer.append(d(cCharAt));
                writer.write(stringBuffer.toString());
            } else if (cCharAt > '\u00ff') {
                StringBuffer stringBuffer2 = new StringBuffer("\\u0");
                stringBuffer2.append(d(cCharAt));
                writer.write(stringBuffer2.toString());
            } else if (cCharAt > '\u007f') {
                StringBuffer stringBuffer3 = new StringBuffer("\\u00");
                stringBuffer3.append(d(cCharAt));
                writer.write(stringBuffer3.toString());
            } else if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        writer.write(92);
                        writer.write(98);
                        break;
                    case '\t':
                        writer.write(92);
                        writer.write(116);
                        break;
                    case '\n':
                        writer.write(92);
                        writer.write(110);
                        break;
                    case 11:
                    default:
                        if (cCharAt > 15) {
                            StringBuffer stringBuffer4 = new StringBuffer("\\u00");
                            stringBuffer4.append(d(cCharAt));
                            writer.write(stringBuffer4.toString());
                            break;
                        } else {
                            StringBuffer stringBuffer5 = new StringBuffer("\\u000");
                            stringBuffer5.append(d(cCharAt));
                            writer.write(stringBuffer5.toString());
                            break;
                        }
                    case '\f':
                        writer.write(92);
                        writer.write(102);
                        break;
                    case '\r':
                        writer.write(92);
                        writer.write(114);
                        break;
                }
            } else if (cCharAt == '\"') {
                writer.write(92);
                writer.write(34);
            } else if (cCharAt == '\'') {
                if (z16) {
                    writer.write(92);
                }
                writer.write(39);
            } else if (cCharAt == '/') {
                if (z17) {
                    writer.write(92);
                }
                writer.write(47);
            } else if (cCharAt != '\\') {
                writer.write(cCharAt);
            } else {
                writer.write(92);
                writer.write(92);
            }
        }
    }

    public static String c(String str) throws IOException {
        if (str == null) {
            return null;
        }
        f fVar = f.f437881e;
        fVar.getClass();
        StringWriter stringWriter = new StringWriter((int) (str.length() + (str.length() * 0.1d)));
        try {
            int length = str.length();
            for (int i16 = 0; i16 < length; i16++) {
                char cCharAt = str.charAt(i16);
                String strA = ((d) fVar.f437882a).a(cCharAt);
                if (strA != null) {
                    stringWriter.write(38);
                    stringWriter.write(strA);
                    stringWriter.write(59);
                } else if (cCharAt > '\u007f') {
                    stringWriter.write("&#");
                    stringWriter.write(Integer.toString(cCharAt, 10));
                    stringWriter.write(59);
                } else {
                    stringWriter.write(cCharAt);
                }
            }
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new n(e16);
        }
    }

    public static String d(char c16) {
        return Integer.toHexString(c16).toUpperCase(Locale.ENGLISH);
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length());
            f(stringWriter, str);
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new n(e16);
        }
    }

    public static void f(Writer writer, String str) throws IOException {
        if (writer == null) {
            throw new IllegalArgumentException("The Writer must not be null");
        }
        if (str == null) {
            return;
        }
        int length = str.length();
        bn5.a aVar = new bn5.a(4);
        boolean z16 = false;
        boolean z17 = false;
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            if (z17) {
                aVar.a(cCharAt);
                if (aVar.f17157e == 4) {
                    try {
                        writer.write((char) Integer.parseInt(aVar.toString(), 16));
                        int i17 = aVar.f17157e;
                        if (i17 > 0) {
                            aVar.f17157e = 0;
                        } else if (i17 < 0) {
                            aVar.d(0);
                            aVar.f17157e = 0;
                            for (int i18 = aVar.f17157e; i18 < 0; i18++) {
                                aVar.f17156d[i18] = 0;
                            }
                        }
                        z16 = false;
                        z17 = false;
                    } catch (NumberFormatException e16) {
                        StringBuffer stringBuffer = new StringBuffer("Unable to parse unicode value: ");
                        stringBuffer.append(aVar);
                        throw new an5.d(stringBuffer.toString(), e16);
                    }
                } else {
                    continue;
                }
            } else if (z16) {
                if (cCharAt == '\"') {
                    writer.write(34);
                } else if (cCharAt == '\'') {
                    writer.write(39);
                } else if (cCharAt == '\\') {
                    writer.write(92);
                } else if (cCharAt == 'b') {
                    writer.write(8);
                } else if (cCharAt == 'f') {
                    writer.write(12);
                } else if (cCharAt == 'n') {
                    writer.write(10);
                } else if (cCharAt == 'r') {
                    writer.write(13);
                } else if (cCharAt == 't') {
                    writer.write(9);
                } else if (cCharAt != 'u') {
                    writer.write(cCharAt);
                } else {
                    z16 = false;
                    z17 = true;
                }
                z16 = false;
            } else if (cCharAt == '\\') {
                z16 = true;
            } else {
                writer.write(cCharAt);
            }
        }
        if (z16) {
            writer.write(92);
        }
    }

    public static String g(String str) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        f fVar = f.f437881e;
        fVar.getClass();
        int iIndexOf = str.indexOf(38);
        if (iIndexOf < 0) {
            return str;
        }
        StringWriter stringWriter = new StringWriter((int) (str.length() + (str.length() * 0.1d)));
        try {
            fVar.b(stringWriter, str, iIndexOf);
            return stringWriter.toString();
        } catch (IOException e16) {
            throw new n(e16);
        }
    }
}
