package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class be extends vh5.d {

    /* renamed from: d */
    public Object f435430d;

    /* renamed from: e */
    public /* synthetic */ Object f435431e;

    /* renamed from: f */
    public final /* synthetic */ fe f435432f;

    /* renamed from: g */
    public int f435433g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(fe feVar, Continuation continuation) {
        super(continuation);
        this.f435432f = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f435431e = obj;
        this.f435433g |= Integer.MIN_VALUE;
        return this.f435432f.g(null, this);
    }
}
