package z75;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f442565d;

    /* renamed from: e */
    public final /* synthetic */ b f442566e;

    /* renamed from: f */
    public int f442567f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f442566e = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f442565d = obj;
        this.f442567f |= Integer.MIN_VALUE;
        return this.f442566e.a(null, this);
    }
}
