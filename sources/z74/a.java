package z74;

import android.os.Looper;
import b94.t2;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import dl.ik;
import f74.u4;
import f74.v4;
import gf5.ec0;
import gf5.jc0;
import gf5.kb0;

/* loaded from: classes9.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final synchronized b0 a(g74.a tingBizType, t2 t2Var) {
        b0 b0Var;
        BaseObjectDef baseObjectDefJ0;
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        b0Var = new b0(tingBizType, t2Var);
        m2.j("MicroMsg.TingPlayerManager", "Ting-Trace createPlayer tingBizType: " + tingBizType + ", id:" + b0Var.r0(), null);
        if (tingBizType == g74.a.f236588e && (baseObjectDefJ0 = b0Var.j0()) != null) {
            ec0 ec0Var = new ec0();
            ec0Var.f239631d = true;
            ec0Var.f239635h[1] = true;
            ((do5.n) baseObjectDefJ0).r1(ec0Var);
        }
        return b0Var;
    }

    public final void b(kb0 tingItem, int i16) {
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        if (i16 == 14 || i16 == 13) {
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            ik ikVar = musicPlayerEvent.f51857g;
            ikVar.f213155a = i16;
            ikVar.f213156b = v4.j(tingItem);
            if (u4.h(tingItem)) {
                ikVar.f213163i = tingItem.d().m().getAppId();
                ikVar.f213156b.f272607d = 11;
            }
            ikVar.f213159e = "";
            ikVar.f213156b.U = true;
            musicPlayerEvent.b(Looper.getMainLooper());
            b.f442415c = true;
        }
    }

    public final void c(kb0 tingItem, long j16, int i16, jc0 jc0Var) {
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = i16;
        if (i16 == 2) {
            boolean z16 = b.f442415c;
            b.f442415c = false;
            ikVar.f213162h = z16;
            ikVar.f213161g = jc0Var != null ? jc0Var.f241299e : 0;
        }
        ikVar.f213156b = v4.j(tingItem);
        if (u4.h(tingItem)) {
            ikVar.f213163i = tingItem.d().m().getAppId();
            ikVar.f213156b.f272607d = 11;
        }
        ikVar.f213159e = "";
        ikVar.f213158d = j16;
        musicPlayerEvent.b(Looper.getMainLooper());
    }
}
