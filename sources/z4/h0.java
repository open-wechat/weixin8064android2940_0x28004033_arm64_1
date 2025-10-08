package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441526d;

    /* renamed from: e */
    public int f441527e;

    /* renamed from: f */
    public final /* synthetic */ i0 f441528f;

    /* renamed from: g */
    public Object f441529g;

    /* renamed from: h */
    public Object f441530h;

    /* renamed from: i */
    public Object f441531i;

    /* renamed from: m */
    public Object f441532m;

    /* renamed from: n */
    public Object f441533n;

    /* renamed from: o */
    public Object f441534o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, Continuation continuation) {
        super(continuation);
        this.f441528f = i0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441526d = obj;
        this.f441527e |= Integer.MIN_VALUE;
        return this.f441528f.b(null, this);
    }
}
