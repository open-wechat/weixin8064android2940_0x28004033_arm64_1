package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.LinkedList;
import wq4.t61;
import wq4.v61;
import wq4.w61;
import wq4.xa1;

/* loaded from: classes.dex */
public final class z2 extends d72.b implements d72.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        w61 w61Var;
        t61 t61Var;
        super.onLiveStart(v61Var);
        boolean z16 = false;
        if (v61Var != null && (w61Var = (w61) v61Var.getCustom(85)) != null && (t61Var = (t61) w61Var.getCustom(3)) != null && t61Var.getBoolean(0)) {
            z16 = true;
        }
        if (z16) {
            LinkedList linkedList = new LinkedList();
            xa1 xa1Var = new xa1();
            xa1Var.set(1, 1000069);
            linkedList.add(new qb2.oc(xa1Var));
            ((zd2.t4) business(zd2.t4.class)).f444087h.addAll(linkedList);
        }
    }
}
