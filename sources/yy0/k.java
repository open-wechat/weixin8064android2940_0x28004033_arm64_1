package yy0;

import com.tencent.mm.platformtools.SpellMap;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public abstract class k {
    public static String a(String str) throws UnsupportedEncodingException {
        if (str == null || "".equals(str.trim())) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer();
        for (char c16 : charArray) {
            String strA = SpellMap.a(c16);
            if (strA != null) {
                stringBuffer.append(strA);
            }
        }
        return stringBuffer.toString();
    }

    public static String b(String str) {
        String strA;
        if (str == null || "".equals(str.trim())) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer();
        int length = charArray.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (!Character.isSpace(charArray[i16]) && (strA = SpellMap.a(charArray[i16])) != null && strA.length() >= 1) {
                stringBuffer.append(strA.charAt(0));
            }
        }
        return stringBuffer.toString().toUpperCase();
    }
}
