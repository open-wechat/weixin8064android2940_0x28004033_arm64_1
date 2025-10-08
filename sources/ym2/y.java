package ym2;

import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;

/* loaded from: classes2.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoAutoPlayManager f437849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f437850e;

    public y(FinderVideoAutoPlayManager finderVideoAutoPlayManager, String str) {
        this.f437849d = finderVideoAutoPlayManager;
        this.f437850e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoAutoPlayManager finderVideoAutoPlayManager = this.f437849d;
        finderVideoAutoPlayManager.f123013w.add(this.f437850e);
        finderVideoAutoPlayManager.r0(finderVideoAutoPlayManager.f123001h, true);
    }
}
