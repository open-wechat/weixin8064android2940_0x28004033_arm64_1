package zj1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes3.dex */
public abstract class l {
    public static final String a(String str) {
        o.g(str, "<this>");
        return !i0.l(str, "@bizfansmsg", false) ? str.concat("@bizfansmsg") : str;
    }

    public static final String b(String str) {
        if (!(str == null || str.length() == 0)) {
            return str;
        }
        String strJ = a3.j(R.string.f46724n45);
        o.f(strJ, "getString(...)");
        return strJ;
    }
}
