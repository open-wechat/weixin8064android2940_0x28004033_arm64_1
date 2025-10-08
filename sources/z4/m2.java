package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441634d;

    /* renamed from: e */
    public int f441635e;

    /* renamed from: f */
    public final /* synthetic */ n2 f441636f;

    /* renamed from: g */
    public Object f441637g;

    /* renamed from: h */
    public Object f441638h;

    /* renamed from: i */
    public Object f441639i;

    /* renamed from: m */
    public Object f441640m;

    /* renamed from: n */
    public Object f441641n;

    /* renamed from: o */
    public Object f441642o;

    /* renamed from: p */
    public Object f441643p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, Continuation continuation) {
        super(continuation);
        this.f441636f = n2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441634d = obj;
        this.f441635e |= Integer.MIN_VALUE;
        return this.f441636f.emit(null, this);
    }
}
