package yg;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;

/* loaded from: classes11.dex */
public class h0 implements a1 {

    /* renamed from: a */
    public final /* synthetic */ o2 f436396a;

    /* renamed from: b */
    public final /* synthetic */ i0 f436397b;

    public h0(i0 i0Var, o2 o2Var) {
        this.f436397b = i0Var;
        this.f436396a = o2Var;
    }

    @Override // yg.a1
    public long a(String str) {
        long jLongValue;
        long jLongValue2;
        bh.g gVar = (bh.g) this.f436396a.f436476c;
        if (str == null) {
            jLongValue2 = ((Long) gVar.f15854v.f436542a).longValue();
            jLongValue = ((Long) gVar.f15856w.f436542a).longValue();
        } else {
            i0 i0Var = this.f436397b;
            xg.f0 f0Var = i0Var.f436411a.f436432b.f436472d.f436319k;
            jLongValue = 0;
            if (f0Var == null) {
                return 0L;
            }
            String packageName = f0Var.d().getPackageName();
            if (FlattProperty.PROC_MM.equals(str)) {
                packageName = i0Var.f436411a.f436432b.f436472d.f436319k.d().getPackageName() + ":" + str;
            }
            x2 x2Var = (x2) gVar.f15853u0.get(packageName);
            x2 x2Var2 = (x2) gVar.f15855v0.get(packageName);
            jLongValue2 = x2Var == null ? 0L : ((Long) x2Var.f436542a).longValue();
            if (x2Var2 != null) {
                jLongValue = ((Long) x2Var2.f436542a).longValue();
            }
        }
        return jLongValue2 + jLongValue;
    }
}
