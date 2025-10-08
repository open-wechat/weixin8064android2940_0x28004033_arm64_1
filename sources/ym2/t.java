package ym2;

import android.os.Message;
import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes2.dex */
public final class t implements n3 {

    /* renamed from: d */
    public final /* synthetic */ FinderVideoAutoPlayManager f437840d;

    public t(FinderVideoAutoPlayManager finderVideoAutoPlayManager) {
        this.f437840d = finderVideoAutoPlayManager;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        FinderVideoAutoPlayManager finderVideoAutoPlayManager = this.f437840d;
        if (i16 == 1) {
            m2.j("Finder.VideoAutoPlayManager", "data change to check play...", null);
            finderVideoAutoPlayManager.r0(finderVideoAutoPlayManager.f123001h, false);
        } else if (i16 == 2) {
            Object obj = it.obj;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            finderVideoAutoPlayManager.getClass();
            if (jLongValue == FinderVideoAutoPlayManager.f122999z) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                m2.j("Finder.VideoAutoPlayManager", "feedId:" + jLongValue + " no eqauls current center feed", null);
            }
        }
        return true;
    }
}
