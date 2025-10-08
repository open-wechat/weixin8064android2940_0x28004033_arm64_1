package zd2;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.gu1;
import wq4.hu1;
import wq4.k52;
import wq4.mg1;

/* loaded from: classes3.dex */
public final class e1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f443743d;

    public e1(l1 l1Var) {
        this.f443743d = l1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        gu1 gu1Var;
        Object next;
        hu1 hu1Var = (hu1) obj;
        l1 l1Var = this.f443743d;
        LinkedList linkedList = (LinkedList) ((kotlinx.coroutines.flow.g3) l1Var.f443906h).getValue();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (hu1Var != null && ((gu1) next).getInteger(0) == hu1Var.getInteger(0)) {
                    break;
                }
            }
            gu1Var = (gu1) next;
        } else {
            gu1Var = null;
        }
        ((kotlinx.coroutines.flow.g3) l1Var.f443907i).i(gu1Var != null ? gu1Var.getList(1) : null);
        if (ph5.b0.c(new Integer(3)).contains(new Integer(hu1Var != null ? hu1Var.getInteger(0) : 0))) {
            ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444366m).i(null);
        } else {
            mg1 mg1Var = l1Var.f443919x;
            if ((mg1Var != null ? (k52) mg1Var.getCustom(1) : null) == null) {
                ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444366m).i(gu1Var != null ? (k52) gu1Var.getCustom(2) : null);
            }
            ((g2) l1Var.business(g2.class)).clear();
            ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444365i).i(null);
            ((v0) l1Var.business(v0.class)).Q4 = null;
        }
        if (hu1Var != null) {
            ((x0) l1Var.business(x0.class)).Y3(hu1Var);
            int integer = hu1Var.getInteger(0);
            if (integer == 1) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_VIDEO_SUB_MODE_INT_SYNC, Integer.valueOf(hu1Var.getInteger(1)));
                ((v0) l1Var.business(v0.class)).O4 = false;
            } else if (integer == 2) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_VOICE_SUB_MODE_INT_SYNC, Integer.valueOf(hu1Var.getInteger(1)));
                ((v0) l1Var.business(v0.class)).O4 = false;
            }
        }
        if (!((v0) l1Var.business(v0.class)).W4()) {
            ((v0) l1Var.business(v0.class)).P4 = (hu1Var != null ? hu1Var.getInteger(0) : 0) == 3;
        }
        return oh5.f0.f319900a;
    }
}
