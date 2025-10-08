package zk2;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class p4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r4 f445725e;

    public p4(b5 b5Var, r4 r4Var) {
        this.f445724d = b5Var;
        this.f445725e = r4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMSwitchBtn mMSwitchBtn = this.f445724d.f445418m;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setSwitchListener(this.f445725e);
        } else {
            kotlin.jvm.internal.o.o("productReplaySwitchBtn");
            throw null;
        }
    }
}
