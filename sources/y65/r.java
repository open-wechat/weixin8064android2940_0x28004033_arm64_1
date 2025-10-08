package y65;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.l f432639d;

    /* renamed from: e */
    public final /* synthetic */ z65.n0 f432640e;

    /* renamed from: f */
    public final /* synthetic */ int f432641f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.l lVar, z65.n0 n0Var, int i16) {
        super(2);
        this.f432639d = lVar;
        this.f432640e = n0Var;
        this.f432641f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432641f | 1;
        w.b(this.f432639d, this.f432640e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
