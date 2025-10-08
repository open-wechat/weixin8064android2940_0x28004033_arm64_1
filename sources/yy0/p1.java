package yy0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class p1 {
    public p1(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public final boolean a(String expt) {
        kotlin.jvm.internal.o.g(expt, "expt");
        boolean z16 = true;
        ?? r06 = (((xw.l) ((bo.f) bv4.n0.c(bo.f.class))).f427943e || nl.o.a()) ? 1 : 0;
        if (qy1.d.g().i(expt, r06, false, false) != 1) {
            int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
            if (!((i16 == 788529167 || i16 == 788529166) || vs4.c.a())) {
                z16 = false;
            }
        }
        m2.j("MicroMsg.NetThreadWorker", "enableThreadPool: " + z16 + ", expt=" + expt + ", def=" + ((boolean) r06), null);
        return z16;
    }
}
