package zp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f446592d;

    /* renamed from: e */
    public final /* synthetic */ k0 f446593e;

    /* renamed from: f */
    public int f446594f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Continuation continuation) {
        super(continuation);
        this.f446593e = k0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f446592d = obj;
        this.f446594f |= Integer.MIN_VALUE;
        return this.f446593e.c(false, null, this);
    }
}
