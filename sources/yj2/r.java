package yj2;

import java.util.List;

/* loaded from: classes3.dex */
public final class r implements to.o {

    /* renamed from: a */
    public final /* synthetic */ u f437355a;

    public r(u uVar) {
        this.f437355a = uVar;
    }

    @Override // to.o
    public void a(uo.a danmaku, xo.m touchPoint, xo.d clickResult) {
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        kotlin.jvm.internal.o.g(touchPoint, "touchPoint");
        kotlin.jvm.internal.o.g(clickResult, "clickResult");
        di5.p pVar = this.f437355a.f437369b;
        if (pVar != null) {
            pVar.invoke(danmaku, touchPoint);
        }
    }

    @Override // to.o
    public void b(boolean z16) {
    }

    @Override // to.o
    public void c(List list) {
    }
}
