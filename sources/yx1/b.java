package yx1;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.po5;
import wq4.sw2;

/* loaded from: classes14.dex */
public final class b {
    public b(i iVar) {
    }

    public final sw2 a() {
        byte[] bArrA = gx1.c.a("mmkv_fuzzy_pgs_io");
        if (bArrA != null) {
            if (!(bArrA.length == 0)) {
                sw2 sw2Var = new sw2();
                try {
                    sw2Var.parseFrom(bArrA);
                    return sw2Var;
                } catch (Exception e16) {
                    m2.n("HABBYGE-MALI.FuzzyMatchDao", e16, "FuzzyMatchDao, getFuzzyMatchInfo: %s", e16.getMessage());
                }
            }
        }
        return null;
    }

    public final po5 b(String str) {
        sw2 sw2VarA;
        po5 po5Var;
        if (str == null || (sw2VarA = a()) == null) {
            return null;
        }
        LinkedList linkedList = sw2VarA.f410243d;
        int size = linkedList.size();
        do {
            size--;
            if (-1 >= size) {
                return null;
            }
            po5Var = (po5) linkedList.get(size);
        } while (!o.b(str, po5Var.f407545d));
        return po5Var;
    }

    public final Pair c(String sessionId) {
        po5 po5Var;
        o.g(sessionId, "sessionId");
        sw2 sw2VarA = a();
        if (sw2VarA == null) {
            sw2VarA = new sw2();
        }
        int size = sw2VarA.f410243d.size();
        do {
            size--;
            LinkedList linkedList = sw2VarA.f410243d;
            if (-1 >= size) {
                po5 po5Var2 = new po5();
                linkedList.addLast(po5Var2);
                d(sw2VarA);
                Pair pairCreate = Pair.create(po5Var2, Integer.valueOf(linkedList.size() - 1));
                o.f(pairCreate, "create(...)");
                return pairCreate;
            }
            Object obj = linkedList.get(size);
            o.f(obj, "get(...)");
            po5Var = (po5) obj;
        } while (!o.b(sessionId, po5Var.f407545d));
        Pair pairCreate2 = Pair.create(po5Var, Integer.valueOf(size));
        o.f(pairCreate2, "create(...)");
        return pairCreate2;
    }

    public final void d(sw2 sw2Var) {
        if (sw2Var == null) {
            return;
        }
        try {
            byte[] byteArray = sw2Var.toByteArray();
            if (byteArray == null) {
                return;
            }
            gx1.c.d("mmkv_fuzzy_pgs_io", byteArray);
        } catch (IOException e16) {
            m2.n("HABBYGE-MALI.FuzzyMatchDao", e16, "FuzzyMatchDao, setFuzzyMatchInfo: %s", e16.getMessage());
        }
    }

    public final void e(po5 po5Var) {
        if (po5Var == null) {
            return;
        }
        sw2 sw2VarA = a();
        if (sw2VarA == null) {
            sw2VarA = new sw2();
            m2.j("HABBYGE-MALI.FuzzyMatchDao", "updateSessionMatchInfo, addNew: " + po5Var.f407545d, null);
            sw2VarA.f410243d.addLast(po5Var);
        } else {
            LinkedList linkedList = sw2VarA.f410243d;
            boolean z16 = true;
            int size = linkedList.size() - 1;
            while (true) {
                if (-1 >= size) {
                    z16 = false;
                    break;
                }
                po5 po5Var2 = (po5) linkedList.get(size);
                if (po5Var2 != null && o.b(po5Var2.f407545d, po5Var.f407545d)) {
                    linkedList.set(size, po5Var);
                    break;
                }
                size--;
            }
            if (!z16) {
                m2.j("HABBYGE-MALI.FuzzyMatchDao", "updateSessionMatchInfo, add: " + po5Var.f407545d, null);
                linkedList.addLast(po5Var);
            }
        }
        d(sw2VarA);
    }

    public final void f(po5 po5Var, int i16) {
        if (po5Var == null) {
            return;
        }
        sw2 sw2VarA = a();
        if (sw2VarA == null) {
            sw2VarA = new sw2();
            sw2VarA.f410243d.addLast(po5Var);
        } else {
            sw2VarA.f410243d.set(i16, po5Var);
        }
        d(sw2VarA);
    }
}
