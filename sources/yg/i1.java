package yg;

import com.tencent.matrix.batterycanary.monitor.feature.CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class i1 {
    public static f1 a(CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat) {
        f1 f1Var = new f1();
        f1Var.f436376e = new ArrayList(cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat.f33970d.size());
        Iterator it = cpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat.f33970d.iterator();
        while (it.hasNext()) {
            f1Var.f436376e.add(y2.a((long[]) it.next()));
        }
        return f1Var;
    }
}
