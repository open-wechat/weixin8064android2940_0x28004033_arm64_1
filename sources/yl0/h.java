package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class h extends vh5.d {

    /* renamed from: d */
    public Object f437561d;

    /* renamed from: e */
    public Object f437562e;

    /* renamed from: f */
    public Object f437563f;

    /* renamed from: g */
    public /* synthetic */ Object f437564g;

    /* renamed from: h */
    public final /* synthetic */ z f437565h;

    /* renamed from: i */
    public int f437566i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(z zVar, Continuation continuation) {
        super(continuation);
        this.f437565h = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437564g = obj;
        this.f437566i |= Integer.MIN_VALUE;
        return z.I(this.f437565h, null, this);
    }
}
