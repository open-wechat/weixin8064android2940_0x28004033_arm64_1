package yc2;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sf2.j5;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f434669a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f434670b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f434671c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f434672d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f434673e;

    /* renamed from: f, reason: collision with root package name */
    public int f434674f;

    /* renamed from: h, reason: collision with root package name */
    public int f434676h;

    /* renamed from: g, reason: collision with root package name */
    public long f434675g = -1;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f434677i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f434678j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f434679k = new HashMap();

    public x(v0 v0Var) {
        this.f434669a = v0Var;
    }

    public final String a(j5 j5Var, String str, int i16, u1 u1Var, String str2) {
        String str3;
        long itemId = j5Var.getItemId();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(itemId);
        HashMap map = this.f434677i;
        if (map.containsKey(strS)) {
            str3 = strS;
        } else {
            b0 b0Var = d0.A;
            h65.c cVarA = b0Var.a(j5Var);
            kotlin.jvm.internal.o.d(strS);
            Object objA = cVarA.a(0);
            kotlin.jvm.internal.o.f(objA, "$1(...)");
            long jLongValue = ((Number) objA).longValue();
            Object objA2 = cVarA.a(1);
            kotlin.jvm.internal.o.f(objA2, "$2(...)");
            int iIntValue = ((Number) objA2).intValue();
            String strB = b0Var.b(j5Var);
            c0 c0Var = c0.f433764d;
            Object objA3 = cVarA.a(2);
            kotlin.jvm.internal.o.f(objA3, "$3(...)");
            d0 d0Var = new d0(j5Var, str, i16, strS, itemId, jLongValue, u1Var, str2, iIntValue, strB, c0Var, false, ((Boolean) objA3).booleanValue(), 0, null, null, null, null, 0L, null, this.f434674f, this.f434675g, this.f434676h, null, null, null, 59760640, null);
            str3 = strS;
            map.put(str3, d0Var);
            v0 v0Var = this.f434669a;
            if (v0Var != null) {
                ((b) v0Var).a(d0Var, false);
            }
        }
        kotlin.jvm.internal.o.d(str3);
        return str3;
    }

    public final void b(ArrayList arrayList) {
        Iterator it = this.f434677i.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            if (!arrayList.contains(entry.getKey())) {
                it.remove();
                if (this.f434669a != null) {
                    Object value = entry.getValue();
                    kotlin.jvm.internal.o.f(value, "<get-value>(...)");
                }
            }
        }
    }

    public final void c(WxRecyclerAdapter wxRecyclerAdapter, RecyclerView.LayoutManager layoutManager, u1 u1Var, String str, boolean z16) {
        int iW;
        int iY;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr = new int[staggeredGridLayoutManager.f7602d];
            staggeredGridLayoutManager.u(iArr);
            int[] iArr2 = new int[staggeredGridLayoutManager.f7602d];
            staggeredGridLayoutManager.v(iArr2);
            iW = Math.min(iArr[0], iArr[1]);
            iY = Math.max(iArr2[0], iArr2[1]);
        } else {
            if (!(layoutManager instanceof GridLayoutManager)) {
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            iW = gridLayoutManager.w();
            iY = gridLayoutManager.y();
        }
        int iX = wxRecyclerAdapter.X();
        ArrayList arrayList = new ArrayList();
        List data = wxRecyclerAdapter.getData();
        if ((true ^ data.isEmpty()) && iW <= iY) {
            while (true) {
                int i16 = iW - iX;
                if (i16 < 0) {
                    i16 = iW;
                }
                if (i16 < data.size() && i16 >= 0) {
                    j5 j5Var = (j5) data.get(i16);
                    arrayList.add(a(j5Var, j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject().getUserName() : "", iW, u1Var, str));
                }
                if (iW == iY) {
                    break;
                } else {
                    iW++;
                }
            }
        }
        b(arrayList);
        arrayList.clear();
    }

    public final void d(WxRecyclerAdapter wxRecyclerAdapter, StaggeredGridLayoutManager staggeredGridLayoutManager, u1 u1Var, String str) {
        int i16;
        int i17;
        boolean z16;
        boolean z17;
        int i18;
        int i19;
        u1 u1Var2;
        String str2;
        Iterator it;
        int i26;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = staggeredGridLayoutManager;
        int[] iArr = new int[staggeredGridLayoutManager2.f7602d];
        staggeredGridLayoutManager2.u(iArr);
        int[] iArr2 = new int[staggeredGridLayoutManager2.f7602d];
        staggeredGridLayoutManager2.v(iArr2);
        int iX = wxRecyclerAdapter.X();
        boolean z18 = false;
        boolean z19 = true;
        int iMin = Math.min(iArr[0], iArr[1]);
        int iMax = Math.max(iArr2[0], iArr2[1]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List data = wxRecyclerAdapter.getData();
        boolean z26 = !data.isEmpty();
        HashMap map = this.f434677i;
        if (z26 && iMin <= iMax) {
            int i27 = iMin;
            while (true) {
                if (staggeredGridLayoutManager2.findViewByPosition(i27) != null && data.size() > (i16 = iX + i27)) {
                    Object obj = data.get(i16);
                    if (obj instanceof sf2.g1) {
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it5 = ((sf2.g1) obj).f355363e.iterator();
                        while (it5.hasNext()) {
                            j5 j5Var = (j5) it5.next();
                            long itemId = j5Var.getItemId();
                            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                            String strS = fx1.b.s(itemId);
                            if (this.f434679k.containsKey(strS)) {
                                if (map.containsKey(strS)) {
                                    it = it5;
                                    i26 = iX;
                                } else {
                                    b0 b0Var = d0.A;
                                    h65.c cVarA = b0Var.a(j5Var);
                                    it = it5;
                                    String username = j5Var instanceof sf2.h1 ? ((sf2.h1) j5Var).f355383d.getUsername() : "";
                                    kotlin.jvm.internal.o.d(strS);
                                    i26 = iX;
                                    Object objA = cVarA.a(0);
                                    kotlin.jvm.internal.o.f(objA, "$1(...)");
                                    long jLongValue = ((Number) objA).longValue();
                                    Object objA2 = cVarA.a(1);
                                    kotlin.jvm.internal.o.f(objA2, "$2(...)");
                                    int iIntValue = ((Number) objA2).intValue();
                                    String strB = b0Var.b(j5Var);
                                    c0 c0Var = c0.f433764d;
                                    Object objA3 = cVarA.a(2);
                                    kotlin.jvm.internal.o.f(objA3, "$3(...)");
                                    d0 d0Var = new d0(j5Var, username, i27, strS, itemId, jLongValue, u1Var, str, iIntValue, strB, c0Var, ((Boolean) objA3).booleanValue(), false, 0, null, null, null, null, 0L, null, this.f434674f, this.f434675g, this.f434676h, null, null, null, 59764736, null);
                                    if (j5Var instanceof sf2.k1) {
                                        d0Var.f433808g = u1.f434585e;
                                    }
                                    map.put(strS, d0Var);
                                    v0 v0Var = this.f434669a;
                                    if (v0Var != null) {
                                        ((b) v0Var).a(d0Var, false);
                                    }
                                }
                                arrayList3.add(strS);
                                it5 = it;
                                iX = i26;
                            } else {
                                arrayList4.add(strS);
                            }
                        }
                        i17 = iX;
                        h65.b bVarC = h65.j.c(arrayList3, arrayList4);
                        z16 = false;
                        arrayList.addAll((Collection) bVarC.a(0));
                        z17 = true;
                        arrayList2.addAll((Collection) bVarC.a(1));
                        i19 = i27;
                    } else {
                        i17 = iX;
                        z16 = z18;
                        z17 = z19;
                        if (obj instanceof BaseFinderFeed) {
                            String userName = ((BaseFinderFeed) obj).getFeedObject().getUserName();
                            m1 m1Var = m1.f434097d;
                            if (kotlin.jvm.internal.o.b(str, "temp_10")) {
                                u1Var2 = u1.f434586f;
                                str2 = "15";
                            } else {
                                u1Var2 = u1Var;
                                str2 = str;
                            }
                            i18 = i27;
                            arrayList.add(a((j5) obj, userName, i27, u1Var2, str2));
                        } else {
                            i18 = i27;
                            if ((obj instanceof j5 ? (j5) obj : null) != null) {
                                arrayList.add(a((j5) obj, "", i18, u1Var, str));
                            }
                        }
                        i19 = i18;
                    }
                } else {
                    i19 = i27;
                    i17 = iX;
                    z16 = z18;
                    z17 = z19;
                }
                if (i19 == iMax) {
                    break;
                }
                i27 = i19 + 1;
                z18 = z16;
                z19 = z17;
                iX = i17;
                staggeredGridLayoutManager2 = staggeredGridLayoutManager;
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            map.remove((String) it6.next());
        }
        b(arrayList);
        arrayList.clear();
        arrayList2.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012d A[LOOP:1: B:9:0x0050->B:58:0x012d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a A[EDGE_INSN: B:77:0x013a->B:60:0x013a BREAK  A[LOOP:1: B:9:0x0050->B:58:0x012d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(pp2.wa r26, androidx.recyclerview.widget.StaggeredGridLayoutManager r27, yc2.u1 r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.x.e(pp2.wa, androidx.recyclerview.widget.StaggeredGridLayoutManager, yc2.u1, java.lang.String):void");
    }
}
