package ym5;

import java.io.PrintStream;

/* loaded from: classes8.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final String f437889a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f437890b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f437891c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f437892d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f437893e;

    static {
        String strSubstring;
        d("awt.toolkit");
        d("file.encoding");
        d("file.separator");
        d("java.awt.fonts");
        d("java.awt.graphicsenv");
        d("java.awt.headless");
        d("java.awt.printerjob");
        d("java.class.path");
        d("java.class.version");
        d("java.compiler");
        d("java.endorsed.dirs");
        d("java.ext.dirs");
        d("java.home");
        d("java.io.tmpdir");
        d("java.library.path");
        d("java.runtime.name");
        d("java.runtime.version");
        d("java.specification.name");
        d("java.specification.vendor");
        d("java.specification.version");
        d("java.util.prefs.PreferencesFactory");
        d("java.vendor");
        d("java.vendor.url");
        String strD = d("java.version");
        f437889a = strD;
        d("java.vm.info");
        d("java.vm.name");
        d("java.vm.specification.name");
        d("java.vm.specification.vendor");
        d("java.vm.specification.version");
        d("java.vm.vendor");
        d("java.vm.version");
        f437890b = d("line.separator");
        d("os.arch");
        f437891c = d("os.name");
        f437892d = d("os.version");
        d("path.separator");
        d(d("user.country") == null ? "user.region" : "user.country");
        d("user.dir");
        d("user.home");
        d("user.language");
        d("user.name");
        d("user.timezone");
        if (strD != null) {
            for (int i16 = 0; i16 < strD.length(); i16++) {
                char cCharAt = strD.charAt(i16);
                if (cCharAt >= '0' && cCharAt <= '9') {
                    strSubstring = strD.substring(i16);
                    break;
                }
            }
            strSubstring = null;
        } else {
            strSubstring = null;
        }
        f437893e = strSubstring;
        int[] iArrE = e(f437889a, 3);
        if (iArrE.length != 0) {
            if (iArrE.length == 1) {
                int i17 = iArrE[0];
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(iArrE[0]);
                stringBuffer.append('.');
                for (int i18 = 1; i18 < iArrE.length; i18++) {
                    stringBuffer.append(iArrE[i18]);
                }
                try {
                    Float.parseFloat(stringBuffer.toString());
                } catch (Exception unused) {
                }
            }
        }
        int[] iArrE2 = e(f437889a, 3);
        int length = iArrE2.length;
        if (length >= 1) {
            int i19 = iArrE2[0];
        }
        if (length >= 2) {
            int i26 = iArrE2[1];
        }
        if (length >= 3) {
            int i27 = iArrE2[2];
        }
        a("1.1");
        a("1.2");
        a("1.3");
        a("1.4");
        a("1.5");
        a("1.6");
        a("1.7");
        c("AIX");
        c("HP-UX");
        c("Irix");
        if (!c("Linux")) {
            c("LINUX");
        }
        c("Mac");
        c("Mac OS X");
        c("OS/2");
        c("Solaris");
        c("SunOS");
        c("Windows");
        b("Windows", "5.0");
        b("Windows 9", "4.0");
        b("Windows 9", "4.1");
        b("Windows", "4.9");
        c("Windows NT");
        b("Windows", "5.1");
        b("Windows", "6.0");
        b("Windows", "6.1");
    }

    public static boolean a(String str) {
        String str2 = f437893e;
        if (str2 == null) {
            return false;
        }
        return str2.startsWith(str);
    }

    public static boolean b(String str, String str2) {
        String str3;
        String str4 = f437891c;
        return str4 != null && (str3 = f437892d) != null && str4.startsWith(str) && str3.startsWith(str2);
    }

    public static boolean c(String str) {
        String str2 = f437891c;
        if (str2 == null) {
            return false;
        }
        return str2.startsWith(str);
    }

    public static String d(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer("Caught a SecurityException reading the system property '");
            stringBuffer.append(str);
            stringBuffer.append("'; the SystemUtils property value will default to null.");
            printStream.println(stringBuffer.toString());
            return null;
        }
    }

    public static int[] e(String str, int i16) {
        if (str == null) {
            return a.f437862c;
        }
        String[] strArrQ = l.q(str, "._- ");
        int iMin = Math.min(i16, strArrQ.length);
        int[] iArr = new int[iMin];
        int i17 = 0;
        for (int i18 = 0; i18 < strArrQ.length && i17 < i16; i18++) {
            String str2 = strArrQ[i18];
            if (str2.length() > 0) {
                try {
                    iArr[i17] = Integer.parseInt(str2);
                    i17++;
                } catch (Exception unused) {
                }
            }
        }
        if (iMin <= i17) {
            return iArr;
        }
        int[] iArr2 = new int[i17];
        System.arraycopy(iArr, 0, iArr2, 0, i17);
        return iArr2;
    }
}
