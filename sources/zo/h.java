package zo;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.al2;
import wq4.kd;
import wq4.oh5;
import wq4.ys0;
import wq4.zs0;

/* loaded from: classes2.dex */
public final class h extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(al2 al2Var, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, long j16, float f16, float f17, int i16, int i17, int i18, String columnBuff) {
        super(al2Var);
        kotlin.jvm.internal.o.g(columnBuff, "columnBuff");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ys0 ys0Var = new ys0();
        ys0Var.set(9, gVar);
        ys0Var.set(2, gVar2);
        ys0Var.set(3, Long.valueOf(j16));
        ys0Var.set(5, Float.valueOf(f16));
        ys0Var.set(4, Float.valueOf(f17));
        ys0Var.set(6, Integer.valueOf(i16));
        ys0Var.set(7, Integer.valueOf(i17));
        i4 i4Var = i4.f235504a;
        ys0Var.set(8, i4Var.m());
        ys0Var.set(10, Integer.valueOf(i18));
        ys0Var.set(11, columnBuff);
        ys0Var.set(1, i4Var.b(10271, al2Var));
        lVar.f66574a = ys0Var;
        zs0 zs0Var = new zs0();
        zs0Var.set(0, new kd());
        kd kdVar = (kd) zs0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zs0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercolumnflow";
        lVar.f66577d = 10271;
        k(lVar.a());
        m2.j("FinderColumnFlowCGI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }
}
