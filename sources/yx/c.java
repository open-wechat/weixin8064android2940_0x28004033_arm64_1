package yx;

import android.content.Context;
import android.util.SparseArray;
import ao1.f;
import bv4.n0;
import c90.v0;
import com.tencent.mm.R;
import com.tencent.mm.feature.ecs.gift.ui.EcsGiftExclusiveSelectContactUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.u;
import com.tencent.mm.ui.contact.z4;
import d90.g1;
import ht4.x0;
import ht4.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.g0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class c extends z4 implements x0 {

    /* renamed from: n */
    public final a f440175n;

    /* renamed from: o */
    public HashMap f440176o;

    /* renamed from: p */
    public SparseArray f440177p;

    /* renamed from: q */
    public List f440178q;

    /* renamed from: r */
    public final List f440179r;

    /* renamed from: s */
    public int f440180s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, a option) {
        super(mMBaseSelectContactUI, list, z16, z17);
        o.g(option, "option");
        this.f440178q = new ArrayList();
        this.f440179r = new ArrayList();
        m2.j("MicroMsg.EcsGiftSelectContactAdapter", "create EcsGiftSelectContactAdapter", null);
        this.f440175n = option;
        ((zn1.a) ((f) j1.s(f.class))).a().g1(option.f440173c);
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        s();
    }

    @Override // ht4.x0
    public void g(int i16, y0 y0Var, Object obj) {
        m2.j("MicroMsg.EcsGiftSelectContactAdapter", "onNotifyChange event = " + i16, null);
        if (obj == null) {
            m2.j("MicroMsg.EcsGiftSelectContactAdapter", "onNotifyChange obj is null", null);
            return;
        }
        d3 d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L(obj.toString());
        if (d3VarL == null || !d3VarL.u2()) {
            return;
        }
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int size = this.f440178q.size();
        SparseArray sparseArray = this.f440177p;
        return size + (sparseArray != null ? sparseArray.size() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        u uVar;
        SparseArray sparseArray = this.f440177p;
        o.d(sparseArray);
        boolean z16 = false;
        if (sparseArray.indexOfKey(i16) >= 0) {
            SparseArray sparseArray2 = this.f440177p;
            o.d(sparseArray2);
            Object obj = sparseArray2.get(i16);
            o.f(obj, "get(...)");
            xx.d dVar = new xx.d(i16);
            dVar.f428141x = (String) obj;
            dVar.f193912c = false;
            if (i16 == 0 && this.f440180s > 0) {
                z16 = true;
            }
            dVar.f428142y = z16;
            uVar = dVar;
        } else {
            int i17 = i16;
            int i18 = 0;
            do {
                SparseArray sparseArray3 = this.f440177p;
                o.d(sparseArray3);
                if (i18 > sparseArray3.size()) {
                    break;
                }
                SparseArray sparseArray4 = this.f440177p;
                o.d(sparseArray4);
                if (sparseArray4.indexOfKey(i17) >= 0) {
                    i18++;
                }
                i17--;
            } while (i17 >= 0);
            d3 d3Var = ((d) ((ArrayList) this.f440178q).get(i16 - i18)).f440182b;
            u uVar2 = new u(i16);
            uVar2.f(d3Var);
            a aVar = this.f440175n;
            if (!x8.K0(aVar.f440173c)) {
                uVar2.f193926q = aVar.f440173c;
            }
            if (d3.E4(d3Var.h1())) {
                uVar2.f193914e = false;
                uVar2.f193917h = false;
                uVar2.f193916g = false;
                uVar2.E = true;
            } else {
                uVar2.f193914e = this.f194114f;
                uVar2.f193917h = this.f194115g;
                uVar2.E = false;
            }
            uVar2.f193912c = false;
            uVar2.F = false;
            uVar = uVar2;
        }
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        m2.j("MicroMsg.EcsGiftSelectContactAdapter", "finish!", null);
        this.f440178q.clear();
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d item) {
        o.g(item, "item");
        int i16 = item.f193911b + 1;
        SparseArray sparseArray = this.f440177p;
        o.d(sparseArray);
        return sparseArray.indexOfKey(i16) >= 0;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        String str = null;
        m2.j("MicroMsg.EcsGiftSelectContactAdapter", "res data", null);
        ((ArrayList) this.f440178q).clear();
        ArrayList arrayList = (ArrayList) this.f440179r;
        arrayList.clear();
        HashMap map = this.f440176o;
        if (map != null) {
            map.clear();
        } else {
            this.f440176o = new HashMap();
        }
        SparseArray sparseArray = this.f440177p;
        if (sparseArray != null) {
            sparseArray.clear();
        } else {
            this.f440177p = new SparseArray();
        }
        a aVar = this.f440175n;
        boolean z16 = aVar.f440171a;
        Object obj = this.f194112d;
        if (z16) {
            List listO1 = !x8.K0(aVar.f440172b) ? x8.O1(aVar.f440172b, ",") : null;
            if (x8.L0(listO1)) {
                ((ArrayList) this.f440178q).clear();
            } else {
                int i16 = 1;
                if (listO1 != null) {
                    ((ArrayList) this.f440178q).clear();
                    int size = listO1.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n((String) listO1.get(i17), true);
                        e2 e2VarG0 = !x8.K0(aVar.f440173c) ? ((zn1.a) ((f) j1.s(f.class))).a().G0(aVar.f440173c) : null;
                        g1 g1Var = (g1) n0.c(g1.class);
                        o.d(d3VarN);
                        ((v0) g1Var).getClass();
                        ((ArrayList) this.f440178q).add(new d(t25.b.f360362a.c(0, d3VarN, e2VarG0), d3VarN));
                    }
                }
                if (((ArrayList) this.f440178q).size() > 0) {
                    g0.t(this.f440178q, b.f440174d);
                    List listQ0 = ph5.n0.Q0(this.f440178q);
                    ArrayList arrayList2 = new ArrayList();
                    ((ArrayList) this.f440178q).clear();
                    int size2 = listQ0.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        if (d3.d4(((d) listQ0.get(i18)).f440182b.h1())) {
                            ((ArrayList) this.f440178q).add(listQ0.get(i18));
                        } else {
                            arrayList2.add(listQ0.get(i18));
                        }
                    }
                    this.f440180s = ((ArrayList) this.f440178q).size();
                    this.f440178q = ph5.n0.T0(ph5.n0.r0(this.f440178q, arrayList2));
                }
                arrayList.add("\u1f50d");
                if (this.f440180s > 0) {
                    o.e(obj, "null cannot be cast to non-null type android.content.Context");
                    String string = ((Context) obj).getString(R.string.nc_);
                    o.f(string, "getString(...)");
                    t(0, string);
                    arrayList.add("openIm");
                } else {
                    i16 = 0;
                }
                Iterator it = ((ArrayList) this.f440178q).iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    int i26 = i19 + 1;
                    d dVar = (d) it.next();
                    int i27 = this.f440180s;
                    if (i19 < i27) {
                        i19 = i26;
                    } else {
                        String str2 = dVar.f440181a.f360365c;
                        if (i19 != i27 || str2 == null) {
                            if (str != null && !o.b(str2, str) && str2 != null) {
                                t(i19 + i16, str2);
                                arrayList.add(str2);
                            }
                            i19 = i26;
                            str = str2;
                        } else {
                            t(i19 + i16, str2);
                            arrayList.add(str2);
                        }
                        i16++;
                        i19 = i26;
                        str = str2;
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.feature.ecs.gift.ui.EcsGiftExclusiveSelectContactUI");
            EcsGiftExclusiveSelectContactUI ecsGiftExclusiveSelectContactUI = (EcsGiftExclusiveSelectContactUI) obj;
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            ecsGiftExclusiveSelectContactUI.F = strArr;
            AlphabetScrollBar alphabetScrollBar = ecsGiftExclusiveSelectContactUI.f193523f;
            if (alphabetScrollBar != null) {
                alphabetScrollBar.setAlphabet(strArr);
            }
        }
        m2.j("MicroMsg.EcsGiftSelectContactAdapter", "memberList:%d headerPosMap=%s", Integer.valueOf(((ArrayList) this.f440178q).size()), String.valueOf(this.f440176o));
        h();
        notifyDataSetChanged();
    }

    public final void t(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f440176o;
        o.d(map);
        map.put(str, numValueOf);
        SparseArray sparseArray = this.f440177p;
        o.d(sparseArray);
        sparseArray.put(i16, str);
    }
}
