package zz1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import kotlin.jvm.internal.g0;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import vz1.q3;
import vz1.r1;
import wq4.b20;
import wq4.fm0;
import wq4.v3;
import yy0.j1;

/* loaded from: classes10.dex */
public final class p implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedList f448390a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f448391b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f448392c;

    public p(LinkedList linkedList, a0 a0Var, g0 g0Var) {
        this.f448390a = linkedList;
        this.f448391b = a0Var;
        this.f448392c = g0Var;
    }

    public final boolean a() throws NoSuchAlgorithmException {
        String str;
        byte[] bArrD;
        String str2;
        boolean z16;
        boolean zH;
        long j16;
        while (true) {
            LinkedList linkedList = this.f448390a;
            if (linkedList.isEmpty()) {
                return true;
            }
            b20 b20Var = (b20) linkedList.getFirst();
            linkedList.removeFirst();
            int i16 = b20Var.f395256d;
            a0 a0Var = this.f448391b;
            if (i16 == 200) {
                byte[] bArrD2 = j1.d(b20Var.f395257e);
                if (bArrD2 == null) {
                    continue;
                } else {
                    m2.j("MicroMsg.FavSyncService", "[handleCmdListToDB] cmd id = " + b20Var.f395256d + ", buffer size = " + bArrD2.length, null);
                    com.tencent.mm.protobuf.f from = new v3().parseFrom(bArrD2);
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AddFavItem");
                    v3 v3Var = (v3) from;
                    a0Var.getClass();
                    m2.j("MicroMsg.FavSyncService", "[updateFavItemInfoDB] favId = " + v3Var.f412197d + ", flag = " + v3Var.f412199f + ", update time = " + v3Var.f412200g, null);
                    if ((v3Var.f412199f & 1) != 0) {
                        o1.m(((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().z7(v3Var.f412197d), false, null, 2);
                        m2.j("MicroMsg.FavSyncService", "[updateFavItemInfoDB] delete fav, favId = " + v3Var.f412197d, null);
                        j16 = -1;
                        str = "MicroMsg.FavSyncService";
                    } else {
                        d2 d2VarZ7 = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().z7(v3Var.f412197d);
                        if (d2VarZ7 == null) {
                            d2VarZ7 = new d2();
                            str2 = "MicroMsg.FavSyncService";
                            d2VarZ7.field_updateTime = v3Var.f412200g * 1000;
                            z16 = true;
                        } else {
                            str2 = "MicroMsg.FavSyncService";
                            z16 = false;
                        }
                        d2VarZ7.field_id = v3Var.f412197d;
                        int i17 = v3Var.f412201h;
                        d2VarZ7.field_updateSeq = i17;
                        if (d2VarZ7.field_localSeq == i17) {
                            d2VarZ7.field_updateTime = v3Var.f412200g * 1000;
                        }
                        d2VarZ7.field_flag = v3Var.f412199f;
                        d2VarZ7.field_type = v3Var.f412198e;
                        if (z16) {
                            d2VarZ7.field_localId = System.currentTimeMillis() + a0Var.f448326g;
                            zH = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().B4(d2VarZ7);
                            if (zH) {
                                str = str2;
                            } else {
                                Long lX3 = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().x3();
                                a0Var.f448326g = (lX3.longValue() - d2VarZ7.field_localId) + 1;
                                str = str2;
                                m2.j(str, "[updateFavItemInfoDB] insert new failed, try fix localid { old:" + d2VarZ7.field_localId + ", max:" + lX3 + " } and insert again", null);
                                d2VarZ7.field_localId = lX3.longValue() + 1;
                                zH = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().B4(d2VarZ7);
                            }
                            if (zH) {
                                r1.i(true, true);
                            } else {
                                r1.i(false, false);
                            }
                            a0Var.f448326g++;
                        } else {
                            str = str2;
                            zH = ((com.tencent.mm.plugin.fav.o) ((g4) n0.c(g4.class))).Ta().H(d2VarZ7, d4.COL_LOCALID);
                        }
                        m2.j(str, "[updateFavItemInfoDB] finish favId = " + v3Var.f412197d + ", need insert = " + z16 + ", dbRet = " + zH, null);
                        j16 = zH ? v3Var.f412200g : -20240306L;
                    }
                    g0 g0Var = this.f448392c;
                    if (j16 == -20240306) {
                        m2.j(str, "[handleCmdListToDB] update db failed, ignore cur sync resp", null);
                        g0Var.f292780d = -20240306L;
                        return false;
                    }
                    m2.j(str, "[handleCmdListToDB] update time = " + j16 + ", minUpdateTime = " + g0Var.f292780d, null);
                    long j17 = g0Var.f292780d;
                    if (j17 < 0 || (j16 > 0 && j16 < j17)) {
                        m2.j(str, "[handleCmdListToDB] min update time change, last min update time = " + g0Var.f292780d + ", new min update time = " + j16, null);
                        g0Var.f292780d = j16;
                    }
                }
            } else {
                str = "MicroMsg.FavSyncService";
            }
            if (b20Var.f395256d == 229 && (bArrD = j1.d(b20Var.f395257e)) != null) {
                m2.j(str, "[handleCmdListToDB] cmd id = " + b20Var.f395256d + ", buffer size = " + bArrD.length, null);
                com.tencent.mm.protobuf.f from2 = new fm0().parseFrom(bArrD);
                kotlin.jvm.internal.o.e(from2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FavTag");
                a0.I3(a0Var, (fm0) from2);
            }
        }
    }
}
