package zc1;

import android.database.Cursor;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import h21.b5;
import h21.m3;
import nt0.g9;
import nt0.w1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f443481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f443482e;

    public d(e eVar, String str) {
        this.f443482e = eVar;
        this.f443481d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v7, types: [xu4.a0] */
    @Override // java.lang.Runnable
    public void run() {
        Cursor cursorA;
        int count;
        rn0.q qVarU;
        String strS;
        e eVar = this.f443482e;
        eVar.f443483d.clear();
        String str = this.f443481d;
        ?? r46 = 0;
        e2 e2VarG0 = d3.E4(str) ? ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str) : null;
        int i16 = 0;
        int i17 = 0;
        int i18 = 100;
        for (int i19 = 100; i18 >= i19; i19 = 100) {
            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
            k8VarKa.getClass();
            if (str == null || str.length() == 0) {
                m2.e("MicroMsg.MsgInfoStorage", "getImgMessage fail, argument is invalid", r46);
                cursorA = r46;
            } else {
                cursorA = k8VarKa.f183579r.a("select msgId,msgSvrId,createTime,content,isSend,imgPath,type,talker from " + k8VarKa.ya(str) + " where" + k8VarKa.e1(str) + k8VarKa.Ba(str) + " AND  (type = 49 or type = 587202609 or type = 553648177)  order by createTime DESC limit 100 OFFSET " + i17, r46, i16);
            }
            if (cursorA != null) {
                try {
                    count = cursorA.getCount();
                } catch (Throwable th6) {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    throw th6;
                }
            } else {
                count = i16;
            }
            while (cursorA != null && cursorA.moveToNext()) {
                i8 i8Var = new i8();
                i8Var.setMsgId(cursorA.getLong(i16));
                i8Var.v1(cursorA.getLong(1));
                i8Var.h1(cursorA.getLong(2));
                i8Var.g1(cursorA.getString(3));
                i8Var.p1(cursorA.getInt(4));
                i8Var.m1(cursorA.getString(5));
                i8Var.setType(cursorA.getInt(6));
                i8Var.G1(cursorA.getString(7));
                String strJ = i8Var.j();
                if (strJ != null && (qVarU = rn0.q.u(strJ)) != null) {
                    int i26 = qVarU.f347435i;
                    if (((33 == i26 || 36 == i26) ? 1 : i16) != 0) {
                        boolean zE4 = d3.E4(str);
                        if (i8Var.J0() == 1) {
                            strS = w1.s();
                        } else {
                            strS = zE4 ? g9.s(i8Var.j()) : r46;
                            if (x8.K0(strS)) {
                                strS = str;
                            }
                        }
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strS, true);
                        String strI0 = e2VarG0 != null ? e2VarG0.I0(strS) : "";
                        long createTime = i8Var.getCreateTime();
                        int i27 = qVarU.f347435i;
                        String str2 = qVarU.f347423f;
                        long msgId = i8Var.getMsgId();
                        String strH1 = d3VarN.h1();
                        String strK2 = d3VarN.k2();
                        String strF0 = d3VarN.F0();
                        String str3 = qVarU.f347434h2;
                        i iVar = new i(createTime, i27, str2, msgId, strH1, strK2, strF0, strI0, str3 == null ? qVarU.f347415d : str3, qVarU, i8Var.P0());
                        iVar.f443503l = qVarU.f347423f;
                        b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(qVarU.f347430g2);
                        iVar.f443494c = b5VarDa != null ? b5VarDa.field_nickname : qVarU.f347491w;
                        iVar.f443504m = b5VarDa != null ? b5VarDa.field_brandIconURL : qVarU.f347502y2;
                        if (qVarU.f347438i2 != 1) {
                            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                            String strP3 = c2.ya().p3(i8Var, i8Var.I0(), true);
                            if (!x8.K0(strP3)) {
                                iVar.f443505n = "file://" + strP3;
                            }
                        }
                        eVar.f443483d.add(iVar);
                    }
                }
                r46 = 0;
                i16 = 0;
            }
            if (cursorA != null) {
                cursorA.close();
            }
            i17 += count;
            i18 = count;
            r46 = 0;
            i16 = 0;
        }
        m2.j("MicroMsg.AppBrandHistoryListLogic", "[loadData] data:%s", Integer.valueOf(eVar.f443483d.size()));
        x3.h(new c(this));
    }
}
