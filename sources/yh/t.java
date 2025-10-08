package yh;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public abstract class t {
    public static String a() {
        String strH = com.tencent.mm.app.x.INSTANCE.h();
        if (TextUtils.isEmpty(strH)) {
            strH = com.tencent.matrix.lifecycle.owners.f0.f34153v;
        }
        return b(strH);
    }

    public static String b(String str) {
        com.tencent.mm.sdk.platformtools.g gVar;
        if (a3.m()) {
            try {
                gVar = (com.tencent.mm.sdk.platformtools.g) com.tencent.mm.sdk.platformtools.h.f182108a.call();
            } catch (Exception unused) {
                gVar = null;
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f182088b)) {
                return gVar.f182088b;
            }
        }
        return str.contains("@") ? str.substring(0, str.lastIndexOf("@")) : str;
    }
}
