package zg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k extends vh5.d {

    /* renamed from: d */
    public Object f444687d;

    /* renamed from: e */
    public boolean f444688e;

    /* renamed from: f */
    public /* synthetic */ Object f444689f;

    /* renamed from: g */
    public final /* synthetic */ l f444690g;

    /* renamed from: h */
    public int f444691h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(continuation);
        this.f444690g = lVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444689f = obj;
        this.f444691h |= Integer.MIN_VALUE;
        return this.f444690g.i(false, this);
    }
}
