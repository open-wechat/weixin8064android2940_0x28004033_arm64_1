package ym2;

import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;

/* loaded from: classes2.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h42.a f437841d;

    /* renamed from: e */
    public final /* synthetic */ FinderVideoAutoPlayManager f437842e;

    public u(h42.a aVar, FinderVideoAutoPlayManager finderVideoAutoPlayManager) {
        this.f437841d = aVar;
        this.f437842e = finderVideoAutoPlayManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = ((h42.s) this.f437841d).f258971j != 5;
        FinderVideoAutoPlayManager finderVideoAutoPlayManager = this.f437842e;
        finderVideoAutoPlayManager.r0(finderVideoAutoPlayManager.f123001h, z16);
    }
}
