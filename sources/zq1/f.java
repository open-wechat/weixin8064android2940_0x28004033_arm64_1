package zq1;

import com.tencent.mm.plugin.report.service.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ym5.l;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public or1.a f446977a;

    /* renamed from: b, reason: collision with root package name */
    public or1.a f446978b;

    /* renamed from: f, reason: collision with root package name */
    public String f446982f;

    /* renamed from: g, reason: collision with root package name */
    public String f446983g;

    /* renamed from: h, reason: collision with root package name */
    public String f446984h;

    /* renamed from: i, reason: collision with root package name */
    public long f446985i;

    /* renamed from: j, reason: collision with root package name */
    public String f446986j;

    /* renamed from: k, reason: collision with root package name */
    public String f446987k;

    /* renamed from: l, reason: collision with root package name */
    public long f446988l;

    /* renamed from: y, reason: collision with root package name */
    public String f447001y;

    /* renamed from: c, reason: collision with root package name */
    public final Map f446979c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Map f446980d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f446981e = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Map f446989m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final Map f446990n = new HashMap();

    /* renamed from: o, reason: collision with root package name */
    public final Map f446991o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public final Map f446992p = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public final List f446993q = new CopyOnWriteArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final Map f446994r = new HashMap();

    /* renamed from: s, reason: collision with root package name */
    public final Map f446995s = new ConcurrentHashMap();

    /* renamed from: t, reason: collision with root package name */
    public or1.a f446996t = null;

    /* renamed from: u, reason: collision with root package name */
    public final Map f446997u = new ConcurrentHashMap();

    /* renamed from: v, reason: collision with root package name */
    public final Map f446998v = new ConcurrentHashMap();

    /* renamed from: w, reason: collision with root package name */
    public final Map f446999w = new ConcurrentHashMap();

    /* renamed from: x, reason: collision with root package name */
    public final Stack f447000x = new Stack();

    /* renamed from: z, reason: collision with root package name */
    public final List f447002z = new ArrayList();

    public void a(or1.a aVar) {
        if (aVar == null) {
            return;
        }
        Map map = this.f446997u;
        Iterator it = ((ConcurrentHashMap) map).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            or1.a aVar2 = (or1.a) it.next();
            if (aVar.d(aVar2)) {
                ((ConcurrentHashMap) map).remove(aVar2);
                break;
            }
        }
        Map map2 = this.f446995s;
        Iterator it5 = ((ConcurrentHashMap) map2).keySet().iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            or1.a aVar3 = (or1.a) it5.next();
            if (aVar.d(aVar3)) {
                ((ConcurrentHashMap) map2).remove(aVar3);
                break;
            }
        }
        Map map3 = this.f446998v;
        Iterator it6 = ((ConcurrentHashMap) map3).keySet().iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            or1.a aVar4 = (or1.a) it6.next();
            if (aVar.d(aVar4)) {
                ((ConcurrentHashMap) map3).remove(aVar4);
                break;
            }
        }
        Map map4 = this.f446999w;
        Iterator it7 = ((ConcurrentHashMap) map4).keySet().iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            or1.a aVar5 = (or1.a) it7.next();
            if (aVar.d(aVar5)) {
                ((ConcurrentHashMap) map4).remove(aVar5);
                break;
            }
        }
        Map map5 = this.f446979c;
        Iterator it8 = ((ConcurrentHashMap) map5).keySet().iterator();
        while (true) {
            if (!it8.hasNext()) {
                break;
            }
            or1.a aVar6 = (or1.a) it8.next();
            if (aVar.d(aVar6)) {
                ((ConcurrentHashMap) map5).remove(aVar6);
                break;
            }
        }
        Map map6 = this.f446980d;
        for (or1.a aVar7 : ((ConcurrentHashMap) map6).keySet()) {
            if (aVar.d(aVar7)) {
                ((ConcurrentHashMap) map6).remove(aVar7);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(int r9, int r10) {
        /*
            r8 = this;
            java.util.Map r0 = r8.f446989m
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = ym5.l.e(r0)
            java.lang.String r2 = ""
            if (r1 == 0) goto L17
            return r2
        L17:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            java.util.Map r0 = r8.f446990n
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r9 = r0.get(r9)
            java.lang.String r9 = (java.lang.String) r9
            boolean r0 = ym5.l.e(r9)
            java.lang.String r3 = "-"
            java.lang.String r4 = "_"
            r5 = 0
            java.util.Map r6 = r8.f446991o
            if (r0 != 0) goto L6a
            r0 = r6
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r9)
            if (r0 == 0) goto L4d
            r0 = r6
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            goto L4e
        L4d:
            r0 = r2
        L4e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String[] r9 = r9.split(r4)
            r9 = r9[r5]
            r7.append(r9)
            r7.append(r3)
            r7.append(r0)
            java.lang.String r9 = r7.toString()
            r1.add(r9)
            goto L6d
        L6a:
            r1.add(r2)
        L6d:
            if (r10 < 0) goto Lc6
            java.util.List r9 = r8.f()
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r0 = r9.size()
            int r0 = r0 + (-1)
            int r0 = r0 - r10
            if (r0 < 0) goto Lc0
            int r7 = r9.size()
            if (r7 <= r0) goto Lc0
            java.lang.Object r9 = r9.get(r0)
            java.lang.String r9 = (java.lang.String) r9
            boolean r0 = ym5.l.e(r9)
            if (r0 != 0) goto Lc0
            r0 = r6
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r9)
            if (r0 == 0) goto La3
            r0 = r6
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            goto La4
        La3:
            r0 = r2
        La4:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String[] r9 = r9.split(r4)
            r9 = r9[r5]
            r7.append(r9)
            r7.append(r3)
            r7.append(r0)
            java.lang.String r9 = r7.toString()
            r1.add(r9)
            goto Lc3
        Lc0:
            r1.add(r2)
        Lc3:
            int r10 = r10 + (-1)
            goto L6d
        Lc6:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.util.Iterator r10 = r1.iterator()
        Lcf:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lee
            java.lang.Object r0 = r10.next()
            java.lang.String r0 = (java.lang.String) r0
            r9.append(r0)
            int r0 = r1.size()
            int r0 = r0 + (-1)
            if (r5 == r0) goto Leb
            java.lang.String r0 = "&"
            r9.append(r0)
        Leb:
            int r5 = r5 + 1
            goto Lcf
        Lee:
            java.lang.String r9 = r9.toString()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: zq1.f.b(int, int):java.lang.String");
    }

    public String c() {
        try {
            List listF = f();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listF;
            if (arrayList2.size() > 0) {
                arrayList.add((String) arrayList2.get(0));
            } else {
                arrayList.add("");
            }
            if (arrayList2.size() > 1) {
                arrayList.add((String) arrayList2.get(1));
            } else {
                arrayList.add("");
            }
            if (arrayList2.size() > 2) {
                arrayList.add((String) arrayList2.get(arrayList2.size() - 3));
            } else {
                arrayList.add("");
            }
            if (arrayList2.size() > 1) {
                arrayList.add((String) arrayList2.get(arrayList2.size() - 2));
            } else {
                arrayList.add("");
            }
            if (arrayList2.size() > 0) {
                arrayList.add((String) arrayList2.get(arrayList2.size() - 1));
            } else {
                arrayList.add("");
            }
            StringBuilder sb6 = new StringBuilder();
            if (arrayList.size() > 0) {
                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                    sb6.append((String) arrayList.get(i16));
                    if (i16 != arrayList.size() - 1) {
                        sb6.append("&");
                    }
                }
            }
            return l.c(sb6.toString(), "&&&&") ? "" : sb6.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public Map d(or1.a aVar) {
        if (aVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        Map map2 = this.f446998v;
        Iterator it = ((ConcurrentHashMap) map2).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            or1.a aVar2 = (or1.a) it.next();
            if (aVar.d(aVar2)) {
                Map map3 = (Map) ((ConcurrentHashMap) map2).get(aVar2);
                if (map3 != null && map3.size() > 0) {
                    map.putAll(map3);
                }
            }
        }
        return map;
    }

    public Map e(or1.a aVar) {
        if (aVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        Map map2 = this.f446999w;
        Iterator it = ((ConcurrentHashMap) map2).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            or1.a aVar2 = (or1.a) it.next();
            if (aVar.d(aVar2)) {
                Map map3 = (Map) ((ConcurrentHashMap) map2).get(aVar2);
                if (map3 != null && map3.size() > 0) {
                    map.putAll(map3);
                }
            }
        }
        return map;
    }

    public List f() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.f446993q).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            arrayList.add(str);
            List list = (List) ((HashMap) this.f446994r).get(str);
            if (list != null && list.size() > 0) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }

    public String g() {
        e eVar;
        synchronized (this.f447000x) {
            eVar = this.f447000x.size() > 0 ? (e) this.f447000x.peek() : null;
        }
        if (eVar != null) {
            return eVar.f446975b;
        }
        return null;
    }

    public void h(or1.a aVar, Map map) {
        Map map2;
        if (aVar == null || map == null || map.size() <= 0) {
            return;
        }
        Map map3 = this.f446995s;
        Iterator it = ((ConcurrentHashMap) map3).keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                map2 = null;
                break;
            }
            or1.a aVar2 = (or1.a) it.next();
            if (aVar.d(aVar2)) {
                map2 = (Map) ((ConcurrentHashMap) map3).get(aVar2);
                break;
            }
        }
        if (map2 == null) {
            map2 = new HashMap();
            ((ConcurrentHashMap) map3).put(aVar, map2);
        }
        map2.putAll(map);
    }

    public void i(String str) {
        String str2;
        if (l.e(str)) {
            return;
        }
        List list = this.f446993q;
        if (((CopyOnWriteArrayList) list).size() > 0) {
            str2 = (String) ((CopyOnWriteArrayList) list).get(((CopyOnWriteArrayList) list).size() - 1);
        } else {
            str2 = null;
        }
        if (l.e(str2)) {
            return;
        }
        Map map = this.f446994r;
        List arrayList = (List) ((HashMap) map).get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) map).put(str2, arrayList);
        }
        arrayList.add(str);
    }

    public void j(String str) {
        String str2;
        if (l.e(str)) {
            return;
        }
        List list = this.f446993q;
        if (((CopyOnWriteArrayList) list).size() > 0) {
            str2 = (String) ((CopyOnWriteArrayList) list).get(((CopyOnWriteArrayList) list).size() - 1);
        } else {
            str2 = null;
        }
        if (l.e(str2)) {
            return;
        }
        Map map = this.f446994r;
        List list2 = (List) ((HashMap) map).get(str2);
        if (list2 == null) {
            return;
        }
        list2.remove(str);
        if (list2.size() <= 0) {
            ((HashMap) map).remove(str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x00f3, code lost:
    
        r9 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(int r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zq1.f.k(int, java.lang.String):void");
    }

    public void l(or1.a aVar, long j16) {
        or1.a aVar2;
        if (aVar == null) {
            return;
        }
        m(aVar, "page_in");
        cr1.b bVarJ = br1.a.j(aVar, true);
        if (bVarJ != null) {
            bVarJ.f205519p = j16;
        }
        this.f446977a = this.f446978b;
        this.f446978b = aVar;
        this.f446981e++;
        ArrayList arrayList = (ArrayList) this.f447002z;
        if (arrayList.size() > 999) {
            arrayList.remove(0);
        }
        if (br1.a.k(aVar) > 0) {
            arrayList.add(br1.a.k(aVar) + "_" + j16);
        } else {
            arrayList.add(aVar.f321473c + "_" + j16);
        }
        if (!aVar.f321477g || (aVar2 = this.f446977a) == null || aVar2.f321477g) {
            return;
        }
        dr1.b bVar = br1.a.f17490b;
        bVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ConcurrentHashMap) bVar.f215666a).values().iterator();
        while (it.hasNext()) {
            arrayList2.add((cr1.b) it.next());
        }
        if (br1.a.f17489a > arrayList2.size()) {
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                String str = ((cr1.b) it5.next()).f205505b;
                if (wr1.a.a() && !l.e(str)) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add("1");
                    arrayList3.add(str);
                    g0.INSTANCE.l(24504, arrayList3);
                }
            }
            br1.a.f17489a = arrayList2.size();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(or1.a r5, java.lang.String r6) {
        /*
            r4 = this;
            if (r5 == 0) goto L54
            boolean r6 = ym5.l.e(r6)
            if (r6 == 0) goto L9
            goto L54
        L9:
            int r6 = r4.f446981e
            r0 = 1
            cr1.b r1 = br1.a.j(r5, r0)
            if (r1 != 0) goto L13
            goto L15
        L13:
            r1.f205518o = r6
        L15:
            boolean r6 = r5.f321476f
            r1 = 0
            r2 = 0
            if (r6 != 0) goto L2a
            or1.a r6 = r4.f446978b
            or1.a r6 = yq1.d.c(r6)
            if (r6 == 0) goto L28
            cr1.b r6 = br1.a.j(r6, r2)
            goto L35
        L28:
            r6 = r1
            goto L35
        L2a:
            or1.a r6 = r4.f446978b
            cr1.b r6 = br1.a.j(r6, r2)
            if (r6 != 0) goto L33
            goto L28
        L33:
            cr1.b r6 = r6.f205509f
        L35:
            if (r6 == 0) goto L54
            cr1.b r3 = br1.a.j(r5, r0)
            if (r3 != 0) goto L3e
            goto L40
        L3e:
            r3.f205509f = r6
        L40:
            cr1.b r2 = br1.a.j(r5, r2)
            if (r2 != 0) goto L47
            goto L49
        L47:
            cr1.b r1 = r2.f205510g
        L49:
            if (r1 != 0) goto L54
            cr1.b r5 = br1.a.j(r5, r0)
            if (r5 != 0) goto L52
            goto L54
        L52:
            r5.f205510g = r6
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zq1.f.m(or1.a, java.lang.String):void");
    }
}
