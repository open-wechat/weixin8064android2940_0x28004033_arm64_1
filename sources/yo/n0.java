package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f438019d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f438020e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f438021f;

    /* renamed from: g, reason: collision with root package name */
    public int f438022g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var, Continuation continuation) {
        super(continuation);
        this.f438021f = r0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438020e = obj;
        this.f438022g |= Integer.MIN_VALUE;
        return this.f438021f.k(this);
    }
}
