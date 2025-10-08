package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441752d;

    /* renamed from: e */
    public int f441753e;

    /* renamed from: f */
    public final /* synthetic */ t2 f441754f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t2 t2Var, Continuation continuation) {
        super(continuation);
        this.f441754f = t2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441752d = obj;
        this.f441753e |= Integer.MIN_VALUE;
        return this.f441754f.emit(null, this);
    }
}
