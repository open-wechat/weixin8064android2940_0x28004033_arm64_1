package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q2 extends vh5.d {

    /* renamed from: d */
    public Object f445735d;

    /* renamed from: e */
    public Object f445736e;

    /* renamed from: f */
    public Object f445737f;

    /* renamed from: g */
    public /* synthetic */ Object f445738g;

    /* renamed from: h */
    public final /* synthetic */ r2 f445739h;

    /* renamed from: i */
    public int f445740i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(r2 r2Var, Continuation continuation) {
        super(continuation);
        this.f445739h = r2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445738g = obj;
        this.f445740i |= Integer.MIN_VALUE;
        return r2.b(this.f445739h, null, null, this);
    }
}
