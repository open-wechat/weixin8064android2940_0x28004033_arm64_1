package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441710d;

    /* renamed from: e, reason: collision with root package name */
    public int f441711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f441712f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f441712f = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441710d = obj;
        this.f441711e |= Integer.MIN_VALUE;
        return this.f441712f.i(null, null, this);
    }
}
