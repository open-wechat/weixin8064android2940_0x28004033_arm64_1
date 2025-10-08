package yg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class p0 implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f436479a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d2 f436480b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f436481c;

    public p0(c1 c1Var, k1 k1Var, d2 d2Var) {
        this.f436481c = c1Var;
        this.f436479a = k1Var;
        this.f436480b = d2Var;
    }

    @Override // dh.u0
    public Object apply(Object obj) {
        x0 x0Var;
        boolean z16;
        c3 c3Var = (c3) obj;
        int[] iArrP = dh.m.p();
        c1 c1Var = this.f436481c;
        k1 k1Var = this.f436479a;
        if (k1Var != null && k1Var.y() && (x0Var = c1Var.f436323o) != null && x0Var.a(k1Var.f436425k)) {
            x0 x0Var2 = c1Var.f436323o;
            x0Var2.getClass();
            for (int i16 = 0; i16 < iArrP.length; i16++) {
                int i17 = iArrP[i16];
                int[] iArr = (int[]) x0Var2.f436536a.get(i16);
                int i18 = iArr[0];
                List list = x0Var2.f436537b;
                if (i17 < i18) {
                    int[] iArr2 = (int[]) ((ArrayList) list).get(i16);
                    iArr2[0] = iArr2[0] + 1;
                } else {
                    int i19 = 0;
                    while (true) {
                        if (i19 >= iArr.length) {
                            z16 = false;
                            break;
                        }
                        if (i17 <= iArr[i19]) {
                            int[] iArr3 = (int[]) ((ArrayList) list).get(i16);
                            iArr3[i19] = iArr3[i19] + 1;
                            z16 = true;
                            break;
                        }
                        i19++;
                    }
                    if (!z16 && i17 > iArr[iArr.length - 1]) {
                        int[] iArr4 = (int[]) ((ArrayList) list).get(i16);
                        int length = iArr.length - 1;
                        iArr4[length] = iArr4[length] + 1;
                    }
                }
            }
        }
        List list2 = this.f436480b.l(iArrP).f436528d.f436550a;
        vi.j.c("Matrix.battery.CompositeMonitors", c1Var.hashCode() + " #onSampling: " + c1Var.f436327s, new Object[0]);
        vi.j.c("Matrix.battery.CompositeMonitors", "onSampling " + c3Var.f436336g + " " + c3Var.f436330a + ", val = " + list2, new Object[0]);
        if (list2.isEmpty()) {
            return c3.f436329o;
        }
        Iterator it = list2.iterator();
        long jIntValue = 0;
        while (it.hasNext()) {
            jIntValue += ((Integer) ((x2) it.next()).f436542a).intValue();
        }
        return Long.valueOf(jIntValue);
    }
}
