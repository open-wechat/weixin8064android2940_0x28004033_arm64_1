package ys;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f439043d;

    /* renamed from: e */
    public Object f439044e;

    /* renamed from: f */
    public /* synthetic */ Object f439045f;

    /* renamed from: g */
    public final /* synthetic */ o f439046g;

    /* renamed from: h */
    public int f439047h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, Continuation continuation) {
        super(continuation);
        this.f439046g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439045f = obj;
        this.f439047h |= Integer.MIN_VALUE;
        return this.f439046g.I3(null, this);
    }
}
