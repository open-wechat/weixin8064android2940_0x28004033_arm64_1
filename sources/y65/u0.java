package y65;

/* loaded from: classes4.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1.k f432662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(z65.n0 n0Var, y1.k kVar) {
        super(1);
        this.f432661d = n0Var;
        this.f432662e = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        yo.v0 it = (yo.v0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        fs4.l.f233240a.b(7);
        fs4.k kVar = fs4.k.f233219a;
        kVar.c(56);
        kVar.c(57);
        z65.n0 n0Var = this.f432661d;
        String str = it.f438089a;
        n0Var.C3(str, it.f438090b);
        fs4.l.f233252m = 3;
        String sessionId = String.valueOf(System.currentTimeMillis());
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        fs4.l.f233251l = sessionId;
        fs4.l.f233255p = str;
        kVar.f();
        kVar.e(str);
        fs4.k.f233229k = 2;
        kVar.c(52);
        y1.j.a(this.f432662e, false, 1, null);
        return oh5.f0.f319900a;
    }
}
