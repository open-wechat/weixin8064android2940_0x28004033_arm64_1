package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x extends vh5.d {

    /* renamed from: d */
    public Object f445841d;

    /* renamed from: e */
    public Object f445842e;

    /* renamed from: f */
    public Object f445843f;

    /* renamed from: g */
    public long f445844g;

    /* renamed from: h */
    public long f445845h;

    /* renamed from: i */
    public int f445846i;

    /* renamed from: m */
    public /* synthetic */ Object f445847m;

    /* renamed from: n */
    public final /* synthetic */ z f445848n;

    /* renamed from: o */
    public int f445849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, Continuation continuation) {
        super(continuation);
        this.f445848n = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f445847m = obj;
        this.f445849o |= Integer.MIN_VALUE;
        return this.f445848n.f(null, null, this);
    }
}
