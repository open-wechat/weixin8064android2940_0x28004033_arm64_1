package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f437568d;

    /* renamed from: e */
    public /* synthetic */ Object f437569e;

    /* renamed from: f */
    public final /* synthetic */ z f437570f;

    /* renamed from: g */
    public int f437571g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(z zVar, Continuation continuation) {
        super(continuation);
        this.f437570f = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437569e = obj;
        this.f437571g |= Integer.MIN_VALUE;
        return this.f437570f.o(null, this);
    }
}
