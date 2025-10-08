package yh4;

import com.tencent.mm.plugin.websearch.l0;
import com.tencent.mm.plugin.websearch.r0;
import com.tencent.mm.sdk.platformtools.m2;
import es2.x;
import fs2.u;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class e implements x {

    /* renamed from: d */
    public final /* synthetic */ f f436963d;

    public e(f fVar) {
        this.f436963d = fVar;
    }

    @Override // es2.x
    public void H0(u uVar) {
        j jVar;
        a aVar = (a) uVar.f233127b.f233043m;
        if (aVar == null || (jVar = (j) ((HashMap) this.f436963d.f436965b).remove(aVar)) == null) {
            return;
        }
        int i16 = uVar.f233128c;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            aVar.a(Collections.emptyList());
        } else if (i16 == 0) {
            List list = uVar.f233130e;
            if (list == null || list.size() == 0) {
                m2.j("FTSMatchContact", "local contact search size 0", null);
                l0 l0Var = (l0) jVar;
                r0 r0Var = l0Var.f171561d;
                r0Var.d(r0Var.f171602r, l0Var.f171558a, l0Var.f171559b, l0Var.f171560c);
                return;
            }
            aVar.a(uVar.f233130e);
        }
        l0 l0Var2 = (l0) jVar;
        r0 r0Var2 = l0Var2.f171561d;
        r0Var2.d(r0Var2.f171602r, l0Var2.f171558a, l0Var2.f171559b, l0Var2.f171560c);
    }
}
