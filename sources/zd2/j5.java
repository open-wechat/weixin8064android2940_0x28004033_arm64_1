package zd2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.fz5;
import wq4.pf5;
import wq4.sq1;
import wq4.vq1;
import wq4.wq1;

/* loaded from: classes9.dex */
public abstract class j5 {
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(rw.w r34, wq4.sq1 r35, wq4.pf5 r36, di5.p r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zd2.j5.a(rw.w, wq4.sq1, wq4.pf5, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean b(rw.w wVar, sq1 songInfo, pf5 type) {
        wq1 wq1Var;
        LinkedList linkedList;
        Object next;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(type, "type");
        String strD = d(songInfo, type);
        vq1 vq1Var = songInfo.f410100o;
        String strI = null;
        if (vq1Var != null && (wq1Var = vq1Var.f412737e) != null && (linkedList = wq1Var.f413630d) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((fz5) next).f399530d == type.f407348d) {
                    break;
                }
            }
            fz5 fz5Var = (fz5) next;
            if (fz5Var != null && (gVar = fz5Var.f399531e) != null) {
                strI = gVar.i();
            }
        }
        return ((tw.a) wVar).l(strI, strD);
    }

    public static final String c(rw.w wVar, sq1 songInfo, pf5 type) {
        wq1 wq1Var;
        LinkedList linkedList;
        Object next;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(type, "type");
        String strI = null;
        if (!b(wVar, songInfo, type)) {
            return null;
        }
        String strD = d(songInfo, type);
        vq1 vq1Var = songInfo.f410100o;
        if (vq1Var != null && (wq1Var = vq1Var.f412737e) != null && (linkedList = wq1Var.f413630d) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((fz5) next).f399530d == type.f407348d) {
                    break;
                }
            }
            fz5 fz5Var = (fz5) next;
            if (fz5Var != null && (gVar = fz5Var.f399531e) != null) {
                strI = gVar.i();
            }
        }
        return ((tw.a) wVar).f(strI, strD);
    }

    public static final String d(sq1 sq1Var, pf5 resourceType) {
        wq1 wq1Var;
        LinkedList linkedList;
        Object next;
        kotlin.jvm.internal.o.g(sq1Var, "<this>");
        kotlin.jvm.internal.o.g(resourceType, "resourceType");
        vq1 vq1Var = sq1Var.f410100o;
        if (vq1Var == null || (wq1Var = vq1Var.f412737e) == null || (linkedList = wq1Var.f413630d) == null) {
            return "";
        }
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((fz5) next).f399530d == resourceType.f407348d) {
                break;
            }
        }
        fz5 fz5Var = (fz5) next;
        if (fz5Var == null) {
            return "";
        }
        return sq1Var.f410092d + '_' + fz5Var.f399530d + '_' + fz5Var.f399534h;
    }
}
