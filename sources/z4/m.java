package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441625d;

    /* renamed from: e */
    public int f441626e;

    /* renamed from: f */
    public final /* synthetic */ n f441627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f441627f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441625d = obj;
        this.f441626e |= Integer.MIN_VALUE;
        return this.f441627f.emit(null, this);
    }
}
