package y81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final g f432848a;

    /* renamed from: b, reason: collision with root package name */
    public List f432849b;

    /* renamed from: c, reason: collision with root package name */
    public final String f432850c;

    public m(g gVar, String str) {
        this.f432848a = gVar;
        this.f432850c = str;
    }

    public static m c(List list, String str) {
        m mVar;
        m mVar2 = new m(new k(), "");
        mVar2.a(new m((g) list.get(0), ""));
        HashMap map = new HashMap();
        for (int i16 = 1; i16 < list.size() - 1; i16++) {
            g gVar = (g) list.get(i16);
            int iB = gVar.b();
            if (iB <= 0) {
                int iC = gVar.c();
                m mVar3 = new m(gVar, "");
                mVar2.a(mVar3);
                map.put(Integer.valueOf(iC), mVar3);
            } else {
                m mVar4 = (m) map.get(Integer.valueOf(iB));
                if (mVar4 != null && (x8.K0(gVar.a()) || x8.K0(str) || str.equals(gVar.a()))) {
                    g gVar2 = mVar4.f432848a;
                    if (d(gVar2)) {
                        if (mVar4.f432849b == null) {
                            mVar4.f432849b = new ArrayList();
                        }
                        String str2 = gVar2.getType() == 3 ? "-" : ".";
                        String str3 = mVar4.f432850c;
                        mVar = new m(gVar, !x8.K0(str3) ? String.format("%s%s%d", str3, str2, Integer.valueOf(((ArrayList) mVar4.f432849b).size() + 1)) : String.format("%d", Integer.valueOf(((ArrayList) mVar4.f432849b).size() + 1)));
                        ((ArrayList) mVar4.f432849b).add(mVar);
                    } else {
                        mVar = null;
                        m2.e("StepNode", "addChild but not a node group", null);
                    }
                    if (d(gVar)) {
                        map.put(Integer.valueOf(gVar.c()), mVar);
                    }
                }
            }
        }
        mVar2.a(new m((g) list.get(list.size() - 1), ""));
        return mVar2;
    }

    public static boolean d(g gVar) {
        return gVar.getType() == 3 || gVar.getType() == 2;
    }

    public static void e(m mVar, l lVar) {
        if (mVar == null || lVar == null) {
            return;
        }
        lVar.a(mVar);
        List list = mVar.f432849b;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            e((m) list.get(i16), lVar);
        }
    }

    public void a(m mVar) {
        if (!d(this.f432848a)) {
            m2.e("StepNode", "addChild but not a node group", null);
            return;
        }
        if (this.f432849b == null) {
            this.f432849b = new ArrayList();
        }
        this.f432849b.add(mVar);
    }

    public a b() {
        g gVar = this.f432848a;
        if (gVar instanceof a) {
            return (a) gVar;
        }
        return null;
    }
}
