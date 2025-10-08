package y65;

import java.util.List;

/* loaded from: classes4.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(z65.n0 n0Var) {
        super(1);
        this.f432642d = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        fs4.l.f233240a.b(7);
        fs4.k kVar = fs4.k.f233219a;
        kVar.c(56);
        kVar.c(57);
        List list = z65.n0.E;
        this.f432642d.C3(it, null);
        fs4.l.f233252m = 2;
        String sessionId = String.valueOf(System.currentTimeMillis());
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        fs4.l.f233251l = sessionId;
        fs4.l.f233263x = it;
        kVar.f();
        fs4.k.f233229k = 1;
        kVar.e(it);
        kVar.c(52);
        return oh5.f0.f319900a;
    }
}
