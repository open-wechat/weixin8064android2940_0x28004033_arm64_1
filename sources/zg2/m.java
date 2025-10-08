package zg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f444692d;

    /* renamed from: e */
    public /* synthetic */ Object f444693e;

    /* renamed from: f */
    public final /* synthetic */ n f444694f;

    /* renamed from: g */
    public int f444695g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f444694f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f444693e = obj;
        this.f444695g |= Integer.MIN_VALUE;
        return this.f444694f.b(this);
    }
}
