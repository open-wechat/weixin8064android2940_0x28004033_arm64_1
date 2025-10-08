package z65;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f442158d;

    /* renamed from: e, reason: collision with root package name */
    public Object f442159e;

    /* renamed from: f, reason: collision with root package name */
    public Object f442160f;

    /* renamed from: g, reason: collision with root package name */
    public Object f442161g;

    /* renamed from: h, reason: collision with root package name */
    public Object f442162h;

    /* renamed from: i, reason: collision with root package name */
    public Object f442163i;

    /* renamed from: m, reason: collision with root package name */
    public int f442164m;

    /* renamed from: n, reason: collision with root package name */
    public int f442165n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f442166o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ n0 f442167p;

    /* renamed from: q, reason: collision with root package name */
    public int f442168q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f442167p = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442166o = obj;
        this.f442168q |= Integer.MIN_VALUE;
        return this.f442167p.O3(null, this);
    }
}
