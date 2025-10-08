package yl0;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public Object f437539d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437540e;

    /* renamed from: f, reason: collision with root package name */
    public Object f437541f;

    /* renamed from: g, reason: collision with root package name */
    public Object f437542g;

    /* renamed from: h, reason: collision with root package name */
    public int f437543h;

    /* renamed from: i, reason: collision with root package name */
    public int f437544i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z f437545m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f437546n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f437547o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(z zVar, int i16, boolean z16, Continuation continuation) {
        super(1, continuation);
        this.f437545m = zVar;
        this.f437546n = i16;
        this.f437547o = z16;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new c(this.f437545m, this.f437546n, this.f437547o, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((c) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ab A[Catch: Exception -> 0x02cd, TryCatch #0 {Exception -> 0x02cd, blocks: (B:104:0x0293, B:106:0x02ab, B:108:0x02b1, B:110:0x02b7, B:111:0x02bc), top: B:117:0x0293 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
