package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class n0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441651d;

    /* renamed from: e */
    public int f441652e;

    /* renamed from: f */
    public final /* synthetic */ o0 f441653f;

    /* renamed from: g */
    public Object f441654g;

    /* renamed from: h */
    public Object f441655h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(o0 o0Var, Continuation continuation) {
        super(continuation);
        this.f441653f = o0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441651d = obj;
        this.f441652e |= Integer.MIN_VALUE;
        return this.f441653f.emit(null, this);
    }
}
