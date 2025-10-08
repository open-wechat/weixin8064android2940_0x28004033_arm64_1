package yx1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.po5;
import wq4.ro5;
import wq4.tw2;
import wq4.uw2;
import wq4.vo5;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f440227a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f440228b;

    public final void a(String str, String str2, long j16, ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vo5 vo5Var = (vo5) it.next();
            if (!arrayList2.contains(Long.valueOf(vo5Var.f412693e))) {
                LinkedList linkedList = vo5Var.f412694f;
                int size = linkedList.size();
                b bVar = c.f440229a;
                if (size == 1) {
                    ro5 ro5Var = (ro5) linkedList.get(0);
                    if (ro5Var != null && o.b(str, ro5Var.f409206d)) {
                        uw2 uw2Var = new uw2();
                        uw2Var.f412027d = str2;
                        uw2Var.f412029f = ro5Var;
                        uw2Var.f412031h = true;
                        uw2Var.f412032i = vo5Var.f412696h;
                        uw2Var.f412033m = vo5Var.f412695g;
                        uw2Var.f412034n = vo5Var.f412693e;
                        tw2 tw2Var = new tw2();
                        tw2Var.f411112d = str;
                        tw2Var.f411113e = j16;
                        uw2Var.f412030g.addLast(tw2Var);
                        Pair pairC = bVar.c(str2);
                        ((po5) pairC.first).f407546e.addLast(uw2Var);
                        po5 po5Var = (po5) pairC.first;
                        po5Var.f407545d = str2;
                        Object second = pairC.second;
                        o.f(second, "second");
                        bVar.f(po5Var, ((Number) second).intValue());
                    }
                } else if (linkedList.size() == 2) {
                    ro5 ro5Var2 = (ro5) linkedList.get(0);
                    ro5 ro5Var3 = (ro5) linkedList.get(1);
                    if (o.b(str, ro5Var2.f409206d)) {
                        uw2 uw2Var2 = new uw2();
                        uw2Var2.f412027d = str2;
                        uw2Var2.f412028e.add(ro5Var2);
                        uw2Var2.f412029f = ro5Var3;
                        uw2Var2.f412031h = true;
                        uw2Var2.f412032i = vo5Var.f412696h;
                        uw2Var2.f412033m = vo5Var.f412695g;
                        uw2Var2.f412034n = vo5Var.f412693e;
                        tw2 tw2Var2 = new tw2();
                        tw2Var2.f411112d = str;
                        tw2Var2.f411113e = j16;
                        uw2Var2.f412030g.addLast(tw2Var2);
                        Pair pairC2 = bVar.c(str2);
                        ((po5) pairC2.first).f407546e.addLast(uw2Var2);
                        po5 po5Var2 = (po5) pairC2.first;
                        po5Var2.f407545d = str2;
                        Object second2 = pairC2.second;
                        o.f(second2, "second");
                        bVar.f(po5Var2, ((Number) second2).intValue());
                    }
                } else {
                    List listSubList = linkedList.subList(0, linkedList.size() - 1);
                    o.f(listSubList, "subList(...)");
                    ro5 ro5Var4 = (ro5) linkedList.getLast();
                    if (o.b(str, ((ro5) listSubList.get(0)).f409206d)) {
                        uw2 uw2Var3 = new uw2();
                        uw2Var3.f412027d = str2;
                        uw2Var3.f412028e.addAll(listSubList);
                        uw2Var3.f412029f = ro5Var4;
                        uw2Var3.f412031h = true;
                        uw2Var3.f412032i = vo5Var.f412696h;
                        uw2Var3.f412033m = vo5Var.f412695g;
                        uw2Var3.f412034n = vo5Var.f412693e;
                        tw2 tw2Var3 = new tw2();
                        tw2Var3.f411112d = str;
                        tw2Var3.f411113e = j16;
                        uw2Var3.f412030g.addLast(tw2Var3);
                        Pair pairC3 = bVar.c(str2);
                        ((po5) pairC3.first).f407546e.addLast(uw2Var3);
                        po5 po5Var3 = (po5) pairC3.first;
                        po5Var3.f407545d = str2;
                        Object second3 = pairC3.second;
                        o.f(second3, "second");
                        bVar.f(po5Var3, ((Number) second3).intValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r12, boolean r13, long r14) {
        /*
            r11 = this;
            r0 = 0
            if (r13 != 0) goto L9
            boolean r13 = fx1.b.n(r12)
            if (r13 == 0) goto L10
        L9:
            boolean r13 = yx1.a.f440228b
            if (r13 == 0) goto L10
            yx1.a.f440228b = r0
            return
        L10:
            com.tencent.mm.plugin.expt.hellhound.ext.session.config.b r13 = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a
            wq4.um3 r13 = cy1.c.i()
            r1 = 0
            if (r13 == 0) goto L38
            java.util.LinkedList r2 = r13.f411767f
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L22
            goto L38
        L22:
            boolean r3 = cy1.c.h(r13)
            if (r3 == 0) goto L31
            int r13 = r13.f411768g
            java.lang.Object r13 = r2.get(r13)
            wq4.ks4 r13 = (wq4.ks4) r13
            goto L39
        L31:
            java.lang.Object r13 = r2.getLast()
            wq4.ks4 r13 = (wq4.ks4) r13
            goto L39
        L38:
            r13 = r1
        L39:
            if (r13 != 0) goto L3d
            r13 = r1
            goto L3f
        L3d:
            java.lang.String r13 = r13.f403407d
        L3f:
            java.lang.String r2 = "HABBYGE-MALI.FuzzyMatch"
            if (r13 != 0) goto L49
            java.lang.String r12 = "_matchOnFinish: curSession == null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r12, r1)
            return
        L49:
            yx1.b r3 = yx1.c.f440229a
            wq4.po5 r13 = r3.b(r13)
            if (r13 != 0) goto L57
            java.lang.String r12 = "_matchOnFinish: sessionMatch == null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r12, r1)
            return
        L57:
            java.util.LinkedList r1 = r13.f407546e
            java.util.Iterator r1 = r1.iterator()
        L5d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lcb
            java.lang.Object r2 = r1.next()
            wq4.uw2 r2 = (wq4.uw2) r2
            boolean r4 = r2.f412031h
            if (r4 == 0) goto L8d
            wq4.ro5 r4 = r2.f412029f
            java.lang.String r4 = r4.f409206d
            java.lang.String r4 = fx1.b.h(r4)
            wq4.ro5 r5 = r2.f412029f
            java.lang.String r5 = r5.f409206d
            boolean r5 = kotlin.jvm.internal.o.b(r12, r5)
            if (r5 != 0) goto L85
            boolean r4 = kotlin.jvm.internal.o.b(r12, r4)
            if (r4 == 0) goto L5d
        L85:
            r2.f412031h = r0
            yx1.d r4 = yx1.e.f440230a
            r4.a(r2, r14)
            goto L5d
        L8d:
            java.util.LinkedList r2 = r2.f412030g
            int r4 = r2.size()
            int r4 = r4 + (-1)
        L95:
            r5 = -1
            if (r5 >= r4) goto L5d
            java.lang.Object r5 = r2.get(r4)
            wq4.tw2 r5 = (wq4.tw2) r5
            if (r5 != 0) goto La1
            goto Lc8
        La1:
            java.lang.String r6 = r5.f411112d
            java.lang.String r6 = fx1.b.h(r6)
            java.lang.String r7 = r5.f411112d
            boolean r7 = kotlin.jvm.internal.o.b(r12, r7)
            if (r7 != 0) goto Lb5
            boolean r6 = kotlin.jvm.internal.o.b(r12, r6)
            if (r6 == 0) goto Lc8
        Lb5:
            long r6 = r5.f411114f
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto Lc8
            long r6 = r5.f411113e
            long r6 = r14 - r6
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 < 0) goto Lc6
            r8 = r6
        Lc6:
            r5.f411114f = r8
        Lc8:
            int r4 = r4 + (-1)
            goto L95
        Lcb:
            r3.e(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yx1.a.b(java.lang.String, boolean, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r20, long r21, yx1.h r23) {
        /*
            Method dump skipped, instructions count: 1570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yx1.a.c(java.lang.String, long, yx1.h):void");
    }
}
