package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f437954d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437955e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f437956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f437957g;

    /* renamed from: h, reason: collision with root package name */
    public int f437958h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f437957g = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437956f = obj;
        this.f437958h |= Integer.MIN_VALUE;
        return r0.b(this.f437957g, null, null, this);
    }
}
