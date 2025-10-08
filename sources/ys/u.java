package ys;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f439067d;

    /* renamed from: e, reason: collision with root package name */
    public Object f439068e;

    /* renamed from: f, reason: collision with root package name */
    public long f439069f;

    /* renamed from: g, reason: collision with root package name */
    public int f439070g;

    /* renamed from: h, reason: collision with root package name */
    public int f439071h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f439072i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g73.a f439073m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h0 f439074n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(g73.a aVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f439073m = aVar;
        this.f439074n = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u uVar = new u(this.f439073m, this.f439074n, continuation);
        uVar.f439072i = obj;
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ad -> B:27:0x00b0). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
