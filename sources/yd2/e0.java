package yd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f434893d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f434894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f434895f;

    /* renamed from: g, reason: collision with root package name */
    public int f434896g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, Continuation continuation) {
        super(continuation);
        this.f434895f = h0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f434894e = obj;
        this.f434896g |= Integer.MIN_VALUE;
        return this.f434895f.f(null, false, this);
    }
}
