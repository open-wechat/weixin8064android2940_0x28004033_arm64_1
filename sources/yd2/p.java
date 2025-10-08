package yd2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import ph5.p0;
import wq4.em;
import wq4.kg1;
import wq4.xa1;
import wq4.yl;

/* loaded from: classes3.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public static j0 a(p pVar, yl ylVar, String str, int i16, Object obj) {
        List listT;
        String string;
        String str2 = (i16 & 1) != 0 ? null : str;
        pVar.getClass();
        kotlin.jvm.internal.o.g(ylVar, "<this>");
        ArrayList arrayList = new ArrayList();
        LinkedList<em> linkedList = ylVar.f415307g;
        if (linkedList != null) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (em emVar : linkedList) {
                p pVar2 = h0.f434904i;
                kotlin.jvm.internal.o.d(emVar);
                xa1 xa1Var = emVar.f398283d;
                c cVarB = xa1Var != null ? pVar2.b(xa1Var) : null;
                if (cVarB != null) {
                    cVarB.f434883d = emVar.f398284e;
                }
                if (cVarB != null) {
                    cVarB.f434885f = emVar.f398285f;
                }
                if (cVarB != null) {
                    cVarB.f434886g = emVar.f398286g;
                }
                if (cVarB != null) {
                    cVarB.f434887h = emVar.f398287h;
                }
                arrayList2.add(cVarB);
            }
            listT = ph5.n0.T(arrayList2);
        } else {
            listT = p0.f327427d;
        }
        arrayList.addAll(listT);
        kg1 kg1Var = ylVar.f415304d;
        if (kg1Var == null || (string = kg1Var.getString(1)) == null) {
            string = "";
        }
        return new j0(string, arrayList, ylVar.f415308h, ylVar, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final yd2.c b(wq4.xa1 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            r0 = 1
            int r0 = r4.getInteger(r0)
            r1 = 20002(0x4e22, float:2.8029E-41)
            r2 = 0
            if (r0 == r1) goto L33
            r1 = 20032(0x4e40, float:2.8071E-41)
            if (r0 == r1) goto L2d
            r1 = 20057(0x4e59, float:2.8106E-41)
            if (r0 == r1) goto L27
            r1 = 20034(0x4e42, float:2.8074E-41)
            if (r0 == r1) goto L2d
            r1 = 20035(0x4e43, float:2.8075E-41)
            if (r0 == r1) goto L21
            r4 = 0
            goto L39
        L21:
            yd2.l0 r0 = new yd2.l0
            r0.<init>(r2, r4)
            goto L38
        L27:
            yd2.o0 r0 = new yd2.o0
            r0.<init>(r2, r4)
            goto L38
        L2d:
            yd2.b r0 = new yd2.b
            r0.<init>(r2, r4)
            goto L38
        L33:
            yd2.m0 r0 = new yd2.m0
            r0.<init>(r2, r4)
        L38:
            r4 = r0
        L39:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: yd2.p.b(wq4.xa1):yd2.c");
    }
}
