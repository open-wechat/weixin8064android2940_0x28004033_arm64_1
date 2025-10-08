package z75;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b0 extends vh5.d {

    /* renamed from: d */
    public Object f442573d;

    /* renamed from: e */
    public Object f442574e;

    /* renamed from: f */
    public /* synthetic */ Object f442575f;

    /* renamed from: g */
    public final /* synthetic */ d0 f442576g;

    /* renamed from: h */
    public int f442577h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f442576g = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442575f = obj;
        this.f442577h |= Integer.MIN_VALUE;
        return d0.aa(this.f442576g, null, this);
    }
}
