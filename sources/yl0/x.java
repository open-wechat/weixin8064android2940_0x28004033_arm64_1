package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class x extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f437614d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437615e;

    /* renamed from: f, reason: collision with root package name */
    public long f437616f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f437617g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f437618h;

    /* renamed from: i, reason: collision with root package name */
    public int f437619i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, Continuation continuation) {
        super(continuation);
        this.f437618h = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437617g = obj;
        this.f437619i |= Integer.MIN_VALUE;
        return this.f437618h.l(0, 0, 0, false, this);
    }
}
