package z73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f442366d;

    /* renamed from: e */
    public /* synthetic */ Object f442367e;

    /* renamed from: f */
    public final /* synthetic */ m f442368f;

    /* renamed from: g */
    public int f442369g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, Continuation continuation) {
        super(continuation);
        this.f442368f = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442367e = obj;
        this.f442369g |= Integer.MIN_VALUE;
        return this.f442368f.a(this);
    }
}
