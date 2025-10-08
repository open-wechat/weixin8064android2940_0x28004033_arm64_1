package yg1;

import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.core.Database;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import rg0.j1;

/* loaded from: classes7.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f436609d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f436610e;

    public k(String str, long j16) {
        this.f436609d = str;
        this.f436610e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        StringBuilder sb6 = new StringBuilder("updateMediaTimeByTalker, talker=");
        String str = this.f436609d;
        sb6.append(str);
        sb6.append(", time=");
        long j16 = this.f436610e;
        sb6.append(j16);
        m2.j("RoamBackup.MediaPullObserver", sb6.toString(), null);
        r4 r4VarE = r4.E("RoamMediaTime", j1.b().h(), 1);
        Iterator it = q0.f87256a.h(false).iterator();
        while (it.hasNext()) {
            String str2 = ((com.tencent.wechat.aff.affroam.g) it.next()).f202440d + '_' + str;
            if (r4VarE.p(str2, Database.DictDefaultMatchValue) > j16) {
                r4VarE.y(str2, j16);
            }
        }
    }
}
