package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f437942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f437943e;

    /* renamed from: f, reason: collision with root package name */
    public int f437944f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f437943e = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437942d = obj;
        this.f437944f |= Integer.MIN_VALUE;
        return this.f437943e.f(null, null, false, this);
    }
}
