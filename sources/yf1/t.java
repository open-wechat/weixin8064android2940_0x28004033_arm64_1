package yf1;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class t extends vh5.d {

    /* renamed from: d */
    public Object f435331d;

    /* renamed from: e */
    public Object f435332e;

    /* renamed from: f */
    public Object f435333f;

    /* renamed from: g */
    public Object f435334g;

    /* renamed from: h */
    public Object f435335h;

    /* renamed from: i */
    public Object f435336i;

    /* renamed from: m */
    public Object f435337m;

    /* renamed from: n */
    public int f435338n;

    /* renamed from: o */
    public long f435339o;

    /* renamed from: p */
    public /* synthetic */ Object f435340p;

    /* renamed from: q */
    public final /* synthetic */ u f435341q;

    /* renamed from: r */
    public int f435342r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Continuation continuation) {
        super(continuation);
        this.f435341q = uVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435340p = obj;
        this.f435342r |= Integer.MIN_VALUE;
        return this.f435341q.i(null, null, this);
    }
}
