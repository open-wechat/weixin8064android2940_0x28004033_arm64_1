package zk2;

import android.os.Bundle;
import wq4.zw1;

/* loaded from: classes.dex */
public final class o6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ us4.n f445712d;

    public o6(us4.n nVar) {
        this.f445712d = nVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        us4.n nVar = this.f445712d;
        byte[] byteArray = bundle != null ? bundle.getByteArray("FinderProductAutoScrollRespKey") : null;
        try {
            zw1 zw1Var = new zw1();
            if (byteArray == null) {
                zw1Var = null;
            } else {
                try {
                    zw1Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            nVar.a(zw1Var);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderProductAutoScrollWidget", e17, "create widget failed", new Object[0]);
            nVar.a(null);
        }
    }
}
