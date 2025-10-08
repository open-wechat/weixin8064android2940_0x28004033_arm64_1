package yr1;

import bv4.n0;
import com.tencent.mm.plugin.datareport.sample.CgiReportDebugUI;
import ph5.b1;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f438933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CgiReportDebugUI f438934e;

    public b(int i16, CgiReportDebugUI cgiReportDebugUI) {
        this.f438933d = i16;
        this.f438934e = cgiReportDebugUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        for (int i16 = 0; i16 < this.f438933d; i16++) {
            Thread.sleep(100L);
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            ((kq1.a) vVar).Qb("garencliu_test", null, b1.d(new oh5.l("testCnt", Integer.valueOf(i16))), 3, this.f438934e.i);
        }
    }
}
