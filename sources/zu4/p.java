package zu4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import gl.v7;
import lt4.d0;
import lt4.i0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final long a(String talker, int i16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        String strYa = ((u1) ((i3) j1.s(i3.class))).Ka().ya(talker);
        kotlin.jvm.internal.o.d(strYa);
        i0 i0Var = new i0(strYa);
        lt4.a CREATETIME = v7.f253131r1;
        kotlin.jvm.internal.o.f(CREATETIME, "CREATETIME");
        d0 d0VarH = i0Var.h(CREATETIME);
        d0VarH.f300465d = v7.f253132s1.j(talker);
        d0VarH.e(CREATETIME.u());
        d0VarH.c(1, i16);
        return d0VarH.a().n(j1.u().f345459f);
    }
}
