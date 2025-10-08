package yf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f435307d;

    /* renamed from: e */
    public Object f435308e;

    /* renamed from: f */
    public Object f435309f;

    /* renamed from: g */
    public Object f435310g;

    /* renamed from: h */
    public Object f435311h;

    /* renamed from: i */
    public Object f435312i;

    /* renamed from: m */
    public Object f435313m;

    /* renamed from: n */
    public /* synthetic */ Object f435314n;

    /* renamed from: o */
    public final /* synthetic */ u f435315o;

    /* renamed from: p */
    public int f435316p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, Continuation continuation) {
        super(continuation);
        this.f435315o = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435314n = obj;
        this.f435316p |= Integer.MIN_VALUE;
        o oVar = u.f435343f;
        return this.f435315o.j(null, null, this);
    }
}
