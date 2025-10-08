package z03;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        x03.g0 g0VarGa = x03.j0.ga();
        g0VarGa.getClass();
        m2.j("MicroMsg.StaticMapMsgLogic", "clean task", null);
        g0VarGa.f419217a.clear();
        g0VarGa.f419221e.clear();
        g0VarGa.f419222f.clear();
        g0VarGa.f419219c.clear();
        g0VarGa.f419220d.clear();
        g0VarGa.f419223g.clear();
        g0VarGa.f419218b.clear();
        x03.j0.ma().c(g0VarGa);
        x03.j0.ma().c(g0VarGa);
        return false;
    }
}
