package z65;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f442100d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(n0 n0Var) {
        super(0);
        this.f442100d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.ImageQueryViewModel", "applyPersonReq on completion to ui thread update: " + Thread.currentThread().getName(), null);
        yo.b bVar = yo.b.f437939e;
        n0 n0Var = this.f442100d;
        n0Var.A = bVar;
        n0Var.f442184f.setValue(o0.f442206f);
        int size = n0Var.f442192q.size();
        p0 p0Var = (p0) n0Var.f442190o.getValue();
        int size2 = kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON") ? n0Var.f442193r.size() : 0;
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchIfDone >> " + size + ", " + yo.o.f438023a + ", " + size2, null);
        if (!yo.o.f438023a) {
            fs4.k.f233226h = size;
            fs4.k kVar = fs4.k.f233219a;
            kVar.d(size2);
            kVar.c(size > 0 ? 56 : 57);
        }
        return oh5.f0.f319900a;
    }
}
