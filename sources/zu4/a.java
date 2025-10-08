package zu4;

import com.tencent.mm.storage.e2;
import gl.v1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import lt4.d0;
import lt4.g0;
import rg0.j1;

/* loaded from: classes.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        d0 d0VarI = v1.M.i();
        d0VarI.f300465d = v1.P.l(usernameList);
        g0 g0VarA = d0VarI.a();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (e2 e2Var : g0VarA.k(j1.u().f345459f, e2.class)) {
            String field_chatroomname = e2Var.field_chatroomname;
            kotlin.jvm.internal.o.f(field_chatroomname, "field_chatroomname");
            map.put(field_chatroomname, e2Var);
        }
        Iterator it = usernameList.iterator();
        while (it.hasNext()) {
            e2 e2Var2 = (e2) map.get((String) it.next());
            if (e2Var2 != null) {
                arrayList.add(e2Var2);
            }
        }
        return arrayList;
    }
}
