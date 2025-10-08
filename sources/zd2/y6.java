package zd2;

import wq4.cu2;
import wq4.j15;
import wq4.pr0;

/* loaded from: classes3.dex */
public final class y6 {

    /* renamed from: a */
    public final cu2 f444353a;

    /* renamed from: b */
    public final pr0 f444354b;

    /* renamed from: c */
    public final int f444355c;

    /* renamed from: d */
    public long f444356d;

    /* renamed from: e */
    public j15 f444357e;

    public y6(cu2 cu2Var, pr0 pr0Var, int i16, kotlin.jvm.internal.i iVar) {
        cu2Var = (i16 & 1) != 0 ? null : cu2Var;
        pr0Var = (i16 & 2) != 0 ? null : pr0Var;
        this.f444353a = cu2Var;
        this.f444354b = pr0Var;
        this.f444355c = -1;
        if (cu2Var != null) {
            this.f444355c = 0;
            long j16 = cu2Var.getLong(0);
            if (cu2Var != null) {
                cu2Var.set(0, Long.valueOf(j16));
            } else if (pr0Var != null) {
                pr0Var.set(0, Long.valueOf(j16));
            }
            this.f444356d = j16;
            a((j15) cu2Var.getCustom(24));
            return;
        }
        if (pr0Var != null) {
            this.f444355c = 3;
            long j17 = pr0Var.getLong(0);
            if (cu2Var != null) {
                cu2Var.set(0, Long.valueOf(j17));
            } else if (pr0Var != null) {
                pr0Var.set(0, Long.valueOf(j17));
            }
            this.f444356d = j17;
            a((j15) pr0Var.getCustom(13));
        }
    }

    public final void a(j15 j15Var) {
        cu2 cu2Var = this.f444353a;
        if (cu2Var != null) {
            cu2Var.set(24, j15Var);
        } else {
            pr0 pr0Var = this.f444354b;
            if (pr0Var != null) {
                pr0Var.set(13, j15Var);
            }
        }
        this.f444357e = j15Var;
    }
}
