package yx4;

import android.database.Cursor;
import android.util.Pair;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k2;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.l2;
import com.tencent.mm.storage.m8;
import com.tencent.mm.storage.n8;
import com.tencent.mm.storage.q7;
import com.tencent.mm.storage.r7;
import com.tencent.mm.storage.v7;
import com.tencent.mm.storage.y3;
import com.tencent.mm.vfs.w6;
import d30.c0;
import dz0.ua;
import gl.a2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import lt4.d0;
import lt4.m0;
import p53.t0;
import ph5.b0;
import rg0.j1;
import v55.j0;
import vj.a8;
import wk5.i0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f440275a = new a();

    public final void a() {
        String str = yo.o.f438024b;
        m2.j("MicroMsg.ImageQueryStorage", "deleteDirtyImageByRoomId >> ".concat(str), null);
        ug0.i iVar = ug0.k.f372754h;
        ((l2) ((q7) iVar.a(q7.class)).C3(l2.class)).L3(str);
        ((y3) ((q7) iVar.a(q7.class)).C3(y3.class)).L3(str);
        ((n8) ((q7) iVar.a(q7.class)).C3(n8.class)).L3(str);
    }

    public final void b(i8 msgInfo, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        m2.j("MicroMsg.HistoryQueryImageUtils", "deleteMsgToNotifyPlugin >> msgId: " + msgInfo.getMsgId() + ", fromSource: " + i16, null);
        if (msgInfo.L2() || msgInfo.r2()) {
            m2.j("MicroMsg.HistoryQueryImageUtils", "deleteMsgToNotifyPlugin delete image", null);
            a8 a8Var = (a8) n0.c(a8.class);
            String strV0 = msgInfo.V0();
            kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
            long msgId = msgInfo.getMsgId();
            ((ua) a8Var).getClass();
            m2.j("MicroMsg.ImageQueryPlugin", "deleteImageStorage >> rooId: " + strV0 + ", msgId: " + msgId, null);
            j0 j0Var = j0.f378925a;
            if (j0Var.a() && j0Var.b()) {
                if (yo.o.f438025c == null) {
                    yo.o.f438025c = new yo.n();
                    v7.f183842a.a();
                }
                z16 = true;
            } else {
                m2.j("MicroMsg.ImageQueryDataModel", "checkInitDB >> entrance is close", null);
                z16 = false;
            }
            if (z16) {
                m2.j("MicroMsg.ImageQueryStorage", "deleteImage >> msgId: " + msgId + ", talker: " + strV0, null);
                kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new r7(msgId, strV0, null), 2, null);
            }
        }
    }

    public final ArrayList c(Cursor cursor, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(cursor, "cursor");
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (cursor.moveToNext()) {
            try {
                i8 i8Var = new i8();
                i8Var.convertFrom(cursor);
                m2.j("MicroMsg.HistoryQueryImageUtils", "getImageFromCursor >> " + i8Var.getCreateTime() + ", " + jCurrentTimeMillis, null);
                if (z16 && i8Var.getCreateTime() - jCurrentTimeMillis > 63115200000L) {
                    break;
                }
                if (i8Var.L2() || i8Var.r2()) {
                    String strF = f440275a.f(i8Var);
                    String strA = dz4.a.f217637a.a(i8Var);
                    if (!(strF == null || strF.length() == 0)) {
                        if (!(strA == null || strA.length() == 0)) {
                            arrayList.add(new QueryImageData(i8Var.getCreateTime(), i8Var.getMsgId(), i8Var.V0(), strA, strF));
                        }
                    }
                }
            } finally {
            }
        }
        ai5.b.a(cursor, null);
        return arrayList;
    }

    public final long d(String talker) {
        c1 c1VarA;
        String str;
        kotlin.jvm.internal.o.g(talker, "talker");
        m2.j("MicroMsg.HistoryQueryImageUtils", "getLastIdentifyTimeStamp >> ".concat(talker), null);
        String str2 = yo.o.f438024b;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        m0 m0Var = new m0("chat_room_id", str2);
        d0 d0VarI = a2.f248120p.i();
        d0VarI.f300464c = "MicroMsg.ClsLabelInfoStorage";
        d0VarI.f300465d = m0Var;
        d0VarI.f300467f = b0.c(a2.f248121q.u());
        d0VarI.c(1, 0);
        List listK = d0VarI.a().k(l2Var.f182664g.L2(), k2.class);
        StringBuilder sb6 = new StringBuilder("getLatestImage: ");
        ArrayList arrayList = (ArrayList) listK;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.ClsLabelInfoStorage", sb6.toString(), null);
        m2.j("MicroMsg.ImageQueryStorage", "selectClsLatestImage >> " + str2 + ' ' + arrayList.size(), null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k2 k2Var = (k2) it.next();
            arrayList2.add(new QueryImageData(k2Var.field_timestamp, k2Var.field_msg_id, k2Var.field_chat_room_id, k2Var.field_hd_image_path, k2Var.field_origin_image_path, k2Var.field_label_id, k2Var.field_crop_label_id, k2Var.field_ocr_result));
        }
        if (arrayList2.isEmpty()) {
            m2.j("MicroMsg.HistoryQueryImageUtils", "late image is null, so image is all need to rec", null);
            fs4.l.f233244e = 0;
        } else {
            m8 m8VarH = v7.f183842a.h(yo.o.f438024b);
            if (m8VarH == null || (str = m8VarH.field_last_image_path) == null) {
                m2.j("MicroMsg.HistoryQueryImageUtils", "history image is null, so use late image in cls", null);
                fs4.l.f233244e = 1;
                f440275a.a();
            } else {
                fs4.l.f233243d = str;
                String str3 = ((QueryImageData) arrayList2.get(0)).f50558g;
                kotlin.jvm.internal.o.f(str3, "getScanImagePath(...)");
                fs4.l.f233257r = str3;
                if (kotlin.jvm.internal.o.b(str, ((QueryImageData) arrayList2.get(0)).f50558g)) {
                    m2.j("MicroMsg.HistoryQueryImageUtils", "two late image is similar", null);
                    long j16 = ((QueryImageData) arrayList2.get(0)).f50556e;
                    fs4.l.f233244e = 3;
                    return j16;
                }
                m2.j("MicroMsg.HistoryQueryImageUtils", "two late image is not similar", null);
                f440275a.a();
                fs4.l.f233244e = 2;
            }
        }
        return -1L;
    }

    public final long e(String talker) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(talker, "talker");
        m2.j("MicroMsg.HistoryQueryImageUtils", "getOldestIdentifiedTimeStamp >> ".concat(talker), null);
        m2.j("MicroMsg.ImageQueryStorage", "selectClsOldestImage >> roomId: ".concat(talker), null);
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        m0 m0Var = new m0("chat_room_id", talker);
        d0 d0VarI = a2.f248120p.i();
        d0VarI.f300464c = "MicroMsg.ClsLabelInfoStorage";
        d0VarI.f300465d = m0Var;
        d0VarI.f300467f = b0.c(a2.f248121q.v());
        k2 k2Var = (k2) d0VarI.a().o(l2Var.f182664g.L2(), k2.class);
        StringBuilder sb6 = new StringBuilder("result >> ");
        sb6.append(k2Var != null);
        m2.j("MicroMsg.ClsLabelInfoStorage", sb6.toString(), null);
        if (k2Var != null) {
            return k2Var.field_timestamp;
        }
        return -1L;
    }

    public final String f(i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        if (!i8Var.L2() && !i8Var.r2()) {
            return null;
        }
        boolean z16 = true;
        if (i8Var.J0() == 1) {
            long msgId = i8Var.getMsgId();
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarD2 = c2.ya().D2(i8Var.V0(), msgId);
            kotlin.jvm.internal.o.f(e0VarD2, "getByMsgLocalId(...)");
            if (e0VarD2.f66876a == 0) {
                long jP0 = i8Var.P0();
                m2.j("MicroMsg.HistoryQueryImageUtils", "getImagePath img invalid and try get by msgSvrId: %s", Long.valueOf(jP0));
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                e0VarD2 = c2.ya().N2(i8Var.V0(), jP0);
            }
            e0 e0Var = e0VarD2;
            String str = e0Var.f66880e;
            String strBa = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, v55.t.f378974a.d(e0Var.l()), str, "", "");
            m2.j("MicroMsg.HistoryQueryImageUtils", "getImagePath bigImagePath %s, %s", str, strBa);
            if (!(strBa == null || strBa.length() == 0) && w6.k(strBa) && !i0.m(strBa, ".temp", false, 2, null)) {
                m2.j("MicroMsg.HistoryQueryImageUtils", "getScanImage >> sender is find >> ".concat(strBa), null);
                return strBa;
            }
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            String strF3 = c2.ya().F3(i8Var.V0(), e0Var);
            String strBa2 = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, v55.w.f378982g, strF3, "", "");
            m2.j("MicroMsg.HistoryQueryImageUtils", "getImagePath hdImagePath %s, %s", strF3, strBa2);
            if (strBa2 != null && strBa2.length() != 0) {
                z16 = false;
            }
            if (!z16 && w6.k(strBa2) && !i0.m(strBa2, ".temp", false, 2, null)) {
                m2.j("MicroMsg.HistoryQueryImageUtils", "getScanImage >> sender is find in next>> ".concat(strBa2), null);
                return strBa2;
            }
        } else {
            long jP02 = i8Var.P0();
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            e0 e0VarN2 = c2.ya().N2(i8Var.V0(), jP02);
            String str2 = e0VarN2.f66880e;
            String strBa3 = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, v55.t.f378974a.d(e0VarN2.l()), str2, "", "");
            m2.j("MicroMsg.HistoryQueryImageUtils", "getImagePath receiver bigImagePath %s, %s", str2, strBa3);
            if (!(strBa3 == null || strBa3.length() == 0) && w6.k(strBa3) && !i0.m(strBa3, ".temp", false, 2, null)) {
                m2.j("MicroMsg.HistoryQueryImageUtils", "getScanImage >> receiver is find >> ".concat(strBa3), null);
                return strBa3;
            }
            if (e0VarN2.j()) {
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                String strF32 = c2.ya().F3(i8Var.V0(), e0VarN2);
                String strBa4 = ((y40.b) ((t0) n0.c(t0.class))).Ba(i8Var, v55.w.f378982g, strF32, "", "");
                m2.j("MicroMsg.HistoryQueryImageUtils", "getImagePath receiver hdImagePath %s, %s", strF32, strBa4);
                if (strBa4 != null && strBa4.length() != 0) {
                    z16 = false;
                }
                if (!z16 && w6.k(strBa4) && !i0.m(strBa4, ".temp", false, 2, null)) {
                    m2.j("MicroMsg.HistoryQueryImageUtils", "getScanImage >> receiver is find in next>> ".concat(strBa4), null);
                    return strBa4;
                }
            }
        }
        return null;
    }

    public final Pair g(String talker, boolean z16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        m2.j("MicroMsg.HistoryQueryImageUtils", "getToIdentifyImageData >> talker: " + talker + ", isFromOpenFeature: " + z16 + ", " + Thread.currentThread(), null);
        long jD = d(talker);
        if (jD == -1) {
            Cursor cursorW7 = ((k8) nt0.n8.b().v()).w7(talker, 500);
            kotlin.jvm.internal.o.f(cursorW7, "getLimitImage(...)");
            return new Pair(c(cursorW7, true), new ArrayList());
        }
        Cursor cursorX3 = ((k8) nt0.n8.b().v()).X3(talker, jD);
        kotlin.jvm.internal.o.f(cursorX3, "getImageLargeThanTime(...)");
        ArrayList arrayListC = c(cursorX3, false);
        m2.j("MicroMsg.HistoryQueryImageUtils", "getToIdentifyImageData >> latestListData: " + arrayListC.size(), null);
        long jE = e(talker);
        m2.j("MicroMsg.HistoryQueryImageUtils", "getToIdentifyImageData >> " + jE, null);
        if (jE != -1 && jE != jD) {
            Cursor cursorE4 = ((k8) nt0.n8.b().v()).e4(talker, jE, 50);
            kotlin.jvm.internal.o.f(cursorE4, "getImageSmallThanTime(...)");
            ArrayList arrayListC2 = c(cursorE4, false);
            m2.j("MicroMsg.HistoryQueryImageUtils", "getToIdentifyImageData >> oldestDataSize: " + arrayListC2.size(), null);
            arrayListC.addAll(arrayListC2);
        }
        ArrayList arrayListD = v7.f183842a.d(talker, "0");
        m2.j("MicroMsg.HistoryQueryImageUtils", "getToIdentifyData >> oldDataInIdentifyDBSize: " + arrayListD.size(), null);
        return new Pair(arrayListC, arrayListD);
    }
}
