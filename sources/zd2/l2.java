package zd2;

import wq4.aj1;
import wq4.br1;

/* loaded from: classes3.dex */
public final class l2 extends e {

    /* renamed from: f */
    public br1 f443922f;

    /* renamed from: g */
    public boolean f443923g;

    /* renamed from: h */
    public int f443924h;

    /* renamed from: i */
    public String f443925i;

    /* renamed from: m */
    public String f443926m;

    /* renamed from: n */
    public boolean f443927n;

    /* renamed from: o */
    public aj1 f443928o;

    /* renamed from: p */
    public Integer f443929p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    public final void A3(Integer num) {
        this.f443929p = num;
    }

    public final void B3(aj1 aj1Var) {
        this.f443928o = aj1Var;
    }

    public final void C3(boolean z16) {
        this.f443927n = z16;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f443922f = null;
        this.f443923g = false;
        this.f443924h = 0;
        this.f443925i = null;
        this.f443926m = null;
        this.f443927n = false;
        this.f443928o = null;
        this.f443929p = null;
    }
}
