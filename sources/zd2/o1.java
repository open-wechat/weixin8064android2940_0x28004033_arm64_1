package zd2;

import java.util.Iterator;
import java.util.LinkedList;
import qb2.fd;
import qb2.vc;
import wq4.tf1;
import wq4.th1;
import x52.nl;

/* loaded from: classes3.dex */
public final class o1 {
    public o1(kotlin.jvm.internal.i iVar) {
    }

    public final int a(int i16) {
        if (i16 == 2) {
            return 2;
        }
        if (i16 != 3) {
            return i16 != 4 ? 0 : 3;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tf1 b(fd fdVar) {
        int iO;
        tf1 tf1Var;
        LinkedList list;
        LinkedList list2;
        Object next;
        th1 th1VarP;
        LinkedList list3;
        tf1 tf1Var2 = null;
        if (!(fdVar != null && fdVar.k()) || (iO = fdVar.o()) == 1) {
            return null;
        }
        if (iO != 2) {
            if (iO != 3 || (th1VarP = fdVar.p()) == null || (list3 = th1VarP.getList(11)) == null) {
                return null;
            }
            Iterator it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (((tf1) next2).getInteger(0) == 2) {
                    tf1Var2 = next2;
                    break;
                }
            }
            return tf1Var2;
        }
        th1 th1VarP2 = fdVar.p();
        if (th1VarP2 == null || (list2 = th1VarP2.getList(11)) == null) {
            tf1Var = null;
        } else {
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                if (((tf1) next).getInteger(0) == 12) {
                    break;
                }
            }
            tf1Var = (tf1) next;
        }
        th1 th1VarP3 = fdVar.p();
        if (th1VarP3 != null && (list = th1VarP3.getList(11)) != null) {
            Iterator it6 = list.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    break;
                }
                Object next3 = it6.next();
                if (((tf1) next3).getInteger(0) == 4) {
                    tf1Var2 = next3;
                    break;
                }
            }
            tf1Var2 = tf1Var2;
        }
        return tf1Var == null ? tf1Var2 : tf1Var;
    }

    public final boolean c() {
        if (((Number) nl.Y2.p()).intValue() == 0) {
            oh5.g gVar = b2.K;
            if (((Number) ((oh5.n) gVar).getValue()).intValue() >= 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "isLowLevelDevice performanceLevel:" + ((Number) ((oh5.n) gVar).getValue()).intValue(), null);
                if (((Number) ((oh5.n) gVar).getValue()).intValue() <= 20) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d(fd msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (!b2.I.contains(Integer.valueOf(msg.getType()))) {
            return false;
        }
        return !((msg instanceof vc ? (vc) msg : null) != null ? r3.s() : false);
    }
}
