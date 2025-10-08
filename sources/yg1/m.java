package yg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.mm.sdk.platformtools.p2;
import com.tencent.mm.xlog.app.XLogSetup;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m f436612d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p2 p2VarL = m2.l(2, 0, XLogSetup.cachePath, XLogSetup.logPath, "ROAM", 1);
        p2VarL.getClass();
        o2 o2Var = m2.f182329b;
        if (o2Var != null) {
            long j16 = p2VarL.f182418a;
            if (j16 != 0) {
                o2Var.setMaxAliveTime(j16, 518400L);
            }
        }
        return p2VarL;
    }
}
