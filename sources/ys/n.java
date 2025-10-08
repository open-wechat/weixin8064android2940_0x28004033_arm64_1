package ys;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f439048d;

    /* renamed from: e */
    public Object f439049e;

    /* renamed from: f */
    public /* synthetic */ Object f439050f;

    /* renamed from: g */
    public final /* synthetic */ o f439051g;

    /* renamed from: h */
    public int f439052h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f439051g = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439050f = obj;
        this.f439052h |= Integer.MIN_VALUE;
        return this.f439051g.J3(null, null, this);
    }
}
