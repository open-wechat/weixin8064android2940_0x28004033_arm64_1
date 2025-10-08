package ys0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f439099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f439100e;

    /* renamed from: f, reason: collision with root package name */
    public int f439101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Continuation continuation) {
        super(continuation);
        this.f439100e = dVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f439099d = obj;
        this.f439101f |= Integer.MIN_VALUE;
        return this.f439100e.c(null, 0, false, this);
    }
}
