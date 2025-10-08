package zd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f443614d;

    /* renamed from: e, reason: collision with root package name */
    public Object f443615e;

    /* renamed from: f, reason: collision with root package name */
    public Object f443616f;

    /* renamed from: g, reason: collision with root package name */
    public Object f443617g;

    /* renamed from: h, reason: collision with root package name */
    public Object f443618h;

    /* renamed from: i, reason: collision with root package name */
    public int f443619i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c6 f443620m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f443621n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f443622o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(c6 c6Var, di5.l lVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f443620m = c6Var;
        this.f443621n = lVar;
        this.f443622o = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f443620m, this.f443621n, this.f443622o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0232  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.b6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
