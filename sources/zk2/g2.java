package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g2 extends vh5.d {

    /* renamed from: d */
    public Object f445517d;

    /* renamed from: e */
    public Object f445518e;

    /* renamed from: f */
    public Object f445519f;

    /* renamed from: g */
    public Object f445520g;

    /* renamed from: h */
    public Object f445521h;

    /* renamed from: i */
    public Object f445522i;

    /* renamed from: m */
    public Object f445523m;

    /* renamed from: n */
    public Object f445524n;

    /* renamed from: o */
    public boolean f445525o;

    /* renamed from: p */
    public int f445526p;

    /* renamed from: q */
    public int f445527q;

    /* renamed from: r */
    public /* synthetic */ Object f445528r;

    /* renamed from: s */
    public final /* synthetic */ h2 f445529s;

    /* renamed from: t */
    public int f445530t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, Continuation continuation) {
        super(continuation);
        this.f445529s = h2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445528r = obj;
        this.f445530t |= Integer.MIN_VALUE;
        return this.f445529s.c(null, null, false, null, 0, null, this);
    }
}
