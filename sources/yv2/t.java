package yv2;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class t implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ju2.k kVar;
        Bundle bundle = (Bundle) obj;
        synchronized (ju2.k.class) {
            if (ju2.k.f284314c == null) {
                ju2.k.f284314c = new ju2.k();
            }
            kVar = ju2.k.f284314c;
        }
        kVar.a(bundle.getString("url"), bundle.getString("savePath"), 0, new s(this, rVar));
    }
}
