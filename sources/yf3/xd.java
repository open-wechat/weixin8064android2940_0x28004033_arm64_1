package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class xd extends vh5.d {

    /* renamed from: d */
    public Object f436079d;

    /* renamed from: e */
    public /* synthetic */ Object f436080e;

    /* renamed from: f */
    public final /* synthetic */ fe f436081f;

    /* renamed from: g */
    public int f436082g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(fe feVar, Continuation continuation) {
        super(continuation);
        this.f436081f = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f436080e = obj;
        this.f436082g |= Integer.MIN_VALUE;
        return this.f436081f.c(null, null, this);
    }
}
