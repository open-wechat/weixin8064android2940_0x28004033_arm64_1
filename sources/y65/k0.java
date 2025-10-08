package y65;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f432597e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(z65.n0 n0Var, int i16) {
        super(2);
        this.f432596d = n0Var;
        this.f432597e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432597e | 1;
        n0.e(this.f432596d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
