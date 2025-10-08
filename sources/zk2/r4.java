package zk2;

import org.json.JSONException;
import wq4.zk2;

/* loaded from: classes3.dex */
public final class r4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk2 f445769a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5 f445770b;

    public r4(zk2 zk2Var, b5 b5Var) {
        this.f445769a = zk2Var;
        this.f445770b = b5Var;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) throws JSONException {
        int i16;
        zk2 zk2Var = this.f445769a;
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.h0.dd((yc2.h0) mVarC, 1, zk2Var.getInteger(1), 0L, 0, 12, null);
            i16 = 1;
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.h0.dd((yc2.h0) mVarC2, 2, zk2Var.getInteger(1), 0L, 0, 12, null);
            i16 = 2;
        }
        int integer = zk2Var.getInteger(1);
        b5 b5Var = this.f445770b;
        b5.y(b5Var, i16, integer, new q4(b5Var, zk2Var, this));
    }
}
