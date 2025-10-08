package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441598d;

    /* renamed from: e */
    public int f441599e;

    /* renamed from: f */
    public final /* synthetic */ l0 f441600f;

    /* renamed from: g */
    public Object f441601g;

    /* renamed from: h */
    public Object f441602h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, Continuation continuation) {
        super(continuation);
        this.f441600f = l0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441598d = obj;
        this.f441599e |= Integer.MIN_VALUE;
        return this.f441600f.emit(null, this);
    }
}
