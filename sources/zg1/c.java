package zg1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.wechat.aff.affroam.g;
import com.tencent.wechat.aff.affroam.u;
import ih1.d;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final c f444641a = new c();

    public final String a(g gVar) {
        String string;
        o.g(gVar, "<this>");
        String str = gVar.f202442f;
        o.f(str, "getPackageName(...)");
        if (!i0.w(str, "WXGBACKUPPACKAGEPREFIX_", false)) {
            String str2 = gVar.f202442f;
            o.d(str2);
            return str2;
        }
        ih1.c cVar = d.f270020i;
        u uVar = gVar.f202443g;
        o.f(uVar, "getTargetDevice(...)");
        d dVarA = cVar.a(uVar);
        String str3 = gVar.f202442f;
        o.f(str3, "getPackageName(...)");
        int length = str3.length() - 1;
        if (length >= 0) {
            while (true) {
                int i16 = length - 1;
                if (str3.charAt(length) == ' ') {
                    break;
                }
                if (i16 < 0) {
                    break;
                }
                length = i16;
            }
            length = -1;
        } else {
            length = -1;
        }
        if (length == -1) {
            string = a3.f181964e.getString(R.string.o50, dVarA.b());
        } else {
            String str4 = gVar.f202442f;
            o.f(str4, "getPackageName(...)");
            String strSubstring = str4.substring(length + 1);
            o.f(strSubstring, "substring(...)");
            string = a3.f181964e.getString(R.string.o51, dVarA.b(), strSubstring);
        }
        o.d(string);
        return string;
    }
}
