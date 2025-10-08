package zr;

import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import dl.ou;
import java.util.HashSet;

/* loaded from: classes8.dex */
public class t5 extends com.tencent.mm.sdk.event.n {
    public t5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ShouldShowAppBrandEntranceInFindMoreEvent shouldShowAppBrandEntranceInFindMoreEvent = (ShouldShowAppBrandEntranceInFindMoreEvent) iEvent;
        if (!rg0.j1.a()) {
            return false;
        }
        shouldShowAppBrandEntranceInFindMoreEvent.f52122h.f213787a = com.tencent.mm.plugin.appbrand.appusage.r0.d();
        if (shouldShowAppBrandEntranceInFindMoreEvent.f52121g.f213712a) {
            ou ouVar = shouldShowAppBrandEntranceInFindMoreEvent.f52122h;
            ouVar.f213788b = false;
            ouVar.f213789c = false;
            if (com.tencent.mm.plugin.appbrand.appusage.r0.e()) {
                ouVar.f213789c = true;
            } else {
                boolean zA = com.tencent.mm.plugin.appbrand.appusage.q2.a();
                com.tencent.mm.plugin.appbrand.appusage.i2 i2Var = com.tencent.mm.plugin.appbrand.appusage.i2.NONE;
                if (zA) {
                    int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_SHOWTYPE_INT, 0)).intValue();
                    com.tencent.mm.plugin.appbrand.appusage.i2[] i2VarArrValues = com.tencent.mm.plugin.appbrand.appusage.i2.values();
                    int length = i2VarArrValues.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length) {
                            break;
                        }
                        com.tencent.mm.plugin.appbrand.appusage.i2 i2Var2 = i2VarArrValues[i16];
                        if (i2Var2.f72058d == iIntValue) {
                            i2Var = i2Var2;
                            break;
                        }
                        i16++;
                    }
                }
                int iOrdinal = i2Var.ordinal();
                if (iOrdinal == 1) {
                    ouVar.f213788b = true;
                } else if (iOrdinal == 2) {
                    ouVar.f213789c = true;
                }
            }
            if (ouVar.f213788b || ouVar.f213789c) {
                com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
                if (rg0.j1.a()) {
                    com.tencent.mm.plugin.appbrand.appusage.p2 p2Var = com.tencent.mm.plugin.appbrand.appusage.p2.f72131a;
                    com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                    com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_HAS_REPORTED_SEE_RED_DOT_BOOLEAN;
                    if (!((Boolean) r2VarD.m(y2Var, Boolean.FALSE)).booleanValue()) {
                        p2Var.b((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING, ""), ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG, 0L)).longValue(), 0, p2Var.a());
                        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
                    }
                }
            }
            com.tencent.mm.plugin.appbrand.appusage.n2 n2Var = com.tencent.mm.plugin.appbrand.appusage.q2.f72140a;
            com.tencent.mm.plugin.appbrand.appusage.f2[] f2VarArr2 = com.tencent.mm.plugin.appbrand.appusage.f2.f72023d;
            if (rg0.j1.a() && com.tencent.mm.modelbase.c3.c()) {
                long jI1 = x8.i1();
                long jLongValue = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_END_TIME_SECOND_LONG, 0L)).longValue();
                long jLongValue2 = ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_FREQUENCY_SECOND_LONG, Long.valueOf(Database.DictDefaultMatchValue))).longValue();
                com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_LOCATION_REPORT_LAST_TIME_SECOND_LONG;
                long jLongValue3 = ((Long) r2VarD2.m(y2Var2, 0L)).longValue() + jLongValue2;
                if (jLongValue3 > 0 && jI1 < jLongValue && jI1 >= jLongValue3) {
                    ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                    ru0.p pVarD = ru0.p.d();
                    com.tencent.mm.plugin.appbrand.appusage.m2 m2Var = new com.tencent.mm.plugin.appbrand.appusage.m2(n2Var);
                    ((HashSet) com.tencent.mm.plugin.appbrand.utils.s0.f85295a).add(m2Var);
                    pVarD.h(m2Var, true);
                    com.tencent.mm.plugin.report.service.c1.e(22, 10);
                    rg0.j1.u().d().x(y2Var2, Long.valueOf(jI1));
                }
            }
            int i17 = com.tencent.mm.plugin.appbrand.appusage.r0.a(false) ? 1 : 2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - com.tencent.mm.plugin.appbrand.appusage.s0.f72150e >= 1000) {
                com.tencent.mm.plugin.appbrand.appusage.s0.f72151f = true;
            } else {
                com.tencent.mm.plugin.appbrand.appusage.s0.f72151f = false;
            }
            if (com.tencent.mm.plugin.appbrand.appusage.s0.f72151f) {
                com.tencent.mm.plugin.appbrand.appusage.s0.f72150e = jCurrentTimeMillis;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandEntranceReportLogic", "reportFindMorePageExposed", null);
                com.tencent.mm.plugin.appbrand.appusage.s0.b(1, 0, "", "", i17, 0);
            }
        }
        return true;
    }
}
