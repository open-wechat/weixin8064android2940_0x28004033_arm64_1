package zd2;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.li4;

/* loaded from: classes3.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ li4 f443568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(li4 li4Var) {
        super(1);
        this.f443568d = li4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.p user = (xd2.p) obj;
        kotlin.jvm.internal.o.g(user, "user");
        return Boolean.valueOf(x8.D0(user.f422719a, this.f443568d.getString(1)));
    }
}
