package yh;

import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.matrix.hook.junwind.JUnwindJni;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class j {
    public static String a(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        String[] strArrSplit = str.split("\n");
        for (int i16 = 0; i16 < strArrSplit.length && i16 < 30; i16++) {
            sb6.append(sb6.length() == 0 ? "" : z16 ? ";" : "\n");
            sb6.append(strArrSplit[i16]);
        }
        return sb6.toString();
    }

    public static f4.d b(int i16, boolean z16) {
        String strC;
        String str;
        int i17;
        String strA;
        String strD;
        strC = "";
        try {
        } catch (Throwable th6) {
            str = "unwind_err: " + th6.getMessage();
        }
        if (i16 == Process.myPid()) {
            str = "unwind_err: skip ui thread";
            if (nl.k.f312564o.h() && ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) {
                StringBuilder sb6 = new StringBuilder("UI");
                for (StackTraceElement stackTraceElement : Looper.getMainLooper().getThread().getStackTrace()) {
                    sb6.append("\nat ");
                    sb6.append(stackTraceElement);
                }
                String string = sb6.toString();
                strA = a(string, z16);
                strD = c(string, z16);
                strC = strD;
            }
            return new f4.d(str, strC);
        }
        if (!JUnwindJni.e(false, 1, null)) {
            str = "unwind_err: init fail";
            return new f4.d(str, strC);
        }
        strA = "unwind_err: collect fail";
        wg.u uVarE = nh.d.e();
        if (uVarE != null) {
            String strA2 = uVarE.f391888h.f423264d.A.a(i16);
            if (!TextUtils.isEmpty(strA2)) {
                strA = a(strA2, z16);
                strC = nh.c.e(strA2) ? c(strA2, z16) : "";
                if (nh.c.f(strA2)) {
                    strD = d(strA2, z16);
                    strC = strD;
                }
            }
        }
        str = strA;
        return new f4.d(str, strC);
    }

    public static String c(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str2 : str.split("\n")) {
            String strTrim = str2.trim();
            if (!strTrim.startsWith("com.tencent.wxperf.thread.ThreadInspect") && !strTrim.startsWith("at com.tencent.wxperf.thread.ThreadInspect")) {
                sb6.append(sb6.length() == 0 ? "" : z16 ? ";" : "\n");
                sb6.append(strTrim);
            }
        }
        return sb6.toString();
    }

    public static String d(String str, boolean z16) {
        boolean z17;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        List listAsList = Arrays.asList("tencent", "hilive");
        int i16 = 0;
        for (String str2 : str.split("\n")) {
            if (i16 >= 10) {
                break;
            }
            Iterator it = listAsList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z17 = false;
                    break;
                }
                if (str2.contains((String) it.next())) {
                    z17 = true;
                    break;
                }
            }
            if (z17) {
                int length = str2.length();
                int iLastIndexOf = str2.contains("/lib") ? str2.lastIndexOf("/lib") + 4 : str2.contains(" (") ? str2.lastIndexOf(" (") + 2 : -1;
                if (str2.contains("+")) {
                    length = str2.lastIndexOf("+");
                }
                if (iLastIndexOf >= 0 && iLastIndexOf < length) {
                    String strTrim = str2.substring(iLastIndexOf, length).trim();
                    if (!TextUtils.isEmpty(strTrim) && (!strTrim.endsWith(".so") || !sb6.toString().endsWith(strTrim))) {
                        sb6.append(sb6.length() == 0 ? "" : z16 ? ";" : "\n");
                        sb6.append(strTrim);
                        i16++;
                    }
                }
            }
        }
        return sb6.toString();
    }
}
