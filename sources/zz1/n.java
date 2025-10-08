package zz1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f448384d;

    /* renamed from: e, reason: collision with root package name */
    public Object f448385e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f448386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f448387g;

    /* renamed from: h, reason: collision with root package name */
    public int f448388h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f448387g = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f448386f = obj;
        this.f448388h |= Integer.MIN_VALUE;
        return this.f448387g.N3(null, this);
    }
}
