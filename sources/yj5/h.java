package yj5;

import kk5.z0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qi5.r f437458d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(qi5.r rVar) {
        super(1);
        this.f437458d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 it = (v0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z0 z0VarR = it.h().r(this.f437458d);
        kotlin.jvm.internal.o.f(z0VarR, "getPrimitiveArrayKotlinType(...)");
        return z0VarR;
    }
}
