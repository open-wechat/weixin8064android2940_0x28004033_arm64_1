package zj3;

import ah0.v;
import android.view.View;
import c75.p;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import fj2.g0;
import fj2.r;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.o;
import y00.r0;

/* loaded from: classes2.dex */
public final class a extends p {
    @Override // c75.p
    public float a(View view) {
        o.g(view, "view");
        return 0.1f;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        AudioCacheInfo audioCacheInfo;
        FinderObject finderObject;
        o.g(recordsSet, "recordsSet");
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.j jVar = (c75.j) it.next();
            f fVar = f.f445285a;
            c75.c cVar = jVar.f20381a;
            bk3.g gVar = cVar instanceof bk3.g ? (bk3.g) cVar : null;
            if (gVar != null && (audioCacheInfo = gVar.f16837d) != null && (finderObject = audioCacheInfo.f146513y) != null) {
                m2.j("MusicCacheManager", "[onVideoExposeEnd]", null);
                r0 r0Var = f.f445290f;
                if (r0Var != null) {
                    long id6 = finderObject.getId();
                    v.t(id6);
                    g0 g0Var = ((dj2.f) r0Var).f211919c;
                    g0Var.getClass();
                    g0Var.j("cancel", new r(g0Var, id6, "itemExposeEnd"));
                }
            }
        }
    }

    @Override // c75.p
    public void c(c75.j item) {
        AudioCacheInfo audioCacheInfo;
        FinderObject finderObject;
        o.g(item, "item");
        f fVar = f.f445285a;
        c75.c cVar = item.f20381a;
        bk3.g gVar = cVar instanceof bk3.g ? (bk3.g) cVar : null;
        if (gVar == null || (audioCacheInfo = gVar.f16837d) == null || (finderObject = audioCacheInfo.f146513y) == null) {
            return;
        }
        m2.j("MusicCacheManager", "[onVideoExposeStart]", null);
        r0 r0Var = f.f445290f;
        if (r0Var != null) {
            ((dj2.f) r0Var).e(t.f214868a.p(FinderItem.Companion.a(finderObject, 0)));
        }
    }
}
