package y63;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public abstract class c {
    public static void a(a aVar) {
        m2.j("MicroMsg.VideoEditReporter", "[report-VideoEditCountData] %s", aVar.toString());
        g0.INSTANCE.c(14529, Integer.valueOf(aVar.f432383a), Integer.valueOf(aVar.f432384b));
    }

    public static void b(b bVar, String str) {
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[14];
        objArr[0] = Integer.valueOf(bVar.f432385a);
        objArr[1] = Integer.valueOf(bVar.f432386b ? 2 : 1);
        objArr[2] = Integer.valueOf(bVar.f432389e);
        objArr[3] = Integer.valueOf(bVar.f432390f);
        objArr[4] = Integer.valueOf(bVar.f432393i);
        objArr[5] = Boolean.valueOf(bVar.f432391g);
        objArr[6] = Integer.valueOf(bVar.f432392h);
        objArr[7] = Integer.valueOf(bVar.f432387c);
        objArr[8] = Integer.valueOf(bVar.f432388d);
        objArr[9] = Integer.valueOf(bVar.f432394j);
        objArr[10] = 0;
        objArr[11] = Integer.valueOf(bVar.f432395k);
        objArr[12] = str;
        objArr[13] = Long.valueOf(x8.i1());
        g0Var.c(14362, objArr);
        m2.j("MicroMsg.VideoEditReporter", "[report-VideoEditDetailData] %s", bVar.toString());
    }
}
