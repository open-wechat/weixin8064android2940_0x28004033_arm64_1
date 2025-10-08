package yx1;

import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.tw2;
import wq4.uw2;

/* loaded from: classes14.dex */
public final class d {
    public d(i iVar) {
    }

    public final void a(uw2 uw2Var, long j16) {
        if (uw2Var == null) {
            return;
        }
        LinkedList linkedList = uw2Var.f412030g;
        if (linkedList.isEmpty()) {
            return;
        }
        tw2 tw2Var = (tw2) linkedList.getLast();
        long j17 = j16 - tw2Var.f411113e;
        if (j17 < 0) {
            j17 = 0;
        }
        tw2Var.f411114f = j17;
        if (linkedList.size() == 1) {
            return;
        }
        for (int size = linkedList.size() - 1; size > 0; size--) {
            Object obj = linkedList.get(size - 1);
            o.f(obj, "get(...)");
            tw2 tw2Var2 = (tw2) obj;
            if (tw2Var2.f411114f <= 0) {
                long j18 = ((tw2) linkedList.get(size)).f411113e - tw2Var2.f411113e;
                if (j18 < 0) {
                    j18 = 0;
                }
                tw2Var2.f411114f = j18;
            }
        }
    }
}
