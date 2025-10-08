package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.regex.Pattern;
import wq4.cz3;

/* loaded from: classes.dex */
public final class y1 extends d72.b implements d72.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(y1 y1Var, cz3 cz3Var) {
        y1Var.getClass();
        if (cz3Var.getBoolean(0)) {
            zd2.v0 v0Var = (zd2.v0) y1Var.business(zd2.v0.class);
            int i16 = ((zd2.v0) y1Var.business(zd2.v0.class)).f444195p;
            Pattern pattern = ah0.v.f3296a;
            v0Var.n5(i16 | 1073741824);
            return;
        }
        zd2.v0 v0Var2 = (zd2.v0) y1Var.business(zd2.v0.class);
        int i17 = ((zd2.v0) y1Var.business(zd2.v0.class)).f444195p;
        Pattern pattern2 = ah0.v.f3296a;
        v0Var2.n5(i17 & (-1073741825));
    }
}
