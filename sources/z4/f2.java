package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f2 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f441485d;

    /* renamed from: e, reason: collision with root package name */
    public int f441486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f441487f;

    /* renamed from: g, reason: collision with root package name */
    public Object f441488g;

    /* renamed from: h, reason: collision with root package name */
    public Object f441489h;

    /* renamed from: i, reason: collision with root package name */
    public Object f441490i;

    /* renamed from: m, reason: collision with root package name */
    public Object f441491m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f441492n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(y2 y2Var, Continuation continuation) {
        super(continuation);
        this.f441487f = y2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f441485d = obj;
        this.f441486e |= Integer.MIN_VALUE;
        return this.f441487f.d(this);
    }
}
