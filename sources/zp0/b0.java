package zp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class b0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446546d;

    public b0(v0 v0Var) {
        this.f446546d = v0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((MJTime) obj) == null) {
            return;
        }
        l1.h(this.f446546d);
    }
}
