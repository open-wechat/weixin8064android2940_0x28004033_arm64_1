package yg;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$UidJiffiesSnapshot;

/* loaded from: classes11.dex */
public class j0 implements a1 {

    /* renamed from: a */
    public final /* synthetic */ o2 f436413a;

    public j0(k0 k0Var, o2 o2Var) {
        this.f436413a = o2Var;
    }

    @Override // yg.a1
    public long a(String str) {
        long jLongValue;
        o2 o2Var = this.f436413a;
        if (str != null) {
            for (o2 o2Var2 : ((JiffiesMonitorFeature$UidJiffiesSnapshot) o2Var.f436476c).f33997f) {
                if (((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33973f.equals(str)) {
                    jLongValue = ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) o2Var2.f436476c).f33974g.f436542a).longValue();
                }
            }
            return 0L;
        }
        jLongValue = ((Long) ((JiffiesMonitorFeature$UidJiffiesSnapshot) o2Var.f436476c).f33995d.f436542a).longValue();
        return jLongValue * 10;
    }
}
