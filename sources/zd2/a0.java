package zd2;

import wq4.uc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class a0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f443563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f443564b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xa1 f443565c;

    public a0(String str, e0 e0Var, xa1 xa1Var) {
        this.f443563a = str;
        this.f443564b = e0Var;
        this.f443565c = xa1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            return oh5.f0.f319900a;
        }
        String tag = this.f443563a;
        kotlin.jvm.internal.o.g(tag, "tag");
        uc1 uc1Var = null;
        com.tencent.mm.sdk.platformtools.m2.j(tag, "localLikeLog ".concat("cgi failed, revert like op"), null);
        yd2.h0 h0Var = this.f443564b.f443740s;
        if (h0Var == null) {
            return null;
        }
        uc1 uc1Var2 = new uc1();
        xa1 xa1Var = this.f443565c;
        com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG != null) {
            try {
                uc1Var2.parseFrom(bArrG);
                uc1Var = uc1Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (uc1Var != null) {
            int i16 = uc1Var.f411480f;
            int i17 = xb5.u.f422313a;
            if (i16 == 1) {
                uc1Var.f411480f = 2;
                uc1Var.f411481g--;
            } else if (i16 == 2) {
                uc1Var.f411480f = 1;
                uc1Var.f411481g++;
            }
            uc1Var.f411481g = Math.max(0, uc1Var.f411481g);
        }
        return Boolean.valueOf(h0Var.h(xa1Var));
    }
}
