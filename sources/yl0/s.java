package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.d {

    /* renamed from: d */
    public Object f437596d;

    /* renamed from: e */
    public Object f437597e;

    /* renamed from: f */
    public Object f437598f;

    /* renamed from: g */
    public /* synthetic */ Object f437599g;

    /* renamed from: h */
    public final /* synthetic */ z f437600h;

    /* renamed from: i */
    public int f437601i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(z zVar, Continuation continuation) {
        super(continuation);
        this.f437600h = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437599g = obj;
        this.f437601i |= Integer.MIN_VALUE;
        return this.f437600h.n(null, null, null, null, this);
    }
}
