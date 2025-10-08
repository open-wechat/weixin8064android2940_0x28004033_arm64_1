package zk2;

import android.content.res.Resources;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class g0 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f445515d;

    public g0(WeakReference rDisCountView) {
        kotlin.jvm.internal.o.g(rDisCountView, "rDisCountView");
        this.f445515d = rDisCountView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        boolean z16;
        o0 o0Var = (o0) this.f445515d.get();
        if (o0Var == null) {
            return false;
        }
        int i16 = o0Var.f445703j - 1;
        o0Var.f445703j = i16;
        if (i16 <= 0) {
            int i17 = o0Var.f445704k;
            if (i17 > 0) {
                o0Var.f445704k = i17 - 1;
                o0Var.f445703j = i16 + 86400;
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            z16 = true;
        }
        if (z16) {
            o0Var.g(xi0.l.a(xi0.m.f423963a, o0Var.f445703j, ":", false, false, false, 28, null), o0Var.f445704k);
            return true;
        }
        di5.a aVar = o0Var.f445702i;
        if (aVar != null) {
            aVar.invoke();
        }
        o0Var.b(2);
        return false;
    }
}
