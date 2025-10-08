package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s4 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441757d;

    /* renamed from: e */
    public int f441758e;

    /* renamed from: f */
    public final /* synthetic */ u4 f441759f;

    /* renamed from: g */
    public Object f441760g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(u4 u4Var, Continuation continuation) {
        super(continuation);
        this.f441759f = u4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441757d = obj;
        this.f441758e |= Integer.MIN_VALUE;
        return this.f441759f.a(0, null, this);
    }
}
