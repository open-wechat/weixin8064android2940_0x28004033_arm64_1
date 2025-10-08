package ys;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f439030d;

    /* renamed from: e, reason: collision with root package name */
    public int f439031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zs.a f439032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f439033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(zs.a aVar, k kVar, Continuation continuation) {
        super(2, continuation);
        this.f439032f = aVar;
        this.f439033g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f439032f, this.f439033g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013c A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
