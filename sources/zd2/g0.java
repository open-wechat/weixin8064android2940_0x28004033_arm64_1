package zd2;

import wq4.ay1;
import wq4.u52;

/* loaded from: classes3.dex */
public final class g0 extends e {

    /* renamed from: f */
    public int f443780f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f443781g;

    /* renamed from: h */
    public f0 f443782h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.i2 f443783i;

    /* renamed from: m */
    public u52 f443784m;

    /* renamed from: n */
    public int f443785n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443783i = kotlinx.coroutines.flow.h3.a(Boolean.FALSE);
    }

    public static boolean D3(g0 g0Var, ay1 ay1Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            ay1Var = g0Var.C3();
        }
        g0Var.getClass();
        if (ay1Var != null && ay1Var.getInteger(0) == 2) {
            return true;
        }
        if (ay1Var != null && ay1Var.getInteger(0) == 8) {
            return true;
        }
        return ay1Var != null && ay1Var.getInteger(0) == 16;
    }

    public static boolean E3(g0 g0Var, ay1 ay1Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            ay1Var = g0Var.C3();
        }
        g0Var.getClass();
        return ay1Var != null && ay1Var.getInteger(0) == 8;
    }

    public final int A3(int i16) {
        if (i16 == 1) {
            u52 u52Var = this.f443784m;
            if (u52Var != null) {
                return u52Var.getInteger(1);
            }
            return 0;
        }
        StringBuilder sb6 = new StringBuilder("anchorPreviewDuration type:");
        sb6.append(i16);
        sb6.append(",startTime:");
        sb6.append(((x0) business(x0.class)).f444317q.getInteger(4));
        sb6.append(",end_time:");
        u52 u52Var2 = this.f443784m;
        sb6.append(u52Var2 != null ? Integer.valueOf(u52Var2.getInteger(3)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", sb6.toString(), null);
        u52 u52Var3 = this.f443784m;
        int integer = (u52Var3 != null ? u52Var3.getInteger(3) : 0) - ((x0) business(x0.class)).f444317q.getInteger(4);
        if (integer < 0) {
            return 0;
        }
        return integer;
    }

    public final boolean B3() {
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", "freeTimeWatchChargeLive " + this.f443785n, null);
        }
        return this.f443785n > 0;
    }

    public final ay1 C3() {
        return (ay1) ((x0) business(x0.class)).f444317q.getCustom(28);
    }

    public final boolean F3() {
        ay1 ay1VarC3 = C3();
        return ay1VarC3 != null && ay1VarC3.getBoolean(1);
    }

    public final boolean G3() {
        return D3(this, null, 1, null) && !F3();
    }

    public final boolean I3() {
        return !((v0) business(v0.class)).c5() || ((g0) business(g0.class)).B3();
    }

    public final void J3(String source, u52 u52Var) {
        kotlin.jvm.internal.o.g(source, "source");
        u52 u52Var2 = this.f443784m;
        boolean z16 = false;
        if (u52Var2 != null && u52Var != null && ((u52Var2.getInteger(1) > 0 && u52Var.getInteger(1) > u52Var2.getInteger(1)) || (u52Var2.getInteger(3) > 0 && u52Var.getInteger(3) > u52Var2.getInteger(3)))) {
            z16 = true;
        }
        kotlinx.coroutines.flow.i2 i2Var = this.f443783i;
        if (u52Var != null) {
            this.f443784m = u52Var;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" update trialInfo to:");
            sb6.append("FinderLiveUrlOption:[" + u52Var.getInteger(1) + ',' + u52Var.getInteger(3) + ']');
            sb6.append(",increaseChargeFreeTimeDuration:");
            sb6.append(((Boolean) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).booleanValue());
            sb6.append(",notify:");
            sb6.append(z16);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", sb6.toString(), null);
        }
        f0 f0Var = this.f443782h;
        if (f0Var != null) {
            y62.t0 t0Var = ((y62.m0) f0Var).f431227a;
            com.tencent.mm.sdk.platformtools.m2.j(t0Var.f431742m, "increaseChargeFreeTimeDuration:" + z16 + '!', null);
            if (z16) {
                ah0.v.V(new y62.l0(t0Var));
            }
        }
        ((kotlinx.coroutines.flow.g3) i2Var).i(Boolean.valueOf(z16));
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f443785n = 0;
        this.f443782h = null;
    }
}
