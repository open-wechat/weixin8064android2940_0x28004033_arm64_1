package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441551d;

    /* renamed from: e */
    public int f441552e;

    /* renamed from: f */
    public final /* synthetic */ i2 f441553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var, Continuation continuation) {
        super(continuation);
        this.f441553f = i2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441551d = obj;
        this.f441552e |= Integer.MIN_VALUE;
        return this.f441553f.emit(null, this);
    }
}
