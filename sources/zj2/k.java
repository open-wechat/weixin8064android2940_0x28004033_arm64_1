package zj2;

import y64.f0;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f445245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar) {
        super(1);
        this.f445245d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        o oVar = this.f445245d;
        y64.c cVar = oVar.f445256s;
        if (cVar != null) {
            f0 f0Var = (f0) cVar;
            f0Var.setDataSource(it);
            f0Var.prepareAsync();
            f0Var.setOnPreparedListener(new i(oVar));
        }
        return oh5.f0.f319900a;
    }
}
