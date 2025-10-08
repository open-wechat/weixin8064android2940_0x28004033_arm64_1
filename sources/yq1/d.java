package yq1;

import android.view.View;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ym5.l;
import zq1.f;

/* loaded from: classes14.dex */
public abstract class d {
    public static c a(String str, Object obj) {
        or1.a aVarC;
        Map map;
        if (l.e(str) || obj == null || (aVarC = zr1.a.c(obj)) == null) {
            return null;
        }
        c cVar = new c();
        cVar.f438679a = String.valueOf(br1.a.k(aVarC));
        cr1.b bVarJ = br1.a.j(aVarC, false);
        if (bVarJ != null) {
            String str2 = bVarJ.f205505b;
            if (str2 == null) {
                str2 = "";
            }
            cVar.a("page_name", str2);
            String str3 = bVarJ.f205506c;
            if (str3 == null) {
                str3 = "";
            }
            cVar.a("page_title", str3);
            cVar.a("biz_group_id", Integer.valueOf(bVarJ.f205507d));
            cVar.a("page_stp", Integer.valueOf(bVarJ.f205518o));
            if (aVarC.f321476f) {
                f fVar = kq1.a.ya().f293567m;
                if (fVar != null) {
                    cr1.b bVarJ2 = br1.a.j(fVar.f446978b, false);
                    cVar.a("source_view_id", bVarJ2 == null ? "" : bVarJ2.f205521r);
                }
            } else {
                cVar.a("source_view_id", bVarJ.f205521r);
            }
            Map map2 = bVarJ.f205508e;
            if (map2 != null && ((ConcurrentHashMap) map2).size() > 0) {
                cVar.b(map2);
            }
            Map map3 = bVarJ.f205511h;
            if (map3 != null && (map = (Map) ((ConcurrentHashMap) map3).get(str)) != null && map.size() > 0) {
                cVar.b(map);
            }
        }
        Map mapB = er1.a.b(str, br1.a.j(aVarC, false));
        if (mapB != null && ((HashMap) mapB).size() > 0) {
            cVar.b(mapB);
        }
        cr1.b bVarJ3 = br1.a.j(aVarC, false);
        cr1.b bVar = bVarJ3 == null ? null : bVarJ3.f205509f;
        if (bVar != null) {
            HashMap map4 = new HashMap();
            map4.put("page_id", Integer.valueOf(bVar.f205504a));
            map4.put("biz_group_id", Integer.valueOf(bVar.f205507d));
            String str4 = bVar.f205505b;
            if (str4 == null) {
                str4 = "";
            }
            map4.put("page_name", str4);
            String str5 = bVar.f205506c;
            if (str5 == null) {
                str5 = "";
            }
            map4.put("page_title", str5);
            map4.put("page_stp", Integer.valueOf(bVar.f205518o));
            map4.put("in_time", Long.valueOf(bVar.f205519p));
            Map map5 = bVar.f205508e;
            if (map5 != null && ((ConcurrentHashMap) map5).size() > 0) {
                map4.putAll(map5);
            }
            Map mapB2 = er1.a.b(str, bVar);
            if (mapB2 != null && ((HashMap) mapB2).size() > 0) {
                map4.putAll(mapB2);
            }
            cVar.a("ref_page", map4);
        }
        cr1.b bVarJ4 = br1.a.j(aVarC, false);
        cr1.b bVar2 = bVarJ4 != null ? bVarJ4.f205510g : null;
        if (bVar2 != null) {
            HashMap map6 = new HashMap();
            map6.put("page_id", Integer.valueOf(bVar2.f205504a));
            map6.put("biz_group_id", Integer.valueOf(bVar2.f205507d));
            String str6 = bVar2.f205505b;
            if (str6 == null) {
                str6 = "";
            }
            map6.put("page_name", str6);
            String str7 = bVar2.f205506c;
            map6.put("page_title", str7 != null ? str7 : "");
            map6.put("page_stp", Integer.valueOf(bVar2.f205518o));
            map6.put("in_time", Long.valueOf(bVar2.f205520q));
            Map map7 = bVar2.f205508e;
            if (map7 != null && ((ConcurrentHashMap) map7).size() > 0) {
                map6.putAll(map7);
            }
            Map mapB3 = er1.a.b(str, bVar2);
            if (mapB3 != null && ((HashMap) mapB3).size() > 0) {
                map6.putAll(mapB3);
            }
            cVar.a("source_page", map6);
        }
        return cVar;
    }

    public static List b(String str, Object obj) {
        ArrayList<cr1.c> arrayList;
        WeakReference weakReference;
        Map map;
        Map map2;
        if (!l.e(str) && obj != null && zr1.a.n(obj)) {
            if (obj instanceof View) {
                arrayList = new ArrayList();
                View view = (View) obj;
                for (int i16 = 0; i16 < 100; i16++) {
                    cr1.c cVarL = br1.a.l(view, false);
                    if (br1.a.o(view)) {
                        arrayList.add(cVarL);
                    }
                    Object parent = (cVarL == null || (weakReference = cVarL.f205529e) == null) ? null : (View) weakReference.get();
                    if (parent == null) {
                        parent = view.getParent();
                    }
                    if (parent == null || !(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (cr1.c cVar : arrayList) {
                    String str2 = cVar == null ? null : cVar.f205525a;
                    if (!l.e(str2)) {
                        c cVar2 = new c();
                        cVar2.f438679a = str2;
                        if (cVar == null || (map = cVar.f205527c) == null) {
                            map = null;
                        }
                        if (map != null && ((ConcurrentHashMap) map).size() > 0) {
                            cVar2.b(map);
                        }
                        Map map3 = (cVar == null || (map2 = cVar.f205528d) == null) ? null : (Map) ((ConcurrentHashMap) map2).get(str);
                        if (map3 != null && map3.size() > 0) {
                            cVar2.b(map3);
                        }
                        Map mapB = er1.b.b(str, cVar);
                        if (mapB != null && ((HashMap) mapB).size() > 0) {
                            cVar2.b(mapB);
                        }
                        cVar2.a("view_unique_id", cVar == null ? null : cVar.f205526b);
                        cVar2.a("app_in_time", Long.valueOf(br1.a.g(obj, "view_expose_app_in_time", 0L)));
                        double dE = br1.a.e(obj, "view_expose_rate_max", 0.0d);
                        if (dE > 0.0d) {
                            cVar2.a("expose_max_rate", BigDecimal.valueOf(dE).setScale(2, RoundingMode.HALF_UP).toString());
                        }
                        arrayList2.add(cVar2);
                    }
                }
                return arrayList2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static or1.a c(java.lang.Object r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            or1.a r5 = zr1.a.c(r5)
            kq1.a r1 = kq1.a.ya()
            zq1.f r1 = r1.f293567m
            if (r1 == 0) goto L46
            if (r5 == 0) goto L46
            java.util.Map r1 = r1.f446980d
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        L1e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r2.next()
            or1.a r3 = (or1.a) r3
            boolean r4 = r5.d(r3)
            if (r4 == 0) goto L1e
            java.lang.Object r1 = r1.get(r3)
            or1.a r1 = (or1.a) r1
            goto L38
        L37:
            r1 = r0
        L38:
            if (r1 == 0) goto L46
            int r2 = br1.a.k(r1)
            if (r2 <= 0) goto L42
            r2 = 1
            goto L43
        L42:
            r2 = 0
        L43:
            if (r2 == 0) goto L46
            goto L47
        L46:
            r1 = r0
        L47:
            if (r5 == 0) goto L5b
            ar1.a r2 = ar1.a.a()
            boolean r2 = r2.c(r5)
            if (r2 != 0) goto L5b
            boolean r0 = r5.f321475e
            if (r0 == 0) goto L5a
            if (r1 == 0) goto L5a
            return r1
        L5a:
            return r5
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yq1.d.c(java.lang.Object):or1.a");
    }

    public static or1.a d(Object obj) {
        if (obj == null) {
            return null;
        }
        or1.a aVarC = c(obj);
        if (aVarC != null) {
            return aVarC;
        }
        f fVar = kq1.a.ya().f293567m;
        if (fVar != null) {
            return fVar.f446978b;
        }
        return null;
    }
}
