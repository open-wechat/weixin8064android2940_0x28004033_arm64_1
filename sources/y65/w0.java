package y65;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f432671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f432672f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(z65.n0 n0Var, di5.a aVar, int i16) {
        super(2);
        this.f432670d = n0Var;
        this.f432671e = aVar;
        this.f432672f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f432672f | 1;
        i1.b(this.f432670d, this.f432671e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
