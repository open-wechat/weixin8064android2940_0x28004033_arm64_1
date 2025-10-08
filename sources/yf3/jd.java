package yf3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class jd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435668d;

    /* renamed from: e, reason: collision with root package name */
    public Object f435669e;

    /* renamed from: f, reason: collision with root package name */
    public int f435670f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f435671g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f435672h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f435673i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ud f435674m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd(boolean z16, String str, String str2, ud udVar, Continuation continuation) {
        super(2, continuation);
        this.f435671g = z16;
        this.f435672h = str;
        this.f435673i = str2;
        this.f435674m = udVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jd(this.f435671g, this.f435672h, this.f435673i, this.f435674m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jd) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.jd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
