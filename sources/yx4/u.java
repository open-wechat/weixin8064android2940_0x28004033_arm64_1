package yx4;

import android.content.Context;
import android.util.Pair;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.v7;
import com.tencent.mm.xeffect.WeChatCls;
import dz0.ua;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import vj.a8;
import yo.r0;
import yo.y0;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a */
    public final RecyclerView f440320a;

    /* renamed from: b */
    public final Context f440321b;

    /* renamed from: c */
    public r f440322c;

    public u(RecyclerView sugRv, Context activity) {
        kotlin.jvm.internal.o.g(sugRv, "sugRv");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f440320a = sugRv;
        this.f440321b = activity;
        sugRv.N(new s(activity));
    }

    public final void a(di5.l callback, di5.l lVar) {
        v7 v7Var;
        int i16;
        String strNGetLabelnameByLabelid;
        kotlin.jvm.internal.o.g(callback, "callback");
        ((ua) ((a8) n0.c(a8.class))).getClass();
        String str = yo.o.f438024b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            lf0.e eVar = new lf0.e("[[12, 15], [14, 115], [13], [17], [2, 18], [4,27,28], [5], [6,80], [32, 223], [33], [7], [8, 89, 373, 446], [93, 403], [94, 414]]");
            int length = eVar.length();
            for (int i17 = 0; i17 < length; i17++) {
                lf0.e eVarA = eVar.a(i17);
                ArrayList arrayList3 = new ArrayList();
                int length2 = eVarA.length();
                for (int i18 = 0; i18 < length2; i18++) {
                    arrayList3.add(String.valueOf(eVarA.getInt(i18)));
                }
                arrayList2.add(arrayList3);
            }
        } catch (lf0.f unused) {
            m2.e("MicroMsg.SugListDataManager", "parse json error", null);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ArrayList arrayList4 = (ArrayList) it.next();
            r0 r0Var = r0.f438043a;
            Object obj = arrayList4.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            int i19 = Integer.parseInt((String) obj);
            String strD = k2.d();
            al4.e eVar2 = r0.f438045c;
            if (eVar2 != null) {
                kotlin.jvm.internal.o.d(strD);
                long j16 = eVar2.f4159a;
                if (j16 == 0) {
                    m2.e("MicroMsg.WeChatClsManager", "getLabelNameByLabelId >> weChatClsHandle no init", null);
                } else {
                    strNGetLabelnameByLabelid = WeChatCls.nGetLabelnameByLabelid(j16, i19, strD);
                    m2.j("MicroMsg.WeChatClsManager", "labelId: " + i19 + " labelName: " + strNGetLabelnameByLabelid + ", lan: " + strD, null);
                    if (strNGetLabelnameByLabelid == null) {
                    }
                }
                strNGetLabelnameByLabelid = "";
            } else {
                strNGetLabelnameByLabelid = null;
            }
            if (strNGetLabelnameByLabelid == null) {
                break;
            }
            if (strNGetLabelnameByLabelid.length() > 0) {
                arrayList.add(new Pair(strNGetLabelnameByLabelid, arrayList4));
            }
        }
        m2.j("MicroMsg.SugListDataManager", "result: " + arrayList.size(), null);
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList.isEmpty()) {
            ArrayList arrayList6 = new ArrayList();
            int i26 = 0;
            while (true) {
                v7Var = v7.f183842a;
                if (i26 >= 6) {
                    break;
                }
                ArrayList arrayList7 = (ArrayList) ((Pair) arrayList.get(i26)).second;
                kotlin.jvm.internal.o.d(arrayList7);
                Iterator it5 = arrayList7.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        if (((ArrayList) v7Var.e((String) it5.next(), str)).size() > 0) {
                            arrayList6.add(arrayList.get(i26));
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i26++;
            }
            arrayList5.addAll(arrayList6);
            ArrayList arrayList8 = new ArrayList();
            TreeMap treeMap = new TreeMap(y0.f438110d);
            int size = arrayList.size();
            for (i16 = 6; i16 < size; i16++) {
                ArrayList arrayList9 = (ArrayList) ((Pair) arrayList.get(i16)).second;
                kotlin.jvm.internal.o.d(arrayList9);
                Iterator it6 = arrayList9.iterator();
                int size2 = 0;
                while (it6.hasNext()) {
                    size2 += ((ArrayList) v7Var.e((String) it6.next(), str)).size();
                }
                if (size2 != 0) {
                    if (treeMap.containsKey(Integer.valueOf(size2))) {
                        ArrayList arrayList10 = (ArrayList) treeMap.get(Integer.valueOf(size2));
                        if (arrayList10 != null) {
                            arrayList10.add(arrayList.get(i16));
                        }
                    } else {
                        Integer numValueOf = Integer.valueOf(size2);
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(arrayList.get(i16));
                        treeMap.put(numValueOf, arrayList11);
                    }
                }
            }
            Iterator it7 = treeMap.entrySet().iterator();
            while (it7.hasNext()) {
                Iterator it8 = ((Iterable) ((Map.Entry) it7.next()).getValue()).iterator();
                while (it8.hasNext()) {
                    arrayList8.add((Pair) it8.next());
                }
            }
            arrayList5.addAll(arrayList8);
        }
        boolean zIsEmpty = arrayList5.isEmpty();
        RecyclerView recyclerView = this.f440320a;
        if (zIsEmpty) {
            recyclerView.setVisibility(8);
        } else {
            recyclerView.setVisibility(0);
        }
        if (lVar != null) {
            lVar.invoke(arrayList5);
        }
        this.f440322c = new r(arrayList5, new t(callback, arrayList5));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f440321b);
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.f440322c);
    }
}
