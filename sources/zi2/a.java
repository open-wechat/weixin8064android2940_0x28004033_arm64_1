package zi2;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import wq4.ni2;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f445003a = new a();

    public final ni2 a(ni2 ni2Var) {
        if (ni2Var != null) {
            return ni2Var;
        }
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_LAST_PRELOAD_INFO_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        byte[] bArrH = x8.h((String) objM);
        StringBuilder sb6 = new StringBuilder("[buildPreloadInfo] buffer isEmpty? ");
        sb6.append(bArrH.length == 0);
        m2.j("Finder.PreloadTransform", sb6.toString(), null);
        if (bArrH.length == 0) {
            return new ni2();
        }
        ni2 ni2Var2 = new ni2();
        ni2Var2.parseFrom(bArrH);
        return ni2Var2;
    }

    public final void b(ni2 ni2Var, List list, int i16) {
        String str;
        kotlin.jvm.internal.o.g(list, "list");
        StringBuilder sb6 = new StringBuilder("[transform] info=");
        if (ni2Var != null) {
            str = "[preloadId=" + ni2Var.getLong(0) + " hotFeed=" + ni2Var.getList(2).size() + ']';
        } else {
            str = null;
        }
        sb6.append(str);
        sb6.append(" list=");
        sb6.append(list.size());
        sb6.append(" source=");
        sb6.append(i16);
        m2.j("Finder.PreloadTransform", sb6.toString(), null);
        l lVarQd = ((w6) n0.c(w6.class)).Qd();
        ni2 ni2VarA = a(ni2Var);
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (objectDesc != null && objectDesc.getMediaType() == 4) {
                map.put(Long.valueOf(finderObject.getId()), finderObject);
            }
        }
        lVarQd.y(ni2VarA, map);
    }
}
