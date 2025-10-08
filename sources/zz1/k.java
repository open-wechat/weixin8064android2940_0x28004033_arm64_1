package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f448357d;

    /* renamed from: e, reason: collision with root package name */
    public Object f448358e;

    /* renamed from: f, reason: collision with root package name */
    public long f448359f;

    /* renamed from: g, reason: collision with root package name */
    public int f448360g;

    /* renamed from: h, reason: collision with root package name */
    public int f448361h;

    /* renamed from: i, reason: collision with root package name */
    public int f448362i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f448363m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a0 f448364n;

    /* renamed from: o, reason: collision with root package name */
    public int f448365o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448364n = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448363m = obj;
        this.f448365o |= Integer.MIN_VALUE;
        return this.f448364n.K3(this);
    }
}
