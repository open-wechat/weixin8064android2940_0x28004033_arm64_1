package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public Object f437550d;

    /* renamed from: e */
    public Object f437551e;

    /* renamed from: f */
    public /* synthetic */ Object f437552f;

    /* renamed from: g */
    public final /* synthetic */ z f437553g;

    /* renamed from: h */
    public int f437554h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(z zVar, Continuation continuation) {
        super(continuation);
        this.f437553g = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437552f = obj;
        this.f437554h |= Integer.MIN_VALUE;
        return this.f437553g.K(this);
    }
}
