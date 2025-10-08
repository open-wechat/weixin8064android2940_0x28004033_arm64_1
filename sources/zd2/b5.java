package zd2;

import java.util.ArrayList;
import wq4.th1;
import x52.nl;

/* loaded from: classes3.dex */
public final class b5 extends e {

    /* renamed from: f */
    public final ArrayList f443607f;

    /* renamed from: g */
    public th1 f443608g;

    /* renamed from: h */
    public final ArrayList f443609h;

    /* renamed from: i */
    public int f443610i;

    /* renamed from: m */
    public int f443611m;

    /* renamed from: n */
    public String f443612n;

    /* renamed from: o */
    public int f443613o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443607f = new ArrayList();
        this.f443609h = new ArrayList();
        this.f443612n = "";
    }

    public final boolean A3() {
        nl nlVar = nl.f420402a;
        oh5.g gVar = nl.f420581w2;
        return ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != -1 ? ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 0 : this.f443613o > 0;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443607f.clear();
        this.f443608g = null;
        this.f443609h.clear();
        this.f443610i = 0;
        this.f443611m = 0;
        this.f443613o = 0;
    }
}
