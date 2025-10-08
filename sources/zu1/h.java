package zu1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes10.dex */
public final class h implements pj0.p {
    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        g gVar;
        m task = (m) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        List<g> list = j.f447499e;
        kotlin.jvm.internal.o.f(list, "access$getMixTasks$p(...)");
        synchronized (list) {
            gVar = null;
            for (g gVar2 : list) {
                if (gVar2.f447485b == task.f447505h) {
                    gVar = gVar2;
                }
            }
        }
        if (gVar != null) {
            j.f447499e.remove(gVar);
        }
        List list2 = j.f447499e;
        if (list2.isEmpty()) {
            ah0.v.T(1000L, j.f447498d);
        }
        m2.j("MicroMsg.EmojiMixManager", "onLoaderFin: " + status + ", " + list2.size(), null);
    }
}
