package z84;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingDiscoverRedDotSyncDisable;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import java.util.concurrent.CopyOnWriteArraySet;
import pa0.z2;
import u01.v0;
import u01.w0;
import u01.x0;
import urgen.ur_C563.UR_379F;
import vj.q8;
import z20.e;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a */
    public static final c f442847a = new c();

    /* renamed from: b */
    public static final CopyOnWriteArraySet f442848b;

    /* renamed from: c */
    public static w0 f442849c;

    static {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.add(new b());
        f442848b = copyOnWriteArraySet;
        e eVar = (e) n0.c(e.class);
        w84.a aVar = new w84.a();
        ((b30.a) eVar).getClass();
        v0.f368756a.add(aVar);
        ((b30.a) ((e) n0.c(e.class))).da();
    }

    public final w0 a() {
        if (f442849c == null) {
            w0 w0VarAa = ((b30.a) ((e) n0.c(e.class))).aa();
            StringBuilder sb6 = new StringBuilder("reddotSyncManager: ");
            sb6.append(w0VarAa != null ? Integer.valueOf(w0VarAa.hashCode()) : null);
            m2.j("MicroMsg.TingSyncExtension", sb6.toString(), null);
            f442849c = w0VarAa;
        }
        return f442849c;
    }

    public final boolean b() {
        ((z2) ((q8) n0.c(q8.class))).getClass();
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingDiscoverRedDotSyncDisable()) == 1;
        if (z16) {
            m2.j("MicroMsg.TingEntryConfigService", "disableTingDiscoverEntryRedDotSync", null);
        }
        if (!z16) {
            return ((z2) ((q8) n0.c(q8.class))).Ca();
        }
        w0 w0VarA = a();
        if (w0VarA != null) {
            UR_379F.UR_434A(((x0) w0VarA).getCppPointer(), 10);
        }
        return false;
    }
}
