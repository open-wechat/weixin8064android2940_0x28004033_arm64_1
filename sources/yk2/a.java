package yk2;

import android.content.Context;
import di5.l;
import java.util.LinkedList;
import tb2.e;
import wq4.kx1;
import wq4.lx1;

/* loaded from: classes.dex */
public interface a {
    static /* synthetic */ void b3(a aVar, kx1 kx1Var, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delPromoteInfo");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        aVar.Q(kx1Var, lVar);
    }

    static /* synthetic */ void p(a aVar, lx1 lx1Var, l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPromoInfo");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        aVar.c3(lx1Var, lVar);
    }

    LinkedList O();

    void Q(kx1 kx1Var, l lVar);

    e U2();

    void c3(lx1 lx1Var, l lVar);

    void l2();

    void z(Context context, kx1 kx1Var);

    void z0();
}
