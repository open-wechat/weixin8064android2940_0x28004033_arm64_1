package z65;

import android.util.Pair;
import androidx.lifecycle.c1;
import androidx.lifecycle.d1;
import com.tencent.mm.R;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.autogen.mmdata.rpt.IntelligentMsgActionLogStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import j1.d5;
import j1.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import ph5.e1;
import yo.r0;

/* loaded from: classes4.dex */
public final class n0 extends c1 {
    public static final List E = ph5.c0.i("4", "27", "28", "152", "153", "156", "157", "159", "160");
    public yo.b A;
    public boolean B;
    public boolean C;
    public boolean D;

    /* renamed from: d */
    public final androidx.lifecycle.j0 f442182d = new androidx.lifecycle.j0();

    /* renamed from: e */
    public final androidx.lifecycle.j0 f442183e = new androidx.lifecycle.j0(y65.d.f432519d);

    /* renamed from: f */
    public final androidx.lifecycle.j0 f442184f;

    /* renamed from: g */
    public final androidx.lifecycle.g0 f442185g;

    /* renamed from: h */
    public final androidx.lifecycle.j0 f442186h;

    /* renamed from: i */
    public final androidx.lifecycle.j0 f442187i;

    /* renamed from: m */
    public final androidx.lifecycle.j0 f442188m;

    /* renamed from: n */
    public final androidx.lifecycle.j0 f442189n;

    /* renamed from: o */
    public final androidx.lifecycle.j0 f442190o;

    /* renamed from: p */
    public final androidx.lifecycle.j0 f442191p;

    /* renamed from: q */
    public final ArrayList f442192q;

    /* renamed from: r */
    public final ArrayList f442193r;

    /* renamed from: s */
    public final ArrayList f442194s;

    /* renamed from: t */
    public final ArrayList f442195t;

    /* renamed from: u */
    public Map f442196u;

    /* renamed from: v */
    public final ArrayList f442197v;

    /* renamed from: w */
    public q2 f442198w;

    /* renamed from: x */
    public q2 f442199x;

    /* renamed from: y */
    public boolean f442200y;

    /* renamed from: z */
    public q2 f442201z;

    public n0() {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(o0.f442204d);
        this.f442184f = j0Var;
        this.f442185g = j0Var;
        this.f442186h = new androidx.lifecycle.j0("");
        this.f442187i = new androidx.lifecycle.j0(new ArrayList());
        this.f442188m = new androidx.lifecycle.j0(0);
        this.f442189n = new androidx.lifecycle.j0();
        this.f442190o = new androidx.lifecycle.j0(p0.f442208d);
        this.f442191p = new androidx.lifecycle.j0();
        this.f442192q = new ArrayList();
        this.f442193r = new ArrayList();
        this.f442194s = new ArrayList();
        this.f442195t = new ArrayList();
        this.f442196u = new LinkedHashMap();
        this.f442197v = new ArrayList();
        this.A = yo.b.f437940f;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object A3(z65.n0 r5, java.util.ArrayList r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof z65.m0
            if (r0 == 0) goto L16
            r0 = r7
            z65.m0 r0 = (z65.m0) r0
            int r1 = r0.f442176g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f442176g = r1
            goto L1b
        L16:
            z65.m0 r0 = new z65.m0
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.f442174e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442176g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            java.lang.Object r5 = r0.f442173d
            z65.n0 r5 = (z65.n0) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6d
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "updateNormalData >> "
            r7.<init>(r2)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            r7.append(r2)
            r2 = 32
            r7.append(r2)
            int r2 = r6.size()
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r2 = "MicroMsg.ImageQueryViewModel"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            r0.f442173d = r5
            r0.f442176g = r4
            java.lang.Object r7 = r5.O3(r6, r0)
            if (r7 != r1) goto L6d
            goto Ld9
        L6d:
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            androidx.lifecycle.j0 r6 = r5.f442183e
            java.lang.Object r6 = r6.getValue()
            y65.d r6 = (y65.d) r6
            if (r6 != 0) goto L7b
            r6 = -1
            goto L83
        L7b:
            int[] r0 = z65.u.f442227a
            int r6 = r6.ordinal()
            r6 = r0[r6]
        L83:
            java.lang.String r0 = "get(...)"
            if (r6 == r4) goto La8
            r1 = 2
            if (r6 == r1) goto L9b
            r2 = 3
            if (r6 == r2) goto L8e
            goto Lb5
        L8e:
            java.lang.Object r6 = r7.get(r1)
            kotlin.jvm.internal.o.f(r6, r0)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r5.P3(r6)
            goto Lb5
        L9b:
            java.lang.Object r6 = r7.get(r4)
            kotlin.jvm.internal.o.f(r6, r0)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r5.P3(r6)
            goto Lb5
        La8:
            r6 = 0
            java.lang.Object r6 = r7.get(r6)
            kotlin.jvm.internal.o.f(r6, r0)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r5.P3(r6)
        Lb5:
            androidx.lifecycle.j0 r6 = r5.f442190o
            java.lang.Object r6 = r6.getValue()
            z65.p0 r6 = (z65.p0) r6
            if (r6 == 0) goto Lc3
            java.lang.String r3 = r6.name()
        Lc3:
            java.lang.String r6 = "PERSON"
            boolean r6 = kotlin.jvm.internal.o.b(r3, r6)
            if (r6 == 0) goto Ld7
            java.lang.Object r6 = r7.get(r4)
            kotlin.jvm.internal.o.f(r6, r0)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r5.D3(r6)
        Ld7:
            oh5.f0 r1 = oh5.f0.f319900a
        Ld9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z65.n0.A3(z65.n0, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void B3() {
        m2.j("MicroMsg.ImageQueryViewModel", "applyReq", null);
        ArrayList arrayList = this.f442197v;
        boolean z16 = true;
        if (arrayList == null || arrayList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = E.iterator();
            while (it.hasNext()) {
                if (arrayList.contains((String) it.next())) {
                    break;
                }
            }
            z16 = false;
        }
        androidx.lifecycle.j0 j0Var = this.f442190o;
        if (z16) {
            j0Var.setValue(p0.f442209e);
            this.f442199x = kotlinx.coroutines.l.d(d1.a(this), p1.f293214a, null, new e0(this, null), 2, null);
            return;
        }
        j0Var.setValue(p0.f442208d);
        m2.j("MicroMsg.ImageQueryViewModel", "applyNormalReq: " + Thread.currentThread().getName(), null);
        this.f442198w = kotlinx.coroutines.l.d(d1.a(this), p1.f293214a, null, new z(this, null), 2, null);
    }

    public final void C3(String text, List list) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f442186h.setValue(text);
        this.f442182d.setValue(new ArrayList());
        androidx.lifecycle.j0 j0Var = this.f442184f;
        j0Var.setValue(o0.f442205e);
        ArrayList arrayList = this.f442197v;
        arrayList.clear();
        this.A = yo.b.f437940f;
        this.f442191p.setValue(a3.j(R.string.fzv));
        q2 q2Var = this.f442201z;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f442201z = kotlinx.coroutines.l.d(d1.a(this), p1.f293216c, null, new k0(this, null), 2, null);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it.next()).intValue()));
            }
            arrayList.addAll(arrayList2);
            B3();
            return;
        }
        if (text.length() == 0) {
            m2.j("MicroMsg.ImageQueryViewModel", "confirmToSearch >> text is empty", null);
            j0Var.setValue(o0.f442206f);
            return;
        }
        m2.j("MicroMsg.ImageQueryViewModel", "getLabelIdByText: ".concat(text), null);
        r0 r0Var = r0.f438043a;
        ArrayList arrayListH = r0Var.h(text, false);
        HashSet hashSet = new HashSet();
        if (arrayListH == null || arrayListH.isEmpty()) {
            ArrayList arrayListI = r0Var.i(text, false);
            if (arrayListI != null) {
                Iterator it5 = arrayListI.iterator();
                while (it5.hasNext()) {
                    Object second = ((Pair) it5.next()).second;
                    kotlin.jvm.internal.o.f(second, "second");
                    Iterable iterable = (Iterable) second;
                    ArrayList arrayList3 = new ArrayList(ph5.d0.q(iterable, 10));
                    Iterator it6 = iterable.iterator();
                    while (it6.hasNext()) {
                        arrayList3.add(String.valueOf(((Number) it6.next()).intValue()));
                    }
                    hashSet.addAll(arrayList3);
                }
            }
        } else {
            Iterator it7 = arrayListH.iterator();
            while (it7.hasNext()) {
                Object second2 = ((Pair) it7.next()).second;
                kotlin.jvm.internal.o.f(second2, "second");
                Iterable iterable2 = (Iterable) second2;
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(iterable2, 10));
                Iterator it8 = iterable2.iterator();
                while (it8.hasNext()) {
                    arrayList4.add(String.valueOf(((Number) it8.next()).intValue()));
                }
                hashSet.addAll(arrayList4);
            }
        }
        if (hashSet.isEmpty()) {
            m2.j("MicroMsg.ImageQueryViewModel", "current query label is null\uff0cgo to check Intercept", null);
            kotlinx.coroutines.l.d(d1.a(this), null, null, new f0(text, this, null), 3, null);
        } else {
            arrayList.addAll(hashSet);
            B3();
        }
    }

    public final void D3(ArrayList arrayList) {
        int i16;
        String str;
        m2.j("MicroMsg.ImageQueryViewModel", Thread.currentThread().getName() + " dealPeopleData >> data size: " + arrayList.size(), null);
        Iterator it = arrayList.iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            QueryImageData queryImageData = (QueryImageData) it.next();
            String str2 = queryImageData.f50560i;
            kotlin.jvm.internal.o.f(str2, "getCropLabelId(...)");
            for (String str3 : wk5.n0.b0(str2, new String[]{"#"}, false, 0, 6, null)) {
                if (str3.length() > 0) {
                    if (this.f442196u.containsKey(str3)) {
                        ArrayList arrayList2 = (ArrayList) this.f442196u.get(str3);
                        if (arrayList2 != null) {
                            arrayList2.add(queryImageData);
                        }
                    } else {
                        Map map = this.f442196u;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(queryImageData);
                        map.put(str3, arrayList3);
                    }
                }
            }
        }
        this.f442196u = ph5.c1.r(ph5.c1.o(ph5.n0.D0(e1.t(this.f442196u), new h0())));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : this.f442196u.entrySet()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i16 <= 9) {
                String str4 = (String) entry.getKey();
                m2.j("MicroMsg.ImageQueryViewModel", "getCropImagePath >> labelId: " + str4, null);
                Iterator it5 = this.f442195t.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        str = null;
                        break;
                    }
                    yo.a aVar = (yo.a) it5.next();
                    if (kotlin.jvm.internal.o.b(aVar.f437929a, str4)) {
                        str = aVar.f437930b;
                        break;
                    }
                }
                if (str != null) {
                    arrayList4.add(new yo.a((String) entry.getKey(), str));
                }
            }
            i16 = i17;
        }
        m2.j("MicroMsg.ImageQueryViewModel", "dealPeopleData >> personMapSize: " + this.f442196u.size() + ", headerItemListSize: " + arrayList4.size(), null);
        if (!arrayList4.isEmpty()) {
            this.B = true;
        }
        androidx.lifecycle.j0 j0Var = this.f442189n;
        j0Var.setValue(arrayList4);
        StringBuilder sb6 = new StringBuilder("dealPeopleData >> personCropImageLiveDataSize: ");
        Object value = j0Var.getValue();
        kotlin.jvm.internal.o.d(value);
        sb6.append(((ArrayList) value).size());
        m2.j("MicroMsg.ImageQueryViewModel", sb6.toString(), null);
    }

    public final d5 E3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-1735455997);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442187i, new ArrayList(), y0Var, 72);
        y0Var.o(false);
        return d5VarA;
    }

    public final d5 F3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(1010966032);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442191p, a3.j(R.string.fzv), y0Var, 8);
        y0Var.o(false);
        return d5VarA;
    }

    public final d5 G3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(1660768815);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442184f, o0.f442204d, y0Var, 56);
        y0Var.o(false);
        return d5VarA;
    }

    public final d5 I3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-808356205);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442186h, "", y0Var, 56);
        y0Var.o(false);
        return d5VarA;
    }

    public final d5 J3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-1171320090);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442183e, y65.d.f432519d, y0Var, 56);
        y0Var.o(false);
        return d5VarA;
    }

    public final d5 K3(j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(866073633);
        Object obj = j1.e1.f275590a;
        d5 d5VarA = r1.c.a(this.f442190o, p0.f442208d, y0Var, 56);
        y0Var.o(false);
        return d5VarA;
    }

    public final boolean L3(ArrayList arrayList) {
        return ((arrayList == null || arrayList.isEmpty()) || kotlin.jvm.internal.o.b(((yo.d) ph5.n0.V(arrayList)).f437952a, "TOP")) ? false : true;
    }

    public final boolean M3(ArrayList arrayList, QueryImageData queryImageData) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(((QueryImageData) it.next()).f50557f, queryImageData.f50557f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean N3(String imagePath) {
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        Iterator it = this.f442194s.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(((QueryImageData) it.next()).f50557f, imagePath)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0120, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:97:0x00e7, B:98:0x00e9], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x018a -> B:123:0x018d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x01b5 -> B:133:0x01b6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(java.util.ArrayList r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z65.n0.O3(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3(ArrayList arrayList) {
        m2.j("MicroMsg.ImageQueryViewModel", Thread.currentThread().getName() + " updateDataFromCustom >> data size: " + arrayList.size(), null);
        if (arrayList.isEmpty()) {
            m2.j("MicroMsg.ImageQueryViewModel", "the data is no need, so spilt dataList is empty", null);
            return;
        }
        androidx.lifecycle.j0 j0Var = this.f442187i;
        Object value = j0Var.getValue();
        v55.l0 l0Var = v55.l0.f378934a;
        androidx.lifecycle.j0 j0Var2 = this.f442188m;
        if (value == null) {
            ArrayList arrayList2 = new ArrayList();
            l0Var.a(arrayList, arrayList2);
            arrayList2.add(0, new yo.d("TOP", new ArrayList()));
            arrayList2.add(new yo.d("BOTTOM", new ArrayList()));
            j0Var.setValue(arrayList2);
            j0Var2.setValue(Integer.valueOf(arrayList2.size() - 1));
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Thread.currentThread().getName());
        sb6.append(" updateDataFromCustom current live data size ");
        Object value2 = j0Var.getValue();
        kotlin.jvm.internal.o.d(value2);
        sb6.append(((ArrayList) value2).size());
        m2.j("MicroMsg.ImageQueryViewModel", sb6.toString(), null);
        Object value3 = j0Var.getValue();
        kotlin.jvm.internal.o.d(value3);
        ArrayList arrayList3 = new ArrayList((Collection) value3);
        l0Var.a(arrayList, arrayList3);
        if (L3(arrayList3)) {
            m2.j("MicroMsg.ImageQueryViewModel", "data num before, add top", null);
            arrayList3.add(0, new yo.d("TOP", new ArrayList()));
        }
        if (!arrayList3.isEmpty()) {
            arrayList3.add(new yo.d("BOTTOM", new ArrayList()));
        }
        j0Var.setValue(arrayList3);
        Object value4 = j0Var.getValue();
        kotlin.jvm.internal.o.d(value4);
        if (((ArrayList) value4).size() > 0) {
            StringBuilder sb7 = new StringBuilder("data num before ");
            sb7.append(j0Var2.getValue());
            sb7.append(", ");
            Object value5 = j0Var.getValue();
            kotlin.jvm.internal.o.d(value5);
            sb7.append(((yo.d) ((ArrayList) value5).get(0)).f437953b.size());
            m2.j("MicroMsg.ImageQueryViewModel", sb7.toString(), null);
        }
        StringBuilder sb8 = new StringBuilder("data num before ");
        sb8.append(j0Var2.getValue());
        sb8.append(", ");
        Object value6 = j0Var.getValue();
        kotlin.jvm.internal.o.d(value6);
        sb8.append(((yo.d) ((ArrayList) value6).get(0)).f437953b.size());
        m2.j("MicroMsg.ImageQueryViewModel", sb8.toString(), null);
        Object value7 = j0Var2.getValue();
        kotlin.jvm.internal.o.d(value7);
        j0Var2.setValue(Integer.valueOf(((Number) value7).intValue() + arrayList.size()));
        m2.j("MicroMsg.ImageQueryViewModel", "data num after " + j0Var2.getValue(), null);
        fs4.j jVar = fs4.j.f233218a;
        jVar.d(this.f442192q.size());
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchResultExpose,  " + yo.o.f438023a, null);
        if (!yo.o.f438023a && !fs4.k.f233239u && fs4.k.f233230l != 0) {
            IntelligentMsgActionLogStruct intelligentMsgActionLogStruct = new IntelligentMsgActionLogStruct();
            intelligentMsgActionLogStruct.f55691s = intelligentMsgActionLogStruct.b("Username", fs4.k.f233220b, true);
            intelligentMsgActionLogStruct.f55676d = intelligentMsgActionLogStruct.b("sessionid", fs4.k.f233221c, true);
            intelligentMsgActionLogStruct.f55678f = 56L;
            intelligentMsgActionLogStruct.f55677e = intelligentMsgActionLogStruct.b("searchsessionid", fs4.k.f233224f, true);
            intelligentMsgActionLogStruct.f55690r = fs4.k.f233227i;
            intelligentMsgActionLogStruct.f55694v = fs4.k.f233235q;
            fs4.k.f233239u = true;
            intelligentMsgActionLogStruct.p(fs4.k.f233225g);
            intelligentMsgActionLogStruct.f55685m = fs4.k.f233230l;
            intelligentMsgActionLogStruct.f55689q = System.currentTimeMillis() - fs4.k.f233237s;
            m2.j("MicroMsg.ImageQueryReporter", "searchResultExpose >> action: " + intelligentMsgActionLogStruct.f55678f, null);
            intelligentMsgActionLogStruct.k();
        }
        p0 p0Var = (p0) this.f442190o.getValue();
        if (kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON")) {
            jVar.e(this.f442193r.size());
        }
    }

    public final void Q3(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f442186h.setValue(text);
        this.f442183e.setValue(y65.d.f432519d);
        if (text.length() == 0) {
            this.f442182d.setValue(new ArrayList());
        }
        ArrayList arrayList = this.f442192q;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f442193r;
        if (size != 0) {
            fs4.j jVar = fs4.j.f233218a;
            jVar.d(arrayList.size());
            jVar.g(arrayList.size());
            p0 p0Var = (p0) this.f442190o.getValue();
            if (kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON")) {
                jVar.e(arrayList2.size());
            }
        }
        m2.j("MicroMsg.ImageQueryReportProvider", "reportSetPrintQuery >> " + text + ", " + yo.o.f438023a, null);
        if (!yo.o.f438023a) {
            fs4.k.f233228j = wk5.i0.r(text, ",", " ", false);
        }
        if (text.length() > 0) {
            m2.j("MicroMsg.ImageQueryReportProvider", "reportInternalReport >> 51, " + yo.o.f438023a, null);
            if (!yo.o.f438023a) {
                fs4.k.f233219a.c(51);
            }
        }
        q2 q2Var = this.f442199x;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        q2 q2Var2 = this.f442198w;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
        this.f442187i.setValue(new ArrayList());
        this.f442188m.setValue(0);
        arrayList.clear();
        arrayList2.clear();
        this.f442194s.clear();
        this.f442195t.clear();
        ((LinkedHashMap) this.f442196u).clear();
        this.f442191p.setValue(a3.j(R.string.fzv));
        q2 q2Var3 = this.f442201z;
        if (q2Var3 != null) {
            o2.a(q2Var3, null, 1, null);
        }
        yo.n nVar = yo.o.f438025c;
        if (nVar != null) {
            nVar.f438017i = null;
            nVar.f438018j = null;
        }
    }

    public final void R3(y65.d type) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(type, "type");
        androidx.lifecycle.j0 j0Var = this.f442183e;
        j0Var.setValue(type);
        ArrayList arrayList2 = new ArrayList();
        int iOrdinal = type.ordinal();
        ArrayList arrayList3 = this.f442193r;
        if (iOrdinal == 0) {
            arrayList = this.f442192q;
        } else if (iOrdinal == 1) {
            arrayList = arrayList3;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            arrayList = this.f442194s;
        }
        v55.l0.f378934a.a(arrayList, arrayList2);
        if (L3(arrayList2)) {
            arrayList2.add(0, new yo.d("TOP", new ArrayList()));
        }
        if (true ^ arrayList2.isEmpty()) {
            arrayList2.add(new yo.d("BOTTOM", new ArrayList()));
        }
        p0 p0Var = (p0) this.f442190o.getValue();
        if (kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON")) {
            this.f442189n.setValue(new ArrayList());
            ((LinkedHashMap) this.f442196u).clear();
            this.B = false;
            y65.d dVar = (y65.d) j0Var.getValue();
            if (!kotlin.jvm.internal.o.b(dVar != null ? dVar.name() : null, "OCR")) {
                D3(arrayList3);
            }
        }
        this.f442188m.setValue(Integer.valueOf(arrayList.size()));
        this.f442187i.setValue(arrayList2);
    }
}
