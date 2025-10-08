package z73;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f442323d;

    /* renamed from: e */
    public Object f442324e;

    /* renamed from: f */
    public Object f442325f;

    /* renamed from: g */
    public /* synthetic */ Object f442326g;

    /* renamed from: h */
    public final /* synthetic */ m f442327h;

    /* renamed from: i */
    public int f442328i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(m mVar, Continuation continuation) {
        super(continuation);
        this.f442327h = mVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442326g = obj;
        this.f442328i |= Integer.MIN_VALUE;
        return this.f442327h.c(null, this);
    }
}
