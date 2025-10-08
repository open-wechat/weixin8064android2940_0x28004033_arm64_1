package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class j2 extends vh5.d {

    /* renamed from: d */
    public Object f445571d;

    /* renamed from: e */
    public /* synthetic */ Object f445572e;

    /* renamed from: f */
    public final /* synthetic */ r2 f445573f;

    /* renamed from: g */
    public int f445574g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(r2 r2Var, Continuation continuation) {
        super(continuation);
        this.f445573f = r2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445572e = obj;
        this.f445574g |= Integer.MIN_VALUE;
        return r2.a(this.f445573f, this);
    }
}
