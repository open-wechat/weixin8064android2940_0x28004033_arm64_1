package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441408d;

    /* renamed from: e */
    public int f441409e;

    /* renamed from: f */
    public final /* synthetic */ c0 f441410f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Continuation continuation) {
        super(continuation);
        this.f441410f = c0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441408d = obj;
        this.f441409e |= Integer.MIN_VALUE;
        return this.f441410f.emit(null, this);
    }
}
