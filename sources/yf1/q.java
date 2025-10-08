package yf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f435317d;

    /* renamed from: e */
    public Object f435318e;

    /* renamed from: f */
    public Object f435319f;

    /* renamed from: g */
    public Object f435320g;

    /* renamed from: h */
    public /* synthetic */ Object f435321h;

    /* renamed from: i */
    public final /* synthetic */ u f435322i;

    /* renamed from: m */
    public int f435323m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, Continuation continuation) {
        super(continuation);
        this.f435322i = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435321h = obj;
        this.f435323m |= Integer.MIN_VALUE;
        o oVar = u.f435343f;
        return this.f435322i.k(null, 0, null, this);
    }
}
