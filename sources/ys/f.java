package ys;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f439019d;

    /* renamed from: e, reason: collision with root package name */
    public int f439020e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f439021f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q2 f439022g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f439023h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zs.a f439024i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q2 q2Var, h0 h0Var, zs.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f439022g = q2Var;
        this.f439023h = h0Var;
        this.f439024i = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f439022g, this.f439023h, this.f439024i, continuation);
        fVar.f439021f = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0134  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
