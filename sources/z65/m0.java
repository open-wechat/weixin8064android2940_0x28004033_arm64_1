package z65;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f442173d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f442174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f442175f;

    /* renamed from: g, reason: collision with root package name */
    public int f442176g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f442175f = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442174e = obj;
        this.f442176g |= Integer.MIN_VALUE;
        return n0.A3(this.f442175f, null, this);
    }
}
