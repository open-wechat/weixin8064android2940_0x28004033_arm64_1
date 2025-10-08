package yi3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f437086a = new i();

    public final void a(boolean z16, int i16, int i17) {
        m2.j("MicroMsg.StoryRemuxIDKeyStat", "markStoryRemuxResult, isLocalCapture:" + z16 + ", bitrate:" + i16 + ", fps:" + i17, null);
        if (z16) {
            g0 g0Var = g0.INSTANCE;
            g0Var.B(986L, 56L, 1L);
            g0Var.B(986L, 60L, i16);
            g0Var.B(986L, 63L, i17);
            return;
        }
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.B(986L, 57L, 1L);
        g0Var2.B(986L, 66L, i16);
        g0Var2.B(986L, 69L, i17);
    }
}
