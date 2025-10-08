package zd2;

import android.content.Intent;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gu1;
import wq4.hu1;
import wq4.k47;
import wq4.ny2;
import wq4.zw2;
import x52.nl;

/* loaded from: classes3.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f443684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f443685e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Intent intent, l1 l1Var) {
        super(0);
        this.f443684d = intent;
        this.f443685e = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        hu1 hu1Var;
        hu1 hu1Var2;
        gu1 gu1Var;
        Object next;
        zw2 zw2Var;
        boolean booleanExtra = this.f443684d.getBooleanExtra("KEY_PARAMS_POST_VOICE_ROOM_LIVE", false);
        l1 l1Var = this.f443685e;
        if (booleanExtra) {
            hu1Var = new hu1();
            hu1Var.set(0, 2);
            hu1Var.set(1, 2);
        } else {
            String str = l1Var.f443904f;
            hu1 hu1Var3 = new hu1();
            hu1Var3.set(0, 1);
            hu1Var3.set(1, 1);
            try {
                String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_MODE_STRING_SYNC, "");
                com.tencent.mm.sdk.platformtools.m2.j(str, "[getLastPostLiveMode] modeStr = " + strV, null);
                lf0.g gVar = new lf0.g(strV);
                hu1Var2 = new hu1();
                hu1Var2.set(0, Integer.valueOf(gVar.optInt("live_mode")));
                hu1Var2.set(1, Integer.valueOf(gVar.optInt("live_sub_mode")));
                if (hu1Var2.getInteger(0) == 2) {
                    nl nlVar = nl.f420402a;
                    if ((((Boolean) ((q32.a) ((oh5.n) nl.f420513n6).getValue()).p()).booleanValue() && hu1Var2.getInteger(1) == 1) || (((Boolean) ((q32.a) ((oh5.n) nl.f420521o6).getValue()).p()).booleanValue() && hu1Var2.getInteger(1) == 8)) {
                        hu1Var2.set(1, 2);
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[getLastPostLiveMode] e = " + e16.getMessage(), null);
            }
            if (hu1Var2.getInteger(0) == hu1Var3.getInteger(0) && hu1Var2.getInteger(1) == hu1Var3.getInteger(1)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "lastModeInfo is equals default mode, return ", null);
            } else {
                k47 k47VarA = k47.a(hu1Var2.getInteger(0));
                if (k47VarA == null || k47VarA == k47.FinderLiveMode_Unknown) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "lastModeInfo is unKnown", null);
                } else {
                    kotlinx.coroutines.flow.i2 i2Var = l1Var.f443906h;
                    LinkedList linkedList = (LinkedList) ((kotlinx.coroutines.flow.g3) i2Var).getValue();
                    if (linkedList != null ? l1Var.A3(k47VarA, linkedList) : false) {
                        LinkedList linkedList2 = (LinkedList) ((kotlinx.coroutines.flow.g3) i2Var).getValue();
                        if (linkedList2 != null) {
                            Iterator it = linkedList2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (((gu1) next).getInteger(0) == k47VarA.f402894d) {
                                    break;
                                }
                            }
                            gu1Var = (gu1) next;
                        } else {
                            gu1Var = null;
                        }
                        if (gu1Var == null || !(l1Var.f443918w.contains(Integer.valueOf(hu1Var2.getInteger(0))) || ah0.v.y(gu1Var.getInteger(3), hu1Var2.getInteger(1)))) {
                            com.tencent.mm.sdk.platformtools.m2.j(str, "lastModeInfo sub mode is invalid now", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j(str, "get lastModeInfo, mode = " + hu1Var2.getInteger(0), null);
                            if (!(hu1Var2.getInteger(0) == 1 && hu1Var2.getInteger(1) == 2) || (!l1Var.B3() && !((v0) l1Var.business(v0.class)).Y3())) {
                            }
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "lastModeInfo is invalid now", null);
                    }
                }
                hu1Var = hu1Var3;
            }
            hu1Var = hu1Var2;
        }
        com.tencent.mm.sdk.platformtools.m2.j(l1Var.f443904f, "lastModeInfo = " + ah0.b0.g(hu1Var), null);
        if (hu1Var.getInteger(0) == 3) {
            String strV2 = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_GAME_APPID_STRING_SYNC, "");
            com.tencent.mm.sdk.platformtools.m2.j(l1Var.f443904f, "lastModeInfo is game, appId = " + strV2, null);
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444365i).getValue();
            if (kotlin.jvm.internal.o.b((ny2Var == null || (zw2Var = (zw2) ny2Var.getCustom(1)) == null) ? null : zw2Var.getString(0), strV2)) {
                l1Var.G3(hu1Var);
            } else {
                l1Var.F3();
                kotlin.jvm.internal.o.d(strV2);
                l1Var.C3(hu1Var, strV2, null);
            }
        } else {
            String strV3 = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_GAME_SUB_MODE_STRING_SYNC, "");
            n82.b bVar = l1Var.f443905g;
            if (bVar != null) {
                kotlinx.coroutines.l.d(bVar, null, null, new b1(strV3, l1Var, null), 3, null);
            }
            l1Var.G3(hu1Var);
        }
        return oh5.f0.f319900a;
    }
}
