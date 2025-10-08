package yy0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.p8;
import tq4.hg;
import tq4.ig;
import tq4.kg;
import wq4.f36;
import wq4.ft5;

/* loaded from: classes11.dex */
public abstract class i {
    public static com.tencent.mm.modelsimple.u0 a(com.tencent.mm.modelsimple.v0 v0Var) {
        ft5 ft5Var;
        LinkedList linkedList;
        Bundle bundle = new Bundle();
        bundle.putInt("kscene_type", 73);
        if (v0Var == null) {
            return null;
        }
        com.tencent.mm.network.v0 v0Var2 = v0Var.f67281e;
        kg kgVar = ((p8) v0Var2).f314421c;
        if (((ig) kgVar).f366612a.f408226e == null || (ft5Var = ((ig) kgVar).f366612a.f408226e.f394585t) == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return null;
        }
        com.tencent.mm.modelsimple.u0 u0Var = new com.tencent.mm.modelsimple.u0();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            int i16 = f36Var.f398751d;
            if (i16 == 19) {
                u0Var.f67272b = f36Var.f398752e;
            } else if (i16 == 20) {
                u0Var.f67273c = f36Var.f398752e;
            } else if (i16 == 21) {
                u0Var.f67274d = f36Var.f398752e;
            }
        }
        u0Var.f67276f = bundle;
        u0Var.f67271a = 0;
        if (x8.K0(u0Var.f67272b)) {
            return null;
        }
        u0Var.f67275e = ((hg) v0Var2.getReqObj()).f366603b.f409664d.f410534f;
        return u0Var;
    }
}
