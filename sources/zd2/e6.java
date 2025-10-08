package zd2;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class e6 extends e {

    /* renamed from: f */
    public final qb2.s f443751f;

    /* renamed from: g */
    public final androidx.lifecycle.j0 f443752g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f443753h;

    /* renamed from: i */
    public final androidx.lifecycle.j0 f443754i;

    /* renamed from: m */
    public boolean f443755m;

    /* renamed from: n */
    public final LinkedList f443756n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443751f = new qb2.s();
        this.f443752g = new androidx.lifecycle.j0("");
        this.f443753h = new androidx.lifecycle.j0("");
        this.f443754i = new androidx.lifecycle.j0(Boolean.FALSE);
        this.f443756n = new LinkedList();
    }

    public final androidx.lifecycle.j0 A3() {
        return this.f443754i;
    }

    public final androidx.lifecycle.j0 B3() {
        return this.f443752g;
    }

    public final void C3(boolean z16) {
        this.f443755m = z16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
    }
}
