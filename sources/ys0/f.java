package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f439105d;

    /* renamed from: e */
    public Object f439106e;

    /* renamed from: f */
    public int f439107f;

    /* renamed from: g */
    public /* synthetic */ Object f439108g;

    /* renamed from: h */
    public final /* synthetic */ o f439109h;

    /* renamed from: i */
    public int f439110i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, Continuation continuation) {
        super(continuation);
        this.f439109h = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439108g = obj;
        this.f439110i |= Integer.MIN_VALUE;
        return this.f439109h.b(null, 0, this);
    }
}
