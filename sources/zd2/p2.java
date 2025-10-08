package zd2;

import android.content.Context;
import com.tencent.mm.R;
import dz0.ra;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import qb2.nc;
import qb2.yc;
import tw4.u7;
import wq4.fv1;
import wq4.ge4;
import wq4.ms1;
import wq4.ns1;
import wq4.o76;
import wq4.oa4;
import wq4.os1;
import wq4.ss1;

/* loaded from: classes3.dex */
public final class p2 extends e {
    public final Map A;

    /* renamed from: f */
    public final HashMap f443979f;

    /* renamed from: g */
    public final o82.d f443980g;

    /* renamed from: h */
    public final HashMap f443981h;

    /* renamed from: i */
    public final LinkedList f443982i;

    /* renamed from: m */
    public be2.a f443983m;

    /* renamed from: n */
    public os1 f443984n;

    /* renamed from: o */
    public oa4 f443985o;

    /* renamed from: p */
    public ns1 f443986p;

    /* renamed from: q */
    public final HashMap f443987q;

    /* renamed from: r */
    public l92.b f443988r;

    /* renamed from: s */
    public yc f443989s;

    /* renamed from: t */
    public int f443990t;

    /* renamed from: u */
    public qb2.m f443991u;

    /* renamed from: v */
    public final List f443992v;

    /* renamed from: w */
    public final List f443993w;

    /* renamed from: x */
    public JSONObject f443994x;

    /* renamed from: y */
    public JSONObject f443995y;

    /* renamed from: z */
    public JSONObject f443996z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        HashMap map = new HashMap();
        for (int i16 = 1; i16 < 10; i16++) {
            map.put(Integer.valueOf(i16), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lzi, Integer.valueOf(i16)));
        }
        this.f443979f = map;
        o82.d dVar = new o82.d(null, 1, null);
        dVar.f317312d = new m2(this);
        this.f443980g = dVar;
        this.f443981h = new HashMap();
        this.f443982i = new LinkedList();
        this.f443983m = be2.a.f14702f;
        this.f443987q = new HashMap();
        this.f443992v = Collections.synchronizedList(new ArrayList());
        this.f443993w = Collections.synchronizedList(new ArrayList());
        this.f443994x = new JSONObject();
        this.f443995y = new JSONObject();
        this.f443996z = new JSONObject();
        this.A = Collections.synchronizedMap(new HashMap());
    }

    public final boolean A3(boolean z16, xd2.p pVar) {
        int size;
        Object obj;
        d4 d4Var = (d4) business(d4.class);
        if (pVar != null) {
            Map map = d4Var.f443710u;
            kotlin.jvm.internal.o.d(map);
            String str = pVar.f422719a;
            synchronized (map) {
                obj = map.get(str);
            }
            ArrayList arrayList = (ArrayList) obj;
            size = (arrayList != null ? arrayList.size() : 0) + 1;
        } else {
            size = 1;
        }
        return B3(z16, size, true);
    }

    public final boolean B3(boolean z16, int i16, boolean z17) {
        int iA4 = ((d4) business(d4.class)).a4() + 1;
        int iC4 = ((d4) business(d4.class)).c4();
        com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptAnchorValidCheck isNeedToast: " + z16 + ", acceptAnchorCarryAnchorSize:" + i16 + ", currentAnchorSize: " + iA4 + ", currentVisitorSize: " + iC4 + ", fromAccept: " + z17, null);
        if (O3()) {
            if (z16) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context, context.getResources().getString(R.string.lqz), 0).show();
            }
            return false;
        }
        if (iC4 > 0) {
            if (iA4 == 1 && iC4 >= 3) {
                if (z16) {
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context2, context2.getResources().getString(R.string.dnz), 0).show();
                }
                return false;
            }
            if (iA4 >= 2) {
                if (z16) {
                    Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context3, context3.getResources().getString(R.string.dnu), 0).show();
                }
                return false;
            }
            if (iA4 == 1 && i16 >= 2) {
                if (z16) {
                    Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context4, context4.getResources().getString(R.string.dnw, Integer.valueOf(i16)), 0).show();
                }
                return false;
            }
        } else {
            if (iA4 >= 4) {
                if (z16) {
                    Context context5 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context5, context5.getResources().getString(R.string.dnx, 3), 0).show();
                }
                return false;
            }
            if (iA4 + i16 > 4) {
                if (z16) {
                    Context context6 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context6, context6.getResources().getString(R.string.dnv, 4, Integer.valueOf(i16)), 0).show();
                }
                return false;
            }
        }
        return true;
    }

    public final boolean C3(boolean z16) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck mode: " + ((d4) business(d4.class)).B.getValue(), null);
        if (((v0) business(v0.class)).f444177l3 && ((Boolean) ((kotlinx.coroutines.flow.g3) ((d4) business(d4.class)).G).getValue()).booleanValue() && ((d4) business(d4.class)).b4() >= 1) {
            if (z16) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context, context.getResources().getString(R.string.mkh), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck pay link disable", null);
            return false;
        }
        qb2.h4 h4Var = ((d4) business(d4.class)).Y;
        if (!(h4Var == null || h4Var.k() || h4Var.g())) {
            if (z16) {
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context2, context2.getResources().getString(R.string.cm5), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck battle disable", null);
            return false;
        }
        d4 d4Var = (d4) business(d4.class);
        l92.c cVar = (l92.c) d4Var.B.getValue();
        if (cVar != null && cVar.f296819c == 0 && d4Var.b4() >= d4Var.d4()) {
            if (z16) {
                Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context3, context3.getResources().getString(R.string.dm3, Integer.valueOf(((d4) business(d4.class)).d4())), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck normal mode over size", null);
            return false;
        }
        d4 d4Var2 = (d4) business(d4.class);
        l92.c cVar2 = (l92.c) d4Var2.B.getValue();
        if (cVar2 != null && ((i16 = cVar2.f296819c) == 2 || i16 == 3) && d4Var2.b4() >= 8) {
            if (z16) {
                Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context4, context4.getResources().getString(R.string.dm3, 8), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck grab mode over size", null);
            return false;
        }
        if (O3()) {
            if (!((v0) business(v0.class)).f444211r3) {
                if (z16) {
                    Context context5 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context5, context5.getResources().getString(R.string.dvu), 0).show();
                }
                com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck enableMicWithShareScreen = false", null);
                return false;
            }
            if (((d4) business(d4.class)).b4() >= 3) {
                if (z16) {
                    Context context6 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context6, context6.getResources().getString(R.string.lqy), 0).show();
                }
                com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck linkingAndWaitingAudienceSize over", null);
                return false;
            }
        }
        d4 d4Var3 = (d4) business(d4.class);
        l92.c cVar3 = (l92.c) d4Var3.B.getValue();
        if (cVar3 != null && cVar3.f296819c == 1 && d4Var3.b4() >= 3) {
            if (z16) {
                Context context7 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context7, context7.getResources().getString(R.string.dm5), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "anchorAcceptVisitorValidCheck focus mode over size", null);
            return false;
        }
        if (((p2) business(p2.class)).N3()) {
            if (((d4) business(d4.class)).a4() + 1 > 2) {
                if (z16) {
                    Context context8 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context8, context8.getResources().getString(R.string.dnu), 0).show();
                }
                return false;
            }
            qb2.h4 h4Var2 = ((d4) business(d4.class)).Y;
            if (h4Var2 != null && !h4Var2.k() && !h4Var2.g()) {
                return false;
            }
            qb2.h4 h4Var3 = ((d4) business(d4.class)).Y;
            if (h4Var3 != null && h4Var3.g()) {
                if (((d4) business(d4.class)).b4() >= 4) {
                    if (z16) {
                        Context context9 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                        u7.makeText(context9, context9.getResources().getString(R.string.m8h), 0).show();
                    }
                    return false;
                }
            } else if (((d4) business(d4.class)).b4() >= 2) {
                if (z16) {
                    Context context10 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    u7.makeText(context10, context10.getResources().getString(R.string.dnz), 0).show();
                }
                return false;
            }
        }
        return true;
    }

    public final boolean D3(boolean z16) {
        return B3(z16, 1, false);
    }

    public final be2.a E3(int i16, int i17, int i18, int i19, int i26) {
        boolean z16 = false;
        if (i16 == 2 && i17 == 8) {
            return be2.a.f14713t;
        }
        if ((i16 == 0 && i18 == 1) || (i16 == 2 && i17 == 1)) {
            return be2.a.f14712s;
        }
        if ((i16 == 0 && i18 == 2) || (i16 == 2 && i17 == 2)) {
            z16 = true;
        }
        if (z16) {
            return be2.a.f14711r;
        }
        switch (i19) {
            case 1:
                return be2.a.f14704h;
            case 2:
                return be2.a.f14706m;
            case 3:
                return be2.a.f14710q;
            case 4:
                return be2.a.f14707n;
            case 5:
                return be2.a.f14708o;
            case 6:
                return be2.a.f14709p;
            default:
                return ((d4) business(d4.class)).f443706s.size() == 1 ? be2.a.f14700d : ((d4) business(d4.class)).f443706s.size() > 1 ? be2.a.f14701e : i26 <= 4 ? be2.a.f14702f : be2.a.f14703g;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final l92.f F3(java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.p2.F3(java.lang.String, boolean):l92.f");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String G3(int r4) {
        /*
            r3 = this;
            java.lang.Class<zd2.x0> r0 = zd2.x0.class
            androidx.lifecycle.c1 r0 = r3.business(r0)
            zd2.x0 r0 = (zd2.x0) r0
            int r0 = r0.E3()
            java.util.HashMap r1 = r3.f443979f
            java.util.HashMap r2 = r3.f443981h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r2.get(r0)
            java.util.HashMap r0 = (java.util.HashMap) r0
            if (r0 == 0) goto L37
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L37
            int r2 = r0.length()
            if (r2 <= 0) goto L30
            r2 = 1
            goto L31
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L34
            goto L35
        L34:
            r0 = 0
        L35:
            if (r0 != 0) goto L42
        L37:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r1.get(r4)
            r0 = r4
            java.lang.String r0 = (java.lang.String) r0
        L42:
            if (r0 != 0) goto L46
            java.lang.String r0 = ""
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.p2.G3(int):java.lang.String");
    }

    public final HashMap I3() {
        HashMap map = (HashMap) this.f443981h.get(Integer.valueOf(((x0) business(x0.class)).E3()));
        return map == null ? this.f443979f : map;
    }

    public final qa2.k J3(String sdkUserId) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        qb2.h4 h4Var = ((d4) business(d4.class)).Y;
        if (h4Var == null) {
            return null;
        }
        d4 d4Var = (d4) business(d4.class);
        List list = d4Var.f443706s;
        List list2 = d4Var.f443714w;
        if (h4Var.f334440g == 2 && !h4Var.g()) {
            fv1 fv1Var = (fv1) ph5.n0.Y(h4Var.f334443j, 0);
            Iterable list3 = fv1Var != null ? fv1Var.getList(0) : null;
            if (list3 == null) {
                list3 = ph5.p0.f327427d;
            }
            fv1 fv1Var2 = (fv1) ph5.n0.Y(h4Var.f334443j, 1);
            Iterable list4 = fv1Var2 != null ? fv1Var2.getList(0) : null;
            if (list4 == null) {
                list4 = ph5.p0.f327427d;
            }
            synchronized (list3) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it.next();
                    if (kotlin.jvm.internal.o.b(((o76) next4).getString(1), sdkUserId)) {
                        break;
                    }
                }
            }
            if (next4 != null) {
                return qa2.k.f334070d;
            }
            synchronized (list4) {
                Iterator it5 = list4.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it5.next();
                    if (kotlin.jvm.internal.o.b(((o76) next5).getString(1), sdkUserId)) {
                        break;
                    }
                }
            }
            if (next5 != null) {
                return qa2.k.f334071e;
            }
            return null;
        }
        if (list.size() != 1) {
            return null;
        }
        qa2.k kVar = qa2.k.f334070d;
        if (!kotlin.jvm.internal.o.b(d4Var.M3().f422719a, sdkUserId)) {
            kotlin.jvm.internal.o.d(list2);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next = null;
                    break;
                }
                next = it6.next();
                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, sdkUserId)) {
                    break;
                }
            }
            if (next == null) {
                Iterator it7 = list.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422719a, sdkUserId)) {
                        break;
                    }
                }
                if (next2 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (kotlin.jvm.internal.o.b(((xd2.p) obj2).f422738t, Boolean.TRUE)) {
                            arrayList2.add(obj2);
                        }
                    }
                    Iterator it8 = arrayList2.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it8.next();
                        if (kotlin.jvm.internal.o.b(((xd2.p) next3).f422719a, sdkUserId)) {
                            break;
                        }
                    }
                    if (next3 == null) {
                        return null;
                    }
                }
                return qa2.k.f334071e;
            }
        }
        return kVar;
    }

    public final oh5.l K3() {
        LinkedList linkedList;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        oh5.l lVar = new oh5.l(arrayList, arrayList2);
        l92.b bVar = ((p2) business(p2.class)).f443988r;
        if (bVar != null && (linkedList = bVar.f296816i) != null) {
            ArrayList<l92.a> arrayList3 = new ArrayList();
            for (Object obj : linkedList) {
                if (!kotlin.jvm.internal.o.b(((l92.a) obj).b(), ((x0) business(x0.class)).f444316p.f411178n)) {
                    arrayList3.add(obj);
                }
            }
            synchronized (arrayList3) {
                for (l92.a aVar : arrayList3) {
                    xd2.p pVar = aVar.f296806a;
                    if (pVar != null) {
                        if (Q3(aVar.f296807b.f296835e)) {
                            arrayList.add(pVar);
                        } else {
                            arrayList2.add(pVar);
                        }
                    }
                }
            }
        }
        return lVar;
    }

    public final boolean L3(boolean z16) {
        Object next;
        qb2.h4 h4Var = ((d4) business(d4.class)).Y;
        if (h4Var == null || h4Var.f334438e == 3) {
            return true;
        }
        xd2.k kVarA = h4Var.a();
        if (kVarA != null) {
            List list = ((d4) business(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((xd2.p) next).f422721c, kVarA.f422671a)) {
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if (pVar != null && z16) {
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.makeText(context, context.getResources().getString(R.string.d6w, pVar.f422722d), 0).show();
            }
        }
        return false;
    }

    public final boolean M3() {
        return ((v0) business(v0.class)).f444199p3;
    }

    public final boolean N3() {
        d4 d4Var = (d4) business(d4.class);
        return d4Var.f443706s.size() > 0 || d4Var.C == 5;
    }

    public final boolean O3() {
        vh0.p pVar;
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ei0.v0 v0Var = nc.f334685c;
        return (v0Var == null || (pVar = v0Var.D) == null || !pVar.f381735i) ? false : true;
    }

    public final boolean P3() {
        switch (this.f443983m.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return true;
            case 4:
            case 5:
            default:
                return false;
        }
    }

    public final boolean Q3(int i16) {
        return i16 == 2 || i16 == 3 || i16 == 6 || i16 == 7;
    }

    public final void R3() {
        qb2.m mVar = this.f443991u;
        if (mVar != null) {
            this.f443990t = mVar.f334614d;
        }
        this.f443991u = null;
    }

    public final void S3(ms1 micConfig) {
        kotlin.jvm.internal.o.g(micConfig, "micConfig");
        if (micConfig.getList(0).size() > 0) {
            HashMap map = this.f443981h;
            map.clear();
            LinkedList<ge4> list = micConfig.getList(0);
            kotlin.jvm.internal.o.f(list, "getMode_config_list(...)");
            for (ge4 ge4Var : list) {
                HashMap map2 = new HashMap();
                LinkedList<ss1> list2 = ge4Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getSeat_info_list(...)");
                for (ss1 ss1Var : list2) {
                    Integer numValueOf = Integer.valueOf(ss1Var.getInteger(0));
                    String string = ss1Var.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    map2.put(numValueOf, string);
                }
                map.put(Integer.valueOf(ge4Var.getInteger(0)), map2);
            }
            this.f443980g.postValue(map.get(Integer.valueOf(((x0) business(x0.class)).E3())));
            com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "updateMicConfig micConfigMap: " + map, null);
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        com.tencent.mm.sdk.platformtools.m2.j("LiveLinkMicLogicSlice", "onClear", null);
        this.f443994x = new JSONObject();
        this.f443996z = new JSONObject();
        this.f443995y = new JSONObject();
    }
}
