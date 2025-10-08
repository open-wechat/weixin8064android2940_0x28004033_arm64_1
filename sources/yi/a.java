package yi;

import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public final class a extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public cn4.e f436996b;

    @Override // rn0.h
    public rn0.h a() {
        a aVar = new a();
        aVar.f436996b = this.f436996b;
        return aVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        String strA;
        String strA2;
        String strP;
        String strR;
        String strS;
        if (this.f436996b == null) {
            return;
        }
        if (sb6 != null) {
            sb6.append("<ecsInfo>");
        }
        String str2 = "";
        if (sb6 != null) {
            StringBuilder sb7 = new StringBuilder("<cardType>");
            cn4.e eVar = this.f436996b;
            sb7.append(eVar != null ? Integer.valueOf(eVar.o()) : "");
            sb7.append("</cardType>");
            sb6.append(sb7.toString());
        }
        cn4.e eVar2 = this.f436996b;
        if (eVar2 != null && (strS = eVar2.s()) != null && sb6 != null) {
            sb6.append("<realAppId>" + x8.p(strS) + "</realAppId>");
        }
        cn4.e eVar3 = this.f436996b;
        if ((eVar3 != null ? eVar3.k() : 0L) > 0 && sb6 != null) {
            StringBuilder sb8 = new StringBuilder("<activityId>");
            cn4.e eVar4 = this.f436996b;
            sb8.append(eVar4 != null ? eVar4.k() : 0L);
            sb8.append("</activityId>");
            sb6.append(sb8.toString());
        }
        cn4.e eVar5 = this.f436996b;
        if ((eVar5 != null ? eVar5.m() : 0L) > 0 && sb6 != null) {
            StringBuilder sb9 = new StringBuilder("<bulkId>");
            cn4.e eVar6 = this.f436996b;
            sb9.append(eVar6 != null ? eVar6.m() : 0L);
            sb9.append("</bulkId>");
            sb6.append(sb9.toString());
        }
        cn4.e eVar7 = this.f436996b;
        if (eVar7 != null && (strR = eVar7.r()) != null && !x8.K0(strR) && sb6 != null) {
            sb6.append("<ecsJumpInfoBase64>" + x8.p(strR) + "</ecsJumpInfoBase64>");
        }
        cn4.e eVar8 = this.f436996b;
        if (eVar8 != null && (strP = eVar8.p()) != null && !x8.K0(strP) && sb6 != null) {
            sb6.append("<ecmsgsignature>" + x8.p(strP) + "</ecmsgsignature>");
        }
        cn4.e eVar9 = this.f436996b;
        boolean z16 = false;
        if (eVar9 != null && (strA2 = eVar9.a()) != null) {
            if (strA2.length() > 0) {
                z16 = true;
            }
        }
        if (z16 && sb6 != null) {
            StringBuilder sb10 = new StringBuilder("<sceneNote>");
            cn4.e eVar10 = this.f436996b;
            if (eVar10 != null && (strA = eVar10.a()) != null) {
                str2 = strA;
            }
            sb10.append(x8.p(str2));
            sb10.append("</sceneNote>");
            sb6.append(sb10.toString());
        }
        if (sb6 != null) {
            sb6.append("</ecsInfo>");
        }
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (map == null || (str = (String) map.get(".msg.appmsg.ecsInfo.cardType")) == null) {
            str = "0";
        }
        int iO = x8.O(str, 0);
        if (iO > 0) {
            cn4.e eVar = new cn4.e();
            eVar.x(iO);
            if (map != null && (str7 = (String) map.get(".msg.appmsg.ecsInfo.realAppId")) != null) {
                String strU1 = x8.U1(str7);
                kotlin.jvm.internal.o.f(strU1, "unescapeXMLSafe(...)");
                eVar.A(strU1);
            }
            if (map != null && (str6 = (String) map.get(".msg.appmsg.ecsInfo.activityId")) != null) {
                eVar.u(d8.b(str6));
            }
            if (map != null && (str5 = (String) map.get(".msg.appmsg.ecsInfo.bulkId")) != null) {
                eVar.w(d8.b(str5));
            }
            if (map != null && (str4 = (String) map.get(".msg.appmsg.ecsInfo.ecsJumpInfoBase64")) != null) {
                String strU12 = x8.U1(str4);
                kotlin.jvm.internal.o.f(strU12, "unescapeXMLSafe(...)");
                eVar.z(strU12);
            }
            if (map != null && (str3 = (String) map.get(".msg.appmsg.ecsInfo.ecmsgsignature")) != null) {
                String strU13 = x8.U1(str3);
                kotlin.jvm.internal.o.f(strU13, "unescapeXMLSafe(...)");
                eVar.y(strU13);
            }
            if (map != null && (str2 = (String) map.get(".msg.appmsg.ecsInfo.sceneNote")) != null) {
                String strU14 = x8.U1(str2);
                kotlin.jvm.internal.o.f(strU14, "unescapeXMLSafe(...)");
                eVar.h(strU14);
            }
            this.f436996b = eVar;
        }
    }
}
