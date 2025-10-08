package zh3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a0 f444905d;

    public l(a0 a0Var) {
        this.f444905d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f444905d.f444831m, "decode end after 1000, isFinishEncode:" + this.f444905d.L, null);
        if (this.f444905d.L) {
            return;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEndWithFrameNumberCheckTimeout", null);
        g0.INSTANCE.B(986L, 91L, 1L);
        this.f444905d.f();
    }
}
