package zf1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import wk5.i0;

/* loaded from: classes14.dex */
public abstract class r {

    /* renamed from: a */
    public static q f444589a = q.f444585e;

    /* renamed from: b */
    public static o f444590b = o.f444574e;

    /* renamed from: c */
    public static final String f444591c = "session_id";

    /* renamed from: d */
    public static int f444592d;

    public static final void a(n action, p status, String extra) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(extra, "extra");
        b(action, status, extra, 0L, 0L, 0L, 0L);
    }

    public static final void b(n action, p status, String extra, long j16, long j17, long j18, long j19) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(extra, "extra");
        String strS = i0.s(extra, ',', ';', false, 4, null);
        g0 g0Var = g0.INSTANCE;
        Integer numValueOf = Integer.valueOf(f444589a.f444588d);
        Integer numValueOf2 = Integer.valueOf(f444590b.f444579d);
        int i16 = action.f444573d;
        Integer numValueOf3 = Integer.valueOf(i16);
        int i17 = status.f444584d;
        Integer numValueOf4 = Integer.valueOf(i17);
        Long lValueOf = Long.valueOf(j16);
        Long lValueOf2 = Long.valueOf(j17);
        String str = f444591c;
        g0Var.c(26824, numValueOf, numValueOf2, numValueOf3, numValueOf4, lValueOf, lValueOf2, str, Long.valueOf(j18), Long.valueOf(j19), strS, z.f182620e, z.f182616a, Integer.valueOf(f444592d));
        m2.j("Report26824", "report26824: type = %d, paired_device = %d, action = %d, status = %d, costTime = %d, size = %d, sessionId = %s, size2 = %d, size3 = %d, extra = %s, rev = %s, buildTag = %s, protocolVer = %d", Integer.valueOf(f444589a.f444588d), Integer.valueOf(f444590b.f444579d), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Long.valueOf(j17), str, Long.valueOf(j18), Long.valueOf(j19), strS, z.f182616a, z.f182620e, Integer.valueOf(f444592d));
    }
}
