package yh;

import bv4.n0;
import co4.q;
import ti1.q0;

/* loaded from: classes11.dex */
public final class i0 {
    public i0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(j0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        boolean zI = pg.a.i("clicfg_matrix_disable_push_isolated_memory_report", false);
        boolean zI2 = pg.a.i("clicfg_matrix_enable_push_isolated_memory_report", false);
        boolean zYa = ((q0) ((q) n0.c(q.class))).ya();
        int i16 = data.f436693j;
        String str = data.f436692i;
        int i17 = data.f436691h;
        long j16 = data.f436690g;
        long j17 = data.f436689f;
        long j18 = data.f436688e;
        int i18 = data.f436687d;
        int i19 = data.f436686c;
        String str2 = data.f436685b;
        int i26 = data.f436684a;
        if (zI || !(zYa || zI2)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[33];
            objArr[0] = Integer.valueOf(i26);
            objArr[1] = str2;
            objArr[2] = Integer.valueOf(i19);
            objArr[3] = Integer.valueOf(i18);
            objArr[4] = Long.valueOf(j18);
            objArr[5] = Long.valueOf(j17);
            objArr[6] = Long.valueOf(j16);
            objArr[7] = Integer.valueOf(i17);
            objArr[8] = str;
            objArr[9] = Integer.valueOf(i16);
            objArr[10] = data.f436694k;
            objArr[11] = Integer.valueOf(data.f436695l);
            objArr[12] = data.f436696m;
            objArr[13] = Long.valueOf(data.f436697n);
            objArr[14] = Long.valueOf(data.f436698o);
            objArr[15] = Long.valueOf(data.f436699p);
            objArr[16] = data.f436700q;
            objArr[17] = data.f436701r;
            objArr[18] = Integer.valueOf(data.f436702s);
            objArr[19] = Integer.valueOf(data.f436703t);
            objArr[20] = Integer.valueOf(data.f436704u);
            objArr[21] = Integer.valueOf(data.f436705v);
            objArr[22] = Integer.valueOf(data.f436706w);
            objArr[23] = Long.valueOf(data.f436707x);
            objArr[24] = data.f436708y;
            objArr[25] = data.f436709z;
            String str3 = data.A;
            if (str3 == null) {
                str3 = "";
            }
            objArr[26] = str3;
            objArr[27] = Integer.valueOf(data.B);
            objArr[28] = Integer.valueOf(data.C);
            objArr[29] = data.D;
            objArr[30] = data.E;
            objArr[31] = Integer.valueOf(data.F);
            objArr[32] = Integer.valueOf(data.G);
            g0Var.c(24556, objArr);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[33];
        objArr2[0] = Integer.valueOf(i26);
        objArr2[1] = str2;
        objArr2[2] = Integer.valueOf(i19);
        objArr2[3] = Integer.valueOf(i18);
        objArr2[4] = Long.valueOf(j18);
        objArr2[5] = Long.valueOf(j17);
        objArr2[6] = Long.valueOf(j16);
        objArr2[7] = Integer.valueOf(i17);
        objArr2[8] = str;
        objArr2[9] = Integer.valueOf(i16);
        objArr2[10] = data.f436694k;
        objArr2[11] = Integer.valueOf(data.f436695l);
        objArr2[12] = data.f436696m;
        objArr2[13] = Long.valueOf(data.f436697n);
        objArr2[14] = Long.valueOf(data.f436698o);
        objArr2[15] = Long.valueOf(data.f436699p);
        objArr2[16] = data.f436700q;
        objArr2[17] = data.f436701r;
        objArr2[18] = Integer.valueOf(data.f436702s);
        objArr2[19] = Integer.valueOf(data.f436703t);
        objArr2[20] = Integer.valueOf(data.f436704u);
        objArr2[21] = Integer.valueOf(data.f436705v);
        objArr2[22] = Integer.valueOf(data.f436706w);
        objArr2[23] = Long.valueOf(data.f436707x);
        objArr2[24] = data.f436708y;
        objArr2[25] = data.f436709z;
        String str4 = data.A;
        if (str4 == null) {
            str4 = "";
        }
        objArr2[26] = str4;
        objArr2[27] = Integer.valueOf(data.B);
        objArr2[28] = Integer.valueOf(data.C);
        objArr2[29] = data.D;
        objArr2[30] = data.E;
        objArr2[31] = Integer.valueOf(data.F);
        objArr2[32] = Integer.valueOf(data.G);
        if (!rl3.a.f346852a) {
            g0Var2.G(24556, false, false, objArr2);
        } else {
            boolean z16 = rl3.a.f346853b;
            g0Var2.G(24556, z16, z16, objArr2);
        }
    }
}
