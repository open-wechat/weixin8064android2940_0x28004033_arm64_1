package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441850d;

    /* renamed from: e */
    public int f441851e;

    /* renamed from: f */
    public final /* synthetic */ a2 f441852f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, Continuation continuation) {
        super(continuation);
        this.f441852f = a2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441850d = obj;
        this.f441851e |= Integer.MIN_VALUE;
        return this.f441852f.emit(null, this);
    }
}
