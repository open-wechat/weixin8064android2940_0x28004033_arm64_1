package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f441447d;

    /* renamed from: e */
    public int f441448e;

    /* renamed from: f */
    public final /* synthetic */ e f441449f;

    /* renamed from: g */
    public Object f441450g;

    /* renamed from: h */
    public Object f441451h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Continuation continuation) {
        super(continuation);
        this.f441449f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441447d = obj;
        this.f441448e |= Integer.MIN_VALUE;
        return this.f441449f.emit(null, this);
    }
}
