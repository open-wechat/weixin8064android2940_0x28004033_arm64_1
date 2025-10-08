package yg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;
import rg0.j1;
import wk5.i0;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f436608d;

    public j(long j16) {
        this.f436608d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        StringBuilder sb6 = new StringBuilder("resetMediaTimeByPkgId, pkgId=");
        long j16 = this.f436608d;
        sb6.append(j16);
        m2.j("RoamBackup.MediaPullObserver", sb6.toString(), null);
        StringBuilder sb7 = new StringBuilder();
        sb7.append(j16);
        sb7.append('_');
        String string = sb7.toString();
        r4 r4VarE = r4.E("RoamMediaTime", j1.b().h(), 1);
        String[] strArrB = r4VarE.b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        for (String str : strArrB) {
            kotlin.jvm.internal.o.d(str);
            if (i0.w(str, string, false)) {
                r4VarE.remove(str);
            }
        }
    }
}
