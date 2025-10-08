package z4;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class c3 {

    /* renamed from: a */
    public final List f441431a;

    /* renamed from: b */
    public final List f441432b;

    /* renamed from: c */
    public int f441433c;

    /* renamed from: d */
    public int f441434d;

    /* renamed from: e */
    public int f441435e;

    /* renamed from: f */
    public int f441436f;

    /* renamed from: g */
    public int f441437g;

    /* renamed from: h */
    public final zk5.w f441438h;

    /* renamed from: i */
    public final zk5.w f441439i;

    /* renamed from: j */
    public final Map f441440j;

    /* renamed from: k */
    public z0 f441441k;

    /* renamed from: l */
    public final h3 f441442l;

    public c3(h3 h3Var, kotlin.jvm.internal.i iVar) {
        this.f441442l = h3Var;
        ArrayList arrayList = new ArrayList();
        this.f441431a = arrayList;
        this.f441432b = arrayList;
        this.f441438h = zk5.z.a(-1, null, null, 6, null);
        this.f441439i = zk5.z.a(-1, null, null, 6, null);
        this.f441440j = new LinkedHashMap();
        this.f441441k = z0.f441846d;
    }

    public final c4 a(z4 z4Var) {
        Integer numValueOf;
        int i16;
        int size;
        List list = this.f441432b;
        List listQ0 = ph5.n0.Q0(list);
        h3 h3Var = this.f441442l;
        if (z4Var != null) {
            int iD = d();
            int i17 = -this.f441433c;
            int iH = ph5.c0.h(list) - this.f441433c;
            int i18 = i17;
            while (true) {
                i16 = z4Var.f441860e;
                if (i18 >= i16) {
                    break;
                }
                if (i18 > iH) {
                    size = h3Var.f441554a;
                } else {
                    size = ((z3) ((ArrayList) list).get(this.f441433c + i18)).f441855a.size();
                }
                iD += size;
                i18++;
            }
            int i19 = iD + z4Var.f441861f;
            if (i16 < i17) {
                i19 -= h3Var.f441554a;
            }
            numValueOf = Integer.valueOf(i19);
        } else {
            numValueOf = null;
        }
        return new c4(listQ0, numValueOf, h3Var, d());
    }

    public final void b(f1 event) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(event, "event");
        int iB = event.b();
        ArrayList arrayList = (ArrayList) this.f441432b;
        if (!(iB <= arrayList.size())) {
            throw new IllegalStateException(("invalid drop count. have " + arrayList.size() + " but wanted to drop " + event.b()).toString());
        }
        Map map = this.f441440j;
        a1 a1Var = event.f441481a;
        map.remove(a1Var);
        this.f441441k = this.f441441k.c(a1Var, x0.f441807c);
        int iOrdinal = a1Var.ordinal();
        List list = this.f441431a;
        int i16 = event.f441484d;
        if (iOrdinal == 1) {
            int iB2 = event.b();
            for (int i17 = 0; i17 < iB2; i17++) {
                ((ArrayList) list).remove(0);
            }
            this.f441433c -= event.b();
            this.f441434d = i16 != Integer.MIN_VALUE ? i16 : 0;
            int i18 = this.f441436f + 1;
            this.f441436f = i18;
            ((zk5.o) this.f441438h).offer(Integer.valueOf(i18));
            return;
        }
        if (iOrdinal != 2) {
            throw new IllegalArgumentException("cannot drop " + a1Var);
        }
        int iB3 = event.b();
        for (int i19 = 0; i19 < iB3; i19++) {
            ((ArrayList) list).remove(arrayList.size() - 1);
        }
        this.f441435e = i16 != Integer.MIN_VALUE ? i16 : 0;
        int i26 = this.f441437g + 1;
        this.f441437g = i26;
        ((zk5.o) this.f441439i).offer(Integer.valueOf(i26));
    }

    public final f1 c(a1 loadType, b5 hint) {
        int iD;
        kotlin.jvm.internal.o.g(loadType, "loadType");
        kotlin.jvm.internal.o.g(hint, "hint");
        h3 h3Var = this.f441442l;
        f1 f1Var = null;
        if (h3Var.f441558e == Integer.MAX_VALUE) {
            return null;
        }
        List list = this.f441432b;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() <= 2) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((z3) it.next()).f441855a.size();
        }
        int i16 = h3Var.f441558e;
        if (size <= i16) {
            return null;
        }
        if (!(loadType != a1.REFRESH)) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < arrayList.size()) {
            Iterator it5 = ((ArrayList) list).iterator();
            int size2 = 0;
            while (it5.hasNext()) {
                size2 += ((z3) it5.next()).f441855a.size();
            }
            if (size2 - i18 <= i16) {
                break;
            }
            int size3 = loadType.ordinal() != 1 ? ((z3) ((ArrayList) list).get(ph5.c0.h(list) - i17)).f441855a.size() : ((z3) arrayList.get(i17)).f441855a.size();
            if (((loadType.ordinal() != 1 ? hint.f441418b : hint.f441417a) - i18) - size3 < h3Var.f441555b) {
                break;
            }
            i18 += size3;
            i17++;
        }
        if (i17 != 0) {
            int iH = loadType.ordinal() != 1 ? (ph5.c0.h(list) - this.f441433c) - (i17 - 1) : -this.f441433c;
            int iH2 = loadType.ordinal() != 1 ? ph5.c0.h(list) - this.f441433c : (i17 - 1) - this.f441433c;
            if (h3Var.f441556c) {
                if (loadType == a1.PREPEND) {
                    iD = d();
                } else {
                    iD = h3Var.f441556c ? this.f441435e : 0;
                }
                i = iD + i18;
            }
            f1Var = new f1(loadType, iH, iH2, i);
        }
        return f1Var;
    }

    public final int d() {
        if (this.f441442l.f441556c) {
            return this.f441434d;
        }
        return 0;
    }

    public final boolean e(int i16, a1 loadType, z3 page) {
        kotlin.jvm.internal.o.g(loadType, "loadType");
        kotlin.jvm.internal.o.g(page, "page");
        int iOrdinal = loadType.ordinal();
        List list = this.f441431a;
        List list2 = this.f441432b;
        int i17 = page.f441858d;
        int i18 = page.f441859e;
        if (iOrdinal != 0) {
            Map map = this.f441440j;
            List list3 = page.f441855a;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    if (!(!((ArrayList) list2).isEmpty())) {
                        throw new IllegalStateException("should've received an init before append".toString());
                    }
                    if (i16 != this.f441437g) {
                        return false;
                    }
                    ((ArrayList) list).add(page);
                    if (i18 == Integer.MIN_VALUE) {
                        int size = (this.f441442l.f441556c ? this.f441435e : 0) - list3.size();
                        i18 = size < 0 ? 0 : size;
                    }
                    this.f441435e = i18 != Integer.MIN_VALUE ? i18 : 0;
                    map.remove(a1.APPEND);
                }
            } else {
                if (!(!((ArrayList) list2).isEmpty())) {
                    throw new IllegalStateException("should've received an init before prepend".toString());
                }
                if (i16 != this.f441436f) {
                    return false;
                }
                ((ArrayList) list).add(0, page);
                this.f441433c++;
                if (i17 == Integer.MIN_VALUE) {
                    int iD = d() - list3.size();
                    i17 = iD < 0 ? 0 : iD;
                }
                this.f441434d = i17 != Integer.MIN_VALUE ? i17 : 0;
                map.remove(a1.PREPEND);
            }
        } else {
            if (!((ArrayList) list2).isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls".toString());
            }
            if (!(i16 == 0)) {
                throw new IllegalStateException("init loadId must be the initial value, 0".toString());
            }
            ((ArrayList) list).add(page);
            this.f441433c = 0;
            if (i18 == Integer.MIN_VALUE) {
                i18 = 0;
            }
            this.f441435e = i18;
            this.f441434d = i17 != Integer.MIN_VALUE ? i17 : 0;
        }
        return true;
    }

    public final boolean f(a1 type, y0 newState) {
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(newState, "newState");
        if (kotlin.jvm.internal.o.b(this.f441441k.b(type), newState)) {
            return false;
        }
        this.f441441k = this.f441441k.c(type, newState);
        return true;
    }

    public final l1 g(z3 toPageEvent, a1 loadType) {
        int size;
        kotlin.jvm.internal.o.g(toPageEvent, "$this$toPageEvent");
        kotlin.jvm.internal.o.g(loadType, "loadType");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            size = 0;
        } else if (iOrdinal == 1) {
            size = 0 - this.f441433c;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            size = (((ArrayList) this.f441432b).size() - this.f441433c) - 1;
        }
        List listC = ph5.b0.c(new x4(size, toPageEvent.f441855a));
        int iOrdinal2 = loadType.ordinal();
        h3 h3Var = this.f441442l;
        if (iOrdinal2 == 0) {
            g1 g1Var = i1.f441570g;
            int iD = d();
            int i16 = h3Var.f441556c ? this.f441435e : 0;
            z0 z0Var = this.f441441k;
            return g1Var.a(listC, iD, i16, new a0(z0Var.f441847a, z0Var.f441848b, z0Var.f441849c, z0Var, null));
        }
        if (iOrdinal2 == 1) {
            i1 i1Var = i1.f441569f;
            int iD2 = d();
            z0 z0Var2 = this.f441441k;
            return new i1(a1.PREPEND, listC, iD2, -1, new a0(z0Var2.f441847a, z0Var2.f441848b, z0Var2.f441849c, z0Var2, null));
        }
        if (iOrdinal2 != 2) {
            throw new oh5.j();
        }
        i1 i1Var2 = i1.f441569f;
        int i17 = h3Var.f441556c ? this.f441435e : 0;
        z0 z0Var3 = this.f441441k;
        return new i1(a1.APPEND, listC, -1, i17, new a0(z0Var3.f441847a, z0Var3.f441848b, z0Var3.f441849c, z0Var3, null));
    }
}
