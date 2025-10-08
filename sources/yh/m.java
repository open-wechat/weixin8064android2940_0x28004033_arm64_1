package yh;

import android.text.format.DateFormat;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import dh.t0;
import java.util.Iterator;
import java.util.List;
import nh.g1;
import nh.v0;
import nh.w0;
import nh.y1;
import yg.c1;
import yg.d3;
import yg.n3;
import yg.o2;

/* loaded from: classes11.dex */
public class m extends xg.t {
    @Override // xg.t
    public boolean b(o2 o2Var, c1 c1Var, xg.u uVar) {
        if (super.b(o2Var, c1Var, uVar)) {
            if (!(o2Var.f436476c instanceof JiffiesMonitorFeature$JiffiesSnapshot)) {
                return false;
            }
            uVar.c("dead_threads");
            d3 d3Var = o2Var.f436476c;
            uVar.h("cont", String.valueOf(((JiffiesMonitorFeature$JiffiesSnapshot) d3Var).f33977j.f436550a.size()));
            StringBuilder sb6 = new StringBuilder();
            if (nl.l.b()) {
                for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : ((JiffiesMonitorFeature$JiffiesSnapshot) d3Var).f33977j.f436550a) {
                    sb6.append(sb6.length() == 0 ? "" : ",");
                    sb6.append(threadJiffiesEntry.f33979c);
                    sb6.append("(");
                    sb6.append(threadJiffiesEntry.f33978b);
                    sb6.append(")");
                }
            } else {
                sb6.append("skip");
            }
            uVar.h("list", sb6.toString());
            return false;
        }
        d3 d3Var2 = o2Var.f436476c;
        boolean z16 = d3Var2 instanceof yg.f;
        long j16 = o2Var.f436477d;
        d3 d3Var3 = o2Var.f436476c;
        if (z16) {
            long jMax = Math.max(1L, j16 / 60000);
            long jLongValue = ((Long) ((yg.f) d3Var3).f436367g.f436542a).longValue() / jMax;
            if (jLongValue > 0) {
                CharSequence charSequence = DateFormat.format("HH:mm:ss", ((yg.f) o2Var.f436474a).f436366f);
                uVar.f423316a.append((Object) "|   -> (");
                uVar.f423316a.append((Object) (((yg.f) d3Var3).f436371k ? "-" : "~"));
                uVar.f423316a.append((Object) ",");
                uVar.f423316a.append(Integer.valueOf(((yg.f) d3Var3).f436368h));
                uVar.f423316a.append((Object) "-");
                uVar.f423316a.append(Integer.valueOf(((yg.f) d3Var3).f436369i));
                uVar.f423316a.append((Object) ",");
                uVar.f423316a.append((Object) charSequence);
                uVar.f423316a.append((Object) "-");
                uVar.f423316a.append(Long.valueOf(jMax));
                uVar.f423316a.append((Object) "min");
                uVar.f423316a.append((Object) ")");
                uVar.f423316a.append((Object) ((yg.f) d3Var3).f436365e);
                uVar.f423316a.append((Object) "(");
                uVar.f423316a.append(Integer.valueOf(((yg.f) d3Var3).f436364d));
                uVar.f423316a.append((Object) ")\t");
                uVar.f423316a.append(Long.valueOf(jLongValue));
                uVar.f423316a.append((Object) "/");
                uVar.f423316a.append(((yg.f) d3Var3).f436367g.f436542a);
                uVar.f423316a.append((Object) "\tjiffies");
                uVar.a("\n");
            }
            return true;
        }
        if (d3Var2 instanceof nh.j) {
            long jMax2 = Math.max(1L, j16 / 60000);
            long jLongValue2 = ((Long) ((nh.j) d3Var3).f311275d.f436542a).longValue() / jMax2;
            uVar.c("during");
            uVar.g(j16 + "(mls)\t" + jMax2 + "(min)");
            uVar.h("avgAlarmCount", String.valueOf(((Integer) ((nh.j) d3Var3).f311276e.f436542a).intValue() / jMax2));
            uVar.h("avgAddMsgCount", String.valueOf(jLongValue2));
            return true;
        }
        if (!(d3Var2 instanceof n3)) {
            return false;
        }
        long jMax3 = Math.max(1L, j16 / 60000);
        long jLongValue3 = ((Long) ((n3) d3Var3).f436460d.f436542a).longValue() / jMax3;
        long jLongValue4 = ((Long) ((n3) d3Var3).f436461e.f436542a).longValue() / jMax3;
        long jLongValue5 = ((Long) ((n3) d3Var3).f436464h.f436542a).longValue() / jMax3;
        long jLongValue6 = ((Long) ((n3) d3Var3).f436465i.f436542a).longValue() / jMax3;
        uVar.c("traffic");
        uVar.h("avgWifiRx", String.valueOf(jLongValue3));
        uVar.h("avgWifiTx", String.valueOf(jLongValue4));
        uVar.h("avgMobileRx", String.valueOf(jLongValue5));
        uVar.h("avgMobileTx", String.valueOf(jLongValue6));
        return true;
    }

    @Override // xg.t
    public void c(final c1 c1Var, final xg.u uVar) {
        super.c(c1Var, uVar);
        c1Var.x(y1.class, new t0() { // from class: yh.m$$a
            @Override // dh.t0
            public final void accept(Object obj) {
                m mVar = this.f436738a;
                mVar.getClass();
                c1 c1Var2 = c1Var;
                List listD = ((w0) c1Var2).D(y1.class);
                if (listD.isEmpty()) {
                    return;
                }
                String str = "thread_pool(" + listD.size() + ")";
                xg.u uVar2 = uVar;
                uVar2.b(str);
                mVar.d(listD, c1Var2, uVar2);
            }
        });
        c1Var.x(g1.class, new t0() { // from class: yh.m$$b
            @Override // dh.t0
            public final void accept(Object obj) {
                m mVar = this.f436741a;
                mVar.getClass();
                c1 c1Var2 = c1Var;
                List listD = ((w0) c1Var2).D(g1.class);
                if (listD.isEmpty()) {
                    return;
                }
                String str = "mm_handler(" + listD.size() + ")";
                xg.u uVar2 = uVar;
                uVar2.b(str);
                mVar.d(listD, c1Var2, uVar2);
            }
        });
        c1Var.x(v0.class, new t0() { // from class: yh.m$$c
            @Override // dh.t0
            public final void accept(Object obj) {
                m mVar = this.f436744a;
                mVar.getClass();
                c1 c1Var2 = c1Var;
                List listD = ((w0) c1Var2).D(v0.class);
                if (listD.isEmpty()) {
                    return;
                }
                String str = "ipc_pool(" + listD.size() + ")";
                xg.u uVar2 = uVar;
                uVar2.b(str);
                mVar.d(listD, c1Var2, uVar2);
            }
        });
        if (c1Var.t(nh.j.class) != null || c1Var.t(n3.class) != null) {
            uVar.b("extra_info");
            c1Var.u(nh.j.class, new t0() { // from class: yh.m$$d
                @Override // dh.t0
                public final void accept(Object obj) {
                    this.f436747a.b((o2) obj, c1Var, uVar);
                }
            });
            c1Var.u(n3.class, new t0() { // from class: yh.m$$e
                @Override // dh.t0
                public final void accept(Object obj) {
                    this.f436750a.b((o2) obj, c1Var, uVar);
                }
            });
        }
        final xg.b bVar = c1Var.f436320l;
        if (bVar != null) {
            ((w0) c1Var).p(new t0() { // from class: yh.m$$f
                @Override // dh.t0
                public final void accept(Object obj) {
                    List<o2> list = (List) obj;
                    if (list.isEmpty()) {
                        return;
                    }
                    Iterator it = list.iterator();
                    long jLongValue = 0;
                    while (it.hasNext()) {
                        jLongValue += ((Long) ((JiffiesMonitorFeature$JiffiesSnapshot) ((o2) it.next()).f436476c).f33974g.f436542a).longValue();
                    }
                    xg.b bVar2 = bVar;
                    long j16 = 10;
                    float fK = zg.c.k(jLongValue, bVar2.f423250n / 10);
                    xg.u uVar2 = uVar;
                    uVar2.b("all_pids");
                    StringBuilder sb6 = uVar2.f423316a;
                    sb6.append((Object) "|   -> TOP Thread\tpidNum=");
                    sb6.append(Integer.valueOf(list.size()));
                    sb6.append((Object) "\tcpuLoad=");
                    sb6.append((Object) zg.c.m(fK, 1));
                    sb6.append((Object) "%\tmin=");
                    sb6.append(Long.valueOf(bVar2.e()));
                    sb6.append((Object) "\n");
                    uVar2.a("|   -> TID\tLOAD \tSTATUS \tTHREAD_NAME \tJIFFY\n");
                    for (o2 o2Var : list) {
                        if (o2Var.b()) {
                            uVar2.a("|\n");
                            uVar2.c("Proc");
                            sb6.append((Object) "|   -> :");
                            JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshot = (JiffiesMonitorFeature$JiffiesSnapshot) o2Var.f436476c;
                            sb6.append((Object) jiffiesMonitorFeature$JiffiesSnapshot.f33973f);
                            sb6.append((Object) "\tpid=");
                            sb6.append(Integer.valueOf(jiffiesMonitorFeature$JiffiesSnapshot.f33971d));
                            sb6.append((Object) "\tload=");
                            sb6.append((Object) zg.c.m(zg.c.k(((Long) jiffiesMonitorFeature$JiffiesSnapshot.f33974g.f436542a).longValue(), bVar2.f423250n / j16), 1));
                            sb6.append((Object) "%\tmin=");
                            sb6.append(Long.valueOf(bVar2.e()));
                            uVar2.a("\n");
                            uVar2.c("Thread(" + jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a.size() + ")");
                            for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : jiffiesMonitorFeature$JiffiesSnapshot.f33975h.f436550a) {
                                long jLongValue2 = ((Long) threadJiffiesEntry.f436542a).longValue();
                                float fK2 = zg.c.k(jLongValue2, bVar2.f423250n / j16);
                                sb6.append((Object) "|   -> ");
                                sb6.append((Object) zg.c.l(String.valueOf(threadJiffiesEntry.f33978b), 5));
                                sb6.append((Object) "\t");
                                sb6.append((Object) zg.c.l(zg.c.m(fK2, 1), 4));
                                sb6.append((Object) "\t");
                                sb6.append((Object) (threadJiffiesEntry.f33980d ? "+" : "~"));
                                sb6.append((Object) "/");
                                sb6.append((Object) threadJiffiesEntry.f33981e);
                                sb6.append((Object) "\t");
                                sb6.append((Object) zg.c.l(threadJiffiesEntry.f33979c, 16));
                                sb6.append((Object) "\t");
                                sb6.append(Long.valueOf(jLongValue2));
                                sb6.append((Object) "\t");
                                uVar2.a("\n");
                                if (fK2 < 5.0f) {
                                    break;
                                } else {
                                    j16 = 10;
                                }
                            }
                        }
                        j16 = 10;
                    }
                }
            });
        }
    }

    public final void d(List list, c1 c1Var, xg.u uVar) {
        boolean z16 = false;
        boolean z17 = false;
        for (int i16 = 0; i16 < Math.min(list.size(), 10); i16++) {
            o2 o2Var = (o2) list.get(i16);
            b(o2Var, c1Var, uVar);
            if (!o2Var.b()) {
                z17 = true;
            }
            if (!z16 && ((Long) ((yg.f) o2Var.f436476c).f436367g.f436542a).longValue() / Math.max(1L, o2Var.f436477d / 60000) > Math.max(nh.d.f311213f, 1000L)) {
                z16 = true;
            }
        }
        uVar.a("|\t\t......\n");
        if (z16 || z17) {
            StringBuilder sb6 = uVar.f423316a;
            sb6.append((Object) "|  ");
            sb6.append((Object) (z16 ? " #overHeat" : ""));
            sb6.append((Object) (z17 ? " #invalid" : ""));
            uVar.a("\n");
        }
    }
}
