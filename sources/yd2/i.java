package yd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i extends vh5.d {

    /* renamed from: d */
    public Object f434914d;

    /* renamed from: e */
    public /* synthetic */ Object f434915e;

    /* renamed from: f */
    public final /* synthetic */ n f434916f;

    /* renamed from: g */
    public int f434917g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, Continuation continuation) {
        super(continuation);
        this.f434916f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f434915e = obj;
        this.f434917g |= Integer.MIN_VALUE;
        return this.f434916f.a(null, 0L, null, this);
    }
}
