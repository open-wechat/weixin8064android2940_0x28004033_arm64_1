package zu2;

import bv4.n0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import vt2.s1;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f447572a = new i();

    public final void a(String packageName) {
        j jVarBa = ((p1) ((s1) n0.c(s1.class))).Ba();
        jVarBa.getClass();
        o.g(packageName, "packageName");
        m2.j("MicroMsg.GameResourceDownloadStorage", "updateDownloadTaskFinishedTime, packageName:".concat(packageName), null);
        a aVarG0 = jVarBa.G0(packageName);
        if (aVarG0 != null) {
            aVarG0.field_finishDownloadTime = x8.i1();
            jVarBa.update(aVarG0, new String[0]);
        }
        g.f447568a.f(packageName);
    }
}
