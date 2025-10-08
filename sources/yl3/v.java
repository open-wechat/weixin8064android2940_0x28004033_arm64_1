package yl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class v extends vh5.d {

    /* renamed from: d */
    public Object f437712d;

    /* renamed from: e */
    public boolean f437713e;

    /* renamed from: f */
    public /* synthetic */ Object f437714f;

    /* renamed from: g */
    public final /* synthetic */ z f437715g;

    /* renamed from: h */
    public int f437716h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, Continuation continuation) {
        super(continuation);
        this.f437715g = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437714f = obj;
        this.f437716h |= Integer.MIN_VALUE;
        return this.f437715g.b(0, false, false, this);
    }
}
