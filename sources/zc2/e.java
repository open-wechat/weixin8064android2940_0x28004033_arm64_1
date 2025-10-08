package zc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public long f443527d;

    /* renamed from: e */
    public Object f443528e;

    /* renamed from: f */
    public /* synthetic */ Object f443529f;

    /* renamed from: g */
    public final /* synthetic */ g f443530g;

    /* renamed from: h */
    public int f443531h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Continuation continuation) {
        super(continuation);
        this.f443530g = gVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f443529f = obj;
        this.f443531h |= Integer.MIN_VALUE;
        return g.N3(this.f443530g, this);
    }
}
