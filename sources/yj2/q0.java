package yj2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class q0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f437354a;

    public q0(Context context) {
        this.f437354a = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (m82.g.d(fVar)) {
            m2.j("ReplayBulletPopupHelper", "FinderLiveComplainReplayMsgRequest success!", null);
            ah0.v.V(new p0(this.f437354a));
        } else {
            m2.e("ReplayBulletPopupHelper", "FinderLiveComplainReplayMsgRequest fail:" + fVar.f66521b + ',' + fVar.f66520a + ',' + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
