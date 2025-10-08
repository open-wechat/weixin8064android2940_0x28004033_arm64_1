package z75;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y extends vh5.d {

    /* renamed from: d */
    public Object f442684d;

    /* renamed from: e */
    public /* synthetic */ Object f442685e;

    /* renamed from: f */
    public final /* synthetic */ d0 f442686f;

    /* renamed from: g */
    public int f442687g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f442686f = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442685e = obj;
        this.f442687g |= Integer.MIN_VALUE;
        return this.f442686f.da(null, this);
    }
}
