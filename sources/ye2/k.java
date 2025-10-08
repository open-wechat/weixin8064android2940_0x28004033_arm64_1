package ye2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f435156d;

    /* renamed from: e, reason: collision with root package name */
    public Object f435157e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f435158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f435159g;

    /* renamed from: h, reason: collision with root package name */
    public int f435160h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f435159g = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435158f = obj;
        this.f435160h |= Integer.MIN_VALUE;
        return p0.c(this.f435159g, this);
    }
}
