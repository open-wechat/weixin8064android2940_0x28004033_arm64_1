package zp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class q extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f446618d;

    /* renamed from: e, reason: collision with root package name */
    public Object f446619e;

    /* renamed from: f, reason: collision with root package name */
    public Object f446620f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f446621g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v0 f446622h;

    /* renamed from: i, reason: collision with root package name */
    public int f446623i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f446622h = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f446621g = obj;
        this.f446623i |= Integer.MIN_VALUE;
        return v0.e4(this.f446622h, this);
    }
}
