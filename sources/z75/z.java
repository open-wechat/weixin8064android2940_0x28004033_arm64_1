package z75;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z extends vh5.d {

    /* renamed from: d */
    public Object f442692d;

    /* renamed from: e */
    public Object f442693e;

    /* renamed from: f */
    public /* synthetic */ Object f442694f;

    /* renamed from: g */
    public final /* synthetic */ d0 f442695g;

    /* renamed from: h */
    public int f442696h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f442695g = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442694f = obj;
        this.f442696h |= Integer.MIN_VALUE;
        return this.f442695g.fa(null, this);
    }
}
