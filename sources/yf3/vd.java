package yf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class vd extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f436027d;

    /* renamed from: e */
    public final /* synthetic */ fe f436028e;

    /* renamed from: f */
    public int f436029f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(fe feVar, Continuation continuation) {
        super(continuation);
        this.f436028e = feVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f436027d = obj;
        this.f436029f |= Integer.MIN_VALUE;
        return this.f436028e.a(null, null, null, this);
    }
}
