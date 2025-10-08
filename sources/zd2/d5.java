package zd2;

/* loaded from: classes3.dex */
public final class d5 extends e {

    /* renamed from: f, reason: collision with root package name */
    public final String f443724f;

    /* renamed from: g, reason: collision with root package name */
    public y6 f443725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443724f = "LiveProductRecordSlice";
    }

    public final void A3(y6 y6Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f443724f, "set recodingProduct: " + this.f443725g, null);
        this.f443725g = y6Var;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        A3(null);
        super.onCleared();
    }
}
