package yl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f437652d;

    /* renamed from: e */
    public Object f437653e;

    /* renamed from: f */
    public Object f437654f;

    /* renamed from: g */
    public Object f437655g;

    /* renamed from: h */
    public int f437656h;

    /* renamed from: i */
    public final /* synthetic */ vl3.a f437657i;

    /* renamed from: m */
    public final /* synthetic */ kotlinx.coroutines.flow.k f437658m;

    /* renamed from: n */
    public final /* synthetic */ h f437659n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(vl3.a aVar, kotlinx.coroutines.flow.k kVar, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f437657i = aVar;
        this.f437658m = kVar;
        this.f437659n = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f437657i, this.f437658m, this.f437659n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0176 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0177 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yl3.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
