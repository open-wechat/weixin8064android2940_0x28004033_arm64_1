package yw1;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kw1.i;
import rg0.j1;
import tq4.lf;
import vn.q;
import wq4.ge0;
import wq4.t75;
import wq4.u75;

/* loaded from: classes8.dex */
public class a implements c {

    /* renamed from: a */
    public final b f440073a = new b();

    /* renamed from: b */
    public long f440074b;

    /* renamed from: c */
    public long f440075c;

    public a() {
        r4 r4VarE = i.e();
        if (r4VarE != null) {
            this.f440074b = r4VarE.getLong("mmkv_key_realtime_report_period", 0L);
            this.f440075c = r4VarE.getLong("mmkv_key_realtime_report_lasttime", 0L);
        }
    }

    public static void d(int i16, String str, final h3 h3Var) {
        l lVar = new l();
        lVar.f66574a = new t75();
        lVar.f66575b = new u75();
        lVar.f66576c = "/cgi-bin/micromsg-bin/rtkvreport";
        lVar.f66577d = 716;
        o oVarA = lVar.a();
        final t75 t75Var = (t75) oVarA.f66620a.f66594a;
        t75Var.f410539d = lf.f366622c;
        t75Var.f410540e = lf.f366621b;
        t75Var.f410541f = lf.f366624e;
        t75Var.f410542g = q.f384897f;
        t75Var.f410543h = k2.d();
        t75Var.f410544i = i16;
        t75Var.f410545m = str;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        c3.d(oVarA, new h3(jCurrentTimeMillis, t75Var, h3Var) { // from class: yw1.a$$c

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ t75 f440080d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ h3 f440081e;

            {
                this.f440080d = t75Var;
                this.f440081e = h3Var;
            }

            @Override // com.tencent.mm.modelbase.h3
            public final int callback(int i17, int i18, String str2, o oVar, n1 n1Var) {
                boolean z16 = x8.f182599a;
                System.currentTimeMillis();
                String str3 = this.f440080d.f410545m;
                h3 h3Var2 = this.f440081e;
                if (h3Var2 != null) {
                    return h3Var2.callback(i17, i18, str2, oVar, n1Var);
                }
                return 0;
            }
        }, false);
    }

    public static String f(List list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (i16 < list.size() - 1) {
                sb6.append((String) list.get(i16));
                sb6.append(",");
            } else {
                sb6.append((String) list.get(i16));
            }
        }
        return sb6.toString();
    }

    public void a() {
        ArrayList<ge0> arrayList;
        String[] strArrB;
        this.f440073a.getClass();
        r4 r4VarF = i.f();
        boolean zH = false;
        if (r4VarF == null || (strArrB = r4VarF.b()) == null || strArrB.length <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str : strArrB) {
                byte[] bArrJ = r4VarF.j(str);
                if (bArrJ != null && bArrJ.length > 0) {
                    ge0 ge0Var = new ge0();
                    try {
                        ge0Var.parseFrom(bArrJ);
                        arrayList.add(ge0Var);
                    } catch (Exception e16) {
                        m2.e("EdgeComputingRtReportCache", "[EdgeComputingRtReportCache] read parse realtimeReportItem throw Exception : " + e16.getMessage(), null);
                    }
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f440075c < this.f440074b * 1000) {
            m2.j("EdgeComputingReporter", "report realtimeReport reportPeriod : " + this.f440074b + ", distance : " + (jCurrentTimeMillis - this.f440075c), null);
            return;
        }
        if (arrayList.size() > 0 && a3.q()) {
            zH = j1.d().h(new ow1.a(arrayList, this), 0);
        }
        if (!zH) {
            if (arrayList.size() > 0) {
                for (ge0 ge0Var2 : arrayList) {
                    LinkedList linkedList = ge0Var2.f399842f;
                    if (linkedList != null && linkedList.size() > 0) {
                        Iterator it = ge0Var2.f399842f.iterator();
                        while (it.hasNext()) {
                            g0.INSTANCE.kvStat(ge0Var2.f399841e, (String) it.next());
                        }
                    }
                }
            }
            m2.e("EdgeComputingReporter", "report realtimeReport fail!", null);
        }
        r4 r4VarE = i.e();
        if (r4VarE != null) {
            r4VarE.putLong("mmkv_key_realtime_report_lasttime", jCurrentTimeMillis);
        }
        this.f440075c = jCurrentTimeMillis;
        r4 r4VarF2 = i.f();
        if (r4VarF2 != null) {
            r4VarF2.d();
            if (r4VarF2.T() >= 3145728) {
                r4VarF2.V();
            }
        }
        xw1.a.d(1);
    }

    public void b(String str, int i16, List list) {
        int i17;
        String strValueOf;
        String str2;
        if (ym5.l.e(str) || i16 <= 0 || list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            vw1.b bVar = (vw1.b) it.next();
            if (bVar == null) {
                return;
            }
            while (true) {
                i17 = bVar.f387022a;
                strValueOf = "";
                if (i17 <= i18) {
                    break;
                }
                arrayList.add("");
                i18++;
            }
            if (i17 >= i18) {
                int i19 = bVar.f387023b;
                if (i19 == 2) {
                    strValueOf = String.valueOf(bVar.f387026e);
                } else if (i19 == 1) {
                    strValueOf = String.valueOf(bVar.f387025d);
                } else if (i19 == 0 && (str2 = bVar.f387027f) != null) {
                    strValueOf = str2;
                }
                if (strValueOf.contains(",")) {
                    strValueOf = strValueOf.replace(",", "\\$");
                }
                arrayList.add(strValueOf);
                i18++;
            }
        }
        this.f440073a.a(str, i16, f(arrayList));
    }

    public void c(int i16, List list) {
        int i17;
        String strValueOf;
        String str;
        if (list == null || list.size() <= 0 || i16 <= 0) {
            return;
        }
        m2.j("EdgeComputingReporter", "[EdgeComputingReporter] kvReportFieldData logID : " + i16, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            vw1.b bVar = (vw1.b) it.next();
            if (bVar == null) {
                return;
            }
            while (true) {
                i17 = bVar.f387022a;
                strValueOf = "";
                if (i17 <= i18) {
                    break;
                }
                arrayList.add("");
                i18++;
            }
            if (i17 >= i18) {
                int i19 = bVar.f387023b;
                if (i19 == 2) {
                    strValueOf = String.valueOf(bVar.f387026e);
                } else if (i19 == 1) {
                    strValueOf = String.valueOf(bVar.f387025d);
                } else if (i19 == 0 && (str = bVar.f387027f) != null) {
                    strValueOf = str;
                }
                if (strValueOf.contains(",")) {
                    strValueOf = strValueOf.replace(",", "\\$");
                }
                arrayList.add(strValueOf);
                i18++;
            }
        }
        g0.INSTANCE.p(i16, f(arrayList), false, false, true);
    }

    public void e(final int i16, List list) {
        int i17;
        String strValueOf;
        String str;
        if (list == null || list.size() <= 0 || i16 <= 0) {
            return;
        }
        m2.j("EdgeComputingReporter", "[EdgeComputingReporter] rtKVReportFieldData logID : " + i16, null);
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            vw1.b bVar = (vw1.b) it.next();
            if (bVar == null) {
                return;
            }
            while (true) {
                i17 = bVar.f387022a;
                strValueOf = "";
                if (i17 <= i18) {
                    break;
                }
                arrayList.add("");
                i18++;
            }
            if (i17 >= i18) {
                int i19 = bVar.f387023b;
                if (i19 == 2) {
                    strValueOf = String.valueOf(bVar.f387026e);
                } else if (i19 == 1) {
                    strValueOf = String.valueOf(bVar.f387025d);
                } else if (i19 == 0 && (str = bVar.f387027f) != null) {
                    strValueOf = str;
                }
                if (strValueOf.contains(",")) {
                    strValueOf = strValueOf.replace(",", "\\$");
                }
                arrayList.add(strValueOf);
                i18++;
            }
        }
        d(i16, f(arrayList), new h3() { // from class: yw1.a$$b
            @Override // com.tencent.mm.modelbase.h3
            public final int callback(int i26, int i27, String str2, o oVar, n1 n1Var) {
                int i28 = i16;
                if (i26 == 0 && i27 == 0) {
                    return 0;
                }
                g0.INSTANCE.p(i28, a.f(arrayList), false, false, true);
                return 0;
            }
        });
    }
}
