package zd2;

import wq4.qt1;

/* loaded from: classes.dex */
public final class y0 extends e {

    /* renamed from: f, reason: collision with root package name */
    public qt1 f444345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    public final void A3(qt1 qt1Var) {
        this.f444345f = qt1Var;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f444345f = null;
    }
}
