package z83;

import bv4.n0;
import com.tencent.mm.plugin.multitask.j1;
import com.tencent.mm.plugin.multitask.k0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import ol1.x;
import wq4.b4;
import wq4.gp;
import wq4.o3;
import wq4.oh5;

/* loaded from: classes9.dex */
public final class e implements x {
    @Override // ol1.x
    public void Ig(LinkedList linkedList, boolean z16) {
        oh5 oh5Var;
        try {
            LinkedList linkedList2 = new LinkedList();
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    gp gpVar = (gp) it.next();
                    if (gpVar.f400131e == 1) {
                        o3 o3Var = new o3();
                        o3Var.parseFrom(gpVar.f400132f.f181696a);
                        linkedList2.add(o3Var);
                    }
                }
            }
            m2.j("MultiTaskMsgSyncHandler", "[onReceive] msgList.size = " + linkedList2.size(), null);
            Iterator it5 = linkedList2.iterator();
            boolean z17 = false;
            while (it5.hasNext()) {
                b4 b4Var = ((o3) it5.next()).f406211d;
                if (b4Var.f395286g == 10002) {
                    Map mapC = da.c((b4Var == null || (oh5Var = b4Var.f395287h) == null) ? null : oh5Var.f406577d, "sysmsg", null);
                    String str = (String) mapC.get(".sysmsg.$type");
                    if (o.b("starcmd", str) && o.b("sync", (String) mapC.get(".sysmsg.cmd"))) {
                        z17 = true;
                    }
                    m2.j("MultiTaskMsgSyncHandler", "processMsg: type\uff1a%s", str);
                }
            }
            if (z17) {
                int i16 = l0.B0;
                k0 k0Var = ((p1) ((l0) n0.c(l0.class))).da() ? (k0) n0.c(k0.class) : null;
                ft4.f fVarDa = k0Var != null ? ((j1) k0Var).da() : null;
                if (fVarDa != null) {
                    fVarDa.v(new a93.f());
                }
                m2.j("MultiTaskMsgSyncHandler", "doSync", null);
            }
        } catch (Exception e16) {
            m2.n("MultiTaskMsgSyncHandler", e16, "", new Object[0]);
        }
    }
}
