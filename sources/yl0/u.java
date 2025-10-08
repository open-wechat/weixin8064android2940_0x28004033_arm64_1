package yl0;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class u extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f437607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f437608e;

    /* renamed from: f, reason: collision with root package name */
    public int f437609f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar, Continuation continuation) {
        super(continuation);
        this.f437608e = zVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f437607d = obj;
        this.f437609f |= Integer.MIN_VALUE;
        return this.f437608e.r(this);
    }
}
