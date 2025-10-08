package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.LinkedList;
import wq4.al2;
import wq4.fs0;
import wq4.gs0;
import wq4.il4;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class g extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(al2 al2Var, String finderUsername, il4 item) {
        super(al2Var);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fs0 fs0Var = new fs0();
        fs0Var.set(1, i4.f235504a.b(9468, al2Var));
        fs0Var.set(2, finderUsername);
        LinkedList list = fs0Var.getList(3);
        if (list != null) {
            list.add(item);
        }
        lVar.f66574a = fs0Var;
        gs0 gs0Var = new gs0();
        gs0Var.set(0, new kd());
        kd kdVar = (kd) gs0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = gs0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderclientnotify";
        lVar.f66577d = 9468;
        k(lVar.a());
        m2.j("FinderClientNotifyCGI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // zo.d
    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        gs0 resp = (gs0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("FinderClientNotifyCGI", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
