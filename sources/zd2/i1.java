package zd2;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.gu1;
import wq4.hu1;
import wq4.k52;

/* loaded from: classes3.dex */
public final class i1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f443836d;

    public i1(l1 l1Var) {
        this.f443836d = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k52 k52Var = (k52) obj;
        l1 l1Var = this.f443836d;
        LinkedList linkedList = (LinkedList) ((kotlinx.coroutines.flow.g3) l1Var.f443906h).getValue();
        gu1 gu1Var = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                gu1 gu1Var2 = (gu1) next;
                hu1 hu1Var = (hu1) ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444362f).getValue();
                boolean z16 = false;
                if (hu1Var != null && gu1Var2.getInteger(0) == hu1Var.getInteger(0)) {
                    z16 = true;
                }
                if (z16) {
                    gu1Var = next;
                    break;
                }
            }
            gu1Var = gu1Var;
        }
        if (gu1Var != null) {
            gu1Var.set(2, k52Var);
        }
        return oh5.f0.f319900a;
    }
}
