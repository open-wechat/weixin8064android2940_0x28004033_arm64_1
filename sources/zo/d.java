package zo;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes9.dex */
public abstract class d extends com.tencent.mm.modelbase.i implements sp2.j {

    /* renamed from: m */
    public final al2 f446419m;

    /* renamed from: n */
    public final oh5.g f446420n;

    public d(al2 al2Var) {
        this.f446419m = al2Var;
        this.f446420n = oh5.h.a(new c(this));
    }

    @Override // sp2.j
    public JSONObject C() {
        return null;
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public final void v(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
        oh5.g gVar = this.f446420n;
        sp2.i iVar = (sp2.i) ((oh5.n) gVar).getValue();
        iVar.f357900e = iVar.f357899d.a();
        p(i16, i17, str, resp, n1Var);
        sp2.i iVar2 = (sp2.i) ((oh5.n) gVar).getValue();
        iVar2.f357901f = iVar2.f357899d.a();
        ((sp2.i) ((oh5.n) gVar).getValue()).a(i16, i17, str, this.f66557f);
        xp2.d dVar = xp2.d.f425846a;
        dVar.g(i16, i17, str);
        dVar.i(i16, i17, str);
        dVar.e(i16, i17, str);
        qp2.m.b(qp2.m.f338759a, i17, str, 0, 4, null);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        m2.j("Finder.FinderBaseCgi", "[dispatchCgi] " + this.f66557f.f66622c, null);
        ((sp2.i) ((oh5.n) this.f446420n).getValue()).c(this.f66557f);
        qp2.k.f338754a.a(this.f66557f.f66623d);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }

    public void p(int i16, int i17, String str, com.tencent.mm.protobuf.f resp, n1 n1Var) {
        kotlin.jvm.internal.o.g(resp, "resp");
    }

    @Override // sp2.j
    public sp2.f x() {
        return sp2.f.f357890d;
    }

    @Override // sp2.j
    public JSONObject y() {
        return null;
    }

    public /* synthetic */ d(al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? null : al2Var);
    }
}
