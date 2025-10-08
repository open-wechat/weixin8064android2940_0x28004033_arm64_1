package zc1;

import android.content.Context;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public abstract class o0 {
    public static String a(Context context, String str, n0 n0Var) {
        String strIdentity;
        StringBuilder sb6 = new StringBuilder("Luggage.UserAgentUtil, appendUserAgent fail, context is null, stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        boolean z17 = false;
        nh5.a.g(sb6.toString(), context != null);
        if (n0Var != null) {
            if (str == null) {
                strIdentity = n0Var.identity();
            } else {
                strIdentity = str + n0Var.identity();
            }
            str = strIdentity + n0Var.version();
        }
        String str2 = (str + " NetType/" + w4.c(a3.f181960a)) + " Language/" + k2.f(a3.f181960a);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str2);
        sb7.append(" ABI/");
        String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
        int length = strArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if ("arm64-v8a".equalsIgnoreCase(strArr[i16])) {
                z17 = true;
                break;
            }
            i16++;
        }
        sb7.append(z17 ? "arm64" : "arm32");
        String string = sb7.toString();
        m2.j("Luggage.UserAgentUtil", "appendUserAgent, uaStr = " + string, null);
        return string.replace('\n', ' ');
    }
}
