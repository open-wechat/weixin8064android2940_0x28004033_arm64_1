package zk2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.j9;
import pp2.qa;
import qb2.ge;
import qb2.nc;
import wq4.jp1;
import wq4.ts5;

/* loaded from: classes3.dex */
public final class a4 implements View.OnClickListener {

    /* renamed from: d */
    public final View f445388d;

    /* renamed from: e */
    public final LinkedList f445389e;

    /* renamed from: f */
    public final j5 f445390f;

    /* renamed from: g */
    public final v3 f445391g;

    /* renamed from: h */
    public final String f445392h;

    /* renamed from: i */
    public final View f445393i;

    /* renamed from: m */
    public final View f445394m;

    /* renamed from: n */
    public final TextView f445395n;

    /* renamed from: o */
    public final TextView f445396o;

    /* renamed from: p */
    public final TextView f445397p;

    /* renamed from: q */
    public final vk2.r f445398q;

    public a4(View root, LinkedList shoppingListData, j5 config, v3 v3Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(shoppingListData, "shoppingListData");
        kotlin.jvm.internal.o.g(config, "config");
        this.f445388d = root;
        this.f445389e = shoppingListData;
        this.f445390f = config;
        this.f445391g = v3Var;
        this.f445392h = "FinderLiveShoppingEditWidget";
        TextView textView = (TextView) root.findViewById(R.id.muz);
        WeImageView weImageView = (WeImageView) root.findViewById(R.id.mux);
        TextView textView2 = (TextView) root.findViewById(R.id.muy);
        this.f445393i = root.findViewById(R.id.od7);
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.muq);
        View viewFindViewById = root.findViewById(R.id.mun);
        this.f445394m = viewFindViewById;
        this.f445395n = (TextView) root.findViewById(R.id.mus);
        TextView textView3 = (TextView) root.findViewById(R.id.mur);
        this.f445396o = textView3;
        TextView textView4 = (TextView) root.findViewById(R.id.mup);
        this.f445397p = textView4;
        vk2.r rVar = new vk2.r(false, 1, null);
        this.f445398q = rVar;
        androidx.recyclerview.widget.f1 f1Var = new androidx.recyclerview.widget.f1(new w3(this));
        viewFindViewById.setOnClickListener(this);
        weImageView.setOnClickListener(this);
        md2.k4.b3(md2.k4.f304092a, weImageView, 0, 0, 6, null);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView4.setOnClickListener(this);
        rVar.f383883o = new u3(this, rVar);
        recyclerView.setAdapter(rVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        f1Var.h(recyclerView);
        oj.o0(textView.getPaint(), 0.8f);
    }

    public static void c(a4 a4Var, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        vk2.r rVar = a4Var.f445398q;
        if (!z16) {
            if (z17) {
                a4Var.f445388d.animate().translationY(nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y).setListener(new y3(a4Var)).start();
                return;
            }
            Iterator it = rVar.f383880i.iterator();
            while (it.hasNext()) {
                ((vk2.e) it.next()).f383745b = false;
            }
            View view = a4Var.f445388d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "setVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "setVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = a4Var.f445388d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "setVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "setVisible", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rVar.getClass();
        LinkedList dataList = a4Var.f445389e;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        j5 priceViewConfig = a4Var.f445390f;
        kotlin.jvm.internal.o.g(priceViewConfig, "priceViewConfig");
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : dataList) {
            if (!(((sf2.j5) obj2) instanceof qd2.m0)) {
                arrayList3.add(obj2);
            }
        }
        StringBuilder sb6 = new StringBuilder("updateProductList otherItem:");
        Iterator it5 = arrayList3.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("[" + i17 + ',' + ((sf2.j5) next).getItemId() + ']');
            i17 = i18;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShoppingEditAdapter", sb6.toString(), null);
        ArrayList arrayList4 = rVar.f383880i;
        arrayList4.clear();
        rVar.f383881m.clear();
        ArrayList arrayList5 = new ArrayList(ph5.d0.q(dataList, 10));
        Iterator it6 = dataList.iterator();
        while (it6.hasNext()) {
            arrayList5.add(new vk2.e((sf2.j5) it6.next(), false, 2, null));
        }
        arrayList4.addAll(arrayList5);
        rVar.G(arrayList4, "updateProductList dataList");
        rVar.f383882n = priceViewConfig;
        rVar.notifyDataSetChanged();
        a4Var.a(false);
        a4Var.b();
    }

    public final void a(boolean z16) {
        TextView textView = this.f445396o;
        TextView textView2 = this.f445397p;
        if (z16) {
            textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.o8));
            textView2.setEnabled(true);
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.o8));
            textView.setEnabled(true);
            return;
        }
        textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
        textView2.setEnabled(false);
        textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
        textView.setEnabled(false);
    }

    public final void b() {
        int iH = this.f445398q.H();
        TextView textView = this.f445395n;
        if (iH > 0) {
            textView.setText(textView.getContext().getString(R.string.edv, Integer.valueOf(iH)));
            textView.setVisibility(0);
        } else {
            textView.setText("");
            textView.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        sf2.j5 j5Var;
        jp1 jp1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v3 v3Var = this.f445391g;
        vk2.r rVar = this.f445398q;
        if (numValueOf != null && numValueOf.intValue() == R.id.mux) {
            if (((ArrayList) rVar.F()).isEmpty()) {
                if (v3Var != null) {
                    ArrayList allList = rVar.f383881m;
                    kotlin.jvm.internal.o.g(allList, "allList");
                    xk2.j jVar = ((xk2.f) v3Var).f424427a;
                    jVar.f424434b.a(allList, true);
                    jVar.f424433a.finish();
                }
            } else if (v3Var != null) {
                List listF = rVar.F();
                xk2.j jVar2 = ((xk2.f) v3Var).f424427a;
                jVar2.f424434b.a(listF, false);
                jVar2.f424433a.finish();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.muy) {
            if (v3Var != null) {
                xk2.e eVar = ((xk2.f) v3Var).f424427a.f424434b;
                ts5 ts5Var = eVar.f424425f;
                Object objValueOf = "";
                if (ts5Var == null || (string = ts5Var.getString(0)) == null) {
                    string = "";
                }
                ts5 ts5Var2 = eVar.f424425f;
                if (ts5Var2 == null || (string2 = ts5Var2.getString(1)) == null) {
                    string2 = "";
                }
                ts5 ts5Var3 = eVar.f424425f;
                long j16 = ts5Var3 != null ? ts5Var3.getLong(2) : 0L;
                ts5 ts5Var4 = eVar.f424425f;
                long j17 = ts5Var4 != null ? ts5Var4.getLong(3) : 0L;
                ts5 ts5Var5 = eVar.f424425f;
                if (ts5Var5 == null || (string3 = ts5Var5.getString(4)) == null) {
                    string3 = "";
                }
                ts5 ts5Var6 = eVar.f424425f;
                if (ts5Var6 == null || (string4 = ts5Var6.getString(5)) == null) {
                    string4 = "";
                }
                ts5 ts5Var7 = eVar.f424425f;
                if (ts5Var7 == null || (string5 = ts5Var7.getString(6)) == null) {
                    string5 = "";
                }
                ts5 ts5Var8 = eVar.f424425f;
                if (ts5Var8 == null || (string6 = ts5Var8.getString(7)) == null) {
                    string6 = "";
                }
                String string7 = x8.r0().toString();
                j11.w0 w0Var = new j11.w0();
                w0Var.f275952b = string;
                uk2.b2 b2Var = uk2.b2.f373613a;
                w0Var.f275960f = b2Var.a(string2, j16);
                w0Var.f275965i = new ge();
                w0Var.f275967k = 1176;
                w0Var.f275968l = "post_live_add:" + j17 + ':' + string3 + "::" + string4 + ':' + string7 + ':' + string5 + ':' + string6;
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                yc2.h4 h4Var = yc2.h0.f433913i;
                String sceneNote = w0Var.f275968l;
                kotlin.jvm.internal.o.f(sceneNote, "sceneNote");
                h4Var.getClass();
                h4Var.f433959n = sceneNote;
                ux1.i iVar = ux1.o.f376758a;
                kotlin.jvm.internal.o.g(string7, "<set-?>");
                ux1.o.f376774q = string7;
                j9 j9Var = (j9) bv4.n0.c(j9.class);
                String appId = w0Var.f275952b;
                kotlin.jvm.internal.o.f(appId, "appId");
                ((fk2.f3) j9Var).Xe(3L, appId, string7, 1176L, string4, "post_live_add", string5);
                b2Var.k(w0Var);
                tb2.e eVar2 = nc.E;
                if (eVar2 != null) {
                    qb2.d4.f334257a.m(eVar.f424420a, eVar2, w0Var, true, new xk2.a(eVar));
                }
                JSONObject jSONObject = new JSONObject();
                yc2.p2[] p2VarArr = yc2.p2.f434243d;
                jSONObject.put("type", 2);
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                jSONObject.put("sessionid", h4Var.f433959n);
                jSONObject.put("shopwindowid", "");
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                h4Var.Y = true;
                tb2.e eVar3 = tb2.e.f363001m;
                jSONObject.put("appid", eVar3 != null ? ((zd2.c6) eVar3.a(zd2.c6.class)).A : null);
                tb2.e eVar4 = tb2.e.f363001m;
                long j18 = (eVar4 == null || (jp1Var = ((zd2.x0) eVar4.a(zd2.x0.class)).f444317q) == null) ? -1L : jp1Var.getLong(0);
                if (j18 < 0) {
                    jSONObject.put("liveid", "");
                } else {
                    ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                    jSONObject.put("liveid", fx1.b.s(j18));
                }
                jSONObject.put("clickid", ux1.o.f376774q);
                ux1.o.f376774q = "";
                tb2.e eVar5 = tb2.e.f363001m;
                if (eVar5 != null && (j5Var = ((zd2.c6) eVar5.a(zd2.c6.class)).f443668w) != null) {
                    objValueOf = Long.valueOf(j5Var.getItemId());
                }
                jSONObject.put("productid", objValueOf);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.L6((qa) mVarC, yc2.i4.f434010o, jSONObject.toString(), null, 4, null);
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.mur) {
            ArrayList arrayList2 = rVar.f383880i;
            try {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((vk2.e) next).f383745b) {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    if (!((vk2.e) next2).f383745b) {
                        arrayList4.add(next2);
                    }
                }
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                arrayList2.addAll(arrayList4);
                rVar.G(arrayList2, "after moveSelectItem");
            } catch (Exception e16) {
                j42.c.a(e16, "FinderLiveShoppingEditAdapter,moveSelectItem:");
            }
            rVar.notifyDataSetChanged();
            Iterator it6 = rVar.f383880i.iterator();
            while (it6.hasNext()) {
                ((vk2.e) it6.next()).f383745b = false;
            }
            a(false);
            b();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.mup) {
            x3 x3Var = new x3(this);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.g(com.tencent.mm.sdk.platformtools.a3.k(R.string.mou, Integer.valueOf(rVar.H())));
            r1Var.a(true);
            r1Var.m(R.string.mot);
            r1Var.j(com.tencent.mm.sdk.platformtools.a3.j(R.string.mos));
            r1Var.b(new z3(x3Var));
            r1Var.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingEditWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
