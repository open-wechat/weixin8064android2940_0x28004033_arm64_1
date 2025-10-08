package yg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import rg0.j1;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public static final i f436607d = new i();

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("RoamBackup.MediaPullObserver", "resetAll", null);
        r4.E("RoamMediaTime", j1.b().h(), 1).d();
    }
}
