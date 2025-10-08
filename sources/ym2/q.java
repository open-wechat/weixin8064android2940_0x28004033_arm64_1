package ym2;

import android.os.Message;
import com.tencent.mm.plugin.finder.video.autoplay.FinderMultiFlowVideoAutoPlayManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes2.dex */
public final class q implements n3 {

    /* renamed from: d */
    public final /* synthetic */ FinderMultiFlowVideoAutoPlayManager f437836d;

    public q(FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager) {
        this.f437836d = finderMultiFlowVideoAutoPlayManager;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 1) {
            m2.j("Finder.VideoAutoPlayManager", "data change to check play...", null);
            int i16 = it.arg1;
            FinderMultiFlowVideoAutoPlayManager finderMultiFlowVideoAutoPlayManager = this.f437836d;
            finderMultiFlowVideoAutoPlayManager.getClass();
            finderMultiFlowVideoAutoPlayManager.f122987h.post(new o(finderMultiFlowVideoAutoPlayManager, i16));
        }
        return true;
    }
}
