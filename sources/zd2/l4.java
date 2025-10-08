package zd2;

import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.ml1;
import wq4.vd3;

/* loaded from: classes.dex */
public final class l4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f443931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f443932b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f443933c;

    public l4(Continuation continuation, Class cls, String str) {
        this.f443931a = continuation;
        this.f443932b = cls;
        this.f443933c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.f0 f0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zD = m82.g.d(fVar);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        Continuation continuation = this.f443931a;
        if (zD) {
            LinkedList list = ((ml1) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getGet_resp_list(...)");
            vd3 vd3Var = (vd3) ph5.n0.X(list);
            if (vd3Var != null) {
                Class cls = this.f443932b;
                com.tencent.mm.protobuf.f fVar2 = (com.tencent.mm.protobuf.f) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                com.tencent.mm.protobuf.g byteString = vd3Var.getByteString(2);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG != null) {
                    try {
                        fVar2.parseFrom(bArrG);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                StringBuilder sb6 = new StringBuilder("queryLotteryClaimInfo result(");
                sb6.append(cls.getCanonicalName());
                sb6.append(") = ");
                kotlin.jvm.internal.o.d(fVar2);
                sb6.append(ah0.b0.b(fVar2));
                com.tencent.mm.sdk.platformtools.m2.j(this.f443933c, sb6.toString(), null);
                continuation.resumeWith(Result.m311constructorimpl(fVar2));
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                continuation.resumeWith(Result.m311constructorimpl(null));
            }
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0Var2;
    }
}
