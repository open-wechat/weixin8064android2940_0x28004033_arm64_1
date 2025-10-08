package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v4 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441794d;

    /* renamed from: e */
    public int f441795e;

    /* renamed from: f */
    public final /* synthetic */ w4 f441796f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(w4 w4Var, Continuation continuation) {
        super(continuation);
        this.f441796f = w4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441794d = obj;
        this.f441795e |= Integer.MIN_VALUE;
        return this.f441796f.a(null, this);
    }
}
