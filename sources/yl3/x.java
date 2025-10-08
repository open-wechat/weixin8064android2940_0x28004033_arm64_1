package yl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f437718d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437719e;

    /* renamed from: f, reason: collision with root package name */
    public int f437720f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f437721g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f437722h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f437723i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f437724m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(boolean z16, z zVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f437722h = z16;
        this.f437723i = zVar;
        this.f437724m = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x xVar = new x(this.f437722h, this.f437723i, this.f437724m, continuation);
        xVar.f437721g = obj;
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:8:0x0023, B:47:0x010e, B:13:0x0036, B:33:0x009d, B:34:0x00b9, B:36:0x00bf, B:38:0x00d3, B:39:0x00d7, B:40:0x00e6, B:42:0x00ec, B:43:0x00fe, B:16:0x0041, B:29:0x0075, B:22:0x0051), top: B:51:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec A[Catch: Exception -> 0x0045, LOOP:1: B:40:0x00e6->B:42:0x00ec, LOOP_END, TryCatch #0 {Exception -> 0x0045, blocks: (B:8:0x0023, B:47:0x010e, B:13:0x0036, B:33:0x009d, B:34:0x00b9, B:36:0x00bf, B:38:0x00d3, B:39:0x00d7, B:40:0x00e6, B:42:0x00ec, B:43:0x00fe, B:16:0x0041, B:29:0x0075, B:22:0x0051), top: B:51:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl3.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
