package yr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f438925d;

    /* renamed from: e */
    public final /* synthetic */ d f438926e;

    /* renamed from: f */
    public int f438927f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f438926e = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f438925d = obj;
        this.f438927f |= Integer.MIN_VALUE;
        return this.f438926e.g(null, this);
    }
}
