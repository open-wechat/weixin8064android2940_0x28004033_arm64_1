package zd2;

import wq4.ro1;
import x52.nl;

/* loaded from: classes3.dex */
public final class c extends e {

    /* renamed from: f */
    public String f443623f;

    /* renamed from: g */
    public String f443624g;

    /* renamed from: h */
    public long f443625h;

    /* renamed from: i */
    public boolean f443626i;

    static {
        new b(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443623f = "";
        this.f443624g = "";
        this.f443625h = -1L;
    }

    public final String A3() {
        return ((Number) ((o32.g) ((oh5.n) nl.f420542r3).getValue()).p()).intValue() == 1 ? "debug_id" : this.f443624g;
    }

    public final void B3(ro1 ro1Var) {
        StringBuilder sb6 = new StringBuilder("#updateAllowanceInfo package_id=");
        oh5.f0 f0Var = null;
        sb6.append(ro1Var != null ? ro1Var.getString(0) : null);
        sb6.append(" remain_time=");
        sb6.append(ro1Var != null ? Integer.valueOf(ro1Var.getInteger(1)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("AllowanceGiftSlice", sb6.toString(), null);
        if (ro1Var != null) {
            if (!kotlin.jvm.internal.o.b(this.f443623f, ro1Var.getString(0))) {
                String string = ro1Var.getString(0);
                if (string == null) {
                    string = "";
                }
                this.f443624g = string;
                this.f443625h = Long.valueOf((ro1Var.getInteger(1) * 1000) + System.currentTimeMillis()).longValue();
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            this.f443624g = "";
            this.f443625h = -1L;
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443624g = "";
        this.f443625h = -1L;
    }
}
