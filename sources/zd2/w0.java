package zd2;

import wq4.h40;
import wq4.ox3;

/* loaded from: classes.dex */
public final class w0 extends e {

    /* renamed from: f */
    public h40 f444290f;

    /* renamed from: g */
    public boolean f444291g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    public final boolean A3() {
        ox3 ox3Var = (ox3) ((x0) business(x0.class)).f444317q.getCustom(47);
        if (ox3Var != null) {
            return ox3Var.getBoolean(0);
        }
        return false;
    }

    public final boolean B3() {
        ox3 ox3Var = (ox3) ((x0) business(x0.class)).f444317q.getCustom(47);
        return ox3Var != null && ox3Var.getInteger(5) == 1;
    }
}
