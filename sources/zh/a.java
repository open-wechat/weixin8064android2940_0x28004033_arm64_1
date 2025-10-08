package zh;

import ai.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ub.c;
import ub.d;
import ub.e;
import ub.g;
import ub.j;
import ub.m;
import wb.n;
import wb.s;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final u0 f444764a;

    public a(String str, u0 u0Var) {
        this.f444764a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f7  */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ai.a a(long r33, ub.m r35, ub.j r36) {
        /*
            Method dump skipped, instructions count: 1620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zh.a.a(long, ub.m, ub.j):ai.a");
    }

    public final j b(String str, m mVar) throws NoSuchMethodException, SecurityException {
        e eVarC = mVar.c("com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo");
        if (eVarC == null) {
            throw new IllegalStateException("Unabled to find destroy activity info class with name: com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo");
        }
        ArrayList arrayList = new ArrayList();
        n nVar = eVarC.f371708q;
        int i16 = nVar.f390277d;
        Object[] objArr = new Object[i16];
        Object[] objArr2 = nVar.f390294i;
        int length = objArr2.length;
        int i17 = 0;
        while (true) {
            int i18 = length - 1;
            if (length <= 0) {
                break;
            }
            if (n.r(objArr2, i18)) {
                int i19 = i17 + 1;
                Object obj = objArr2[i18];
                if (obj == s.f390304o) {
                    obj = null;
                }
                objArr[i17] = obj;
                i17 = i19;
            }
            length = i18;
        }
        int size = 0;
        for (int i26 = 0; i26 < i16; i26++) {
            size += ((ArrayList) ((d) objArr[i26]).f371701a).size();
        }
        ArrayList arrayList2 = new ArrayList(size);
        int i27 = nVar.f390277d;
        int[] iArr = new int[i27];
        int[] iArr2 = nVar.f390295m;
        Object[] objArr3 = nVar.f390294i;
        int length2 = iArr2.length;
        int i28 = 0;
        while (true) {
            int i29 = length2 - 1;
            if (length2 <= 0) {
                break;
            }
            if (n.r(objArr3, i29)) {
                iArr[i28] = iArr2[i29];
                i28++;
            }
            length2 = i29;
        }
        for (int i36 = 0; i36 < i27; i36++) {
            d dVar = (d) nVar.get(iArr[i36]);
            arrayList2.addAll(dVar == null ? new ArrayList(0) : dVar.f371701a);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            Set set = g.f371712a;
            List listM = ((c) jVar).m();
            String strA = g.a(g.b(listM, "mKey"));
            if (strA.equals(str)) {
                j jVar2 = (j) g.b(listM, "mActivityRef");
                if (jVar2 != null) {
                    return (j) g.b(((c) jVar2).m(), "referent");
                }
            } else {
                arrayList.add(strA);
            }
        }
        throw new IllegalStateException("Could not find weak reference with key " + str + " in " + arrayList);
    }
}
