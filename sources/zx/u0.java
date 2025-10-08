package zx;

import com.tencent.mm.sdk.platformtools.m2;
import ox.y1;

/* loaded from: classes7.dex */
public final class u0 implements wy.p {

    /* renamed from: a, reason: collision with root package name */
    public y1 f447865a;

    public void a(String errorText) {
        kotlin.jvm.internal.o.g(errorText, "errorText");
        m2.s("ShareToContactsEcsActionHandler", "onFail\uff1a ".concat(errorText), null);
        y1 y1Var = this.f447865a;
        if (y1Var != null) {
            y1Var.a();
        }
        this.f447865a = null;
    }
}
