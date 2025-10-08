package zt0;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.r;
import rd5.t0;
import rd5.u0;
import zk5.k0;

/* loaded from: classes4.dex */
public final class c {
    public c(i iVar) {
    }

    public final j a(o reqResp) {
        kotlin.jvm.internal.o.g(reqResp, "reqResp");
        m2.j("MicroMsg.Mvvm.FlowNetScene", "doScene, " + reqResp.f66623d + ' ' + reqResp.f66622c, null);
        k0 k0Var = new k0();
        u0 u0Var = t0.f344539d;
        ((t0) u0Var).h(new b(reqResp, k0Var), "FlowNetScene:" + reqResp.f66623d);
        return new r(k0Var);
    }
}
