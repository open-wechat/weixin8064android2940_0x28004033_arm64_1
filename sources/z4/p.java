package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441678d;

    /* renamed from: e */
    public int f441679e;

    /* renamed from: f */
    public final /* synthetic */ q f441680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f441680f = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441678d = obj;
        this.f441679e |= Integer.MIN_VALUE;
        return this.f441680f.emit(null, this);
    }
}
