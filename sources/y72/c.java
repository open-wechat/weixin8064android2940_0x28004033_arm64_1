package y72;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class c extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ d f432718d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f432719e;

    public c(d dVar, di5.l lVar) {
        this.f432718d = dVar;
        this.f432719e = lVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        d dVar = this.f432718d;
        if (i16 == 2009) {
            dVar.getClass();
            m2.j("FinderFluentShopWindowDirector", "switchInLiveRoom onPlayEvent PLAY_EVT_CHANGE_RESOLUTION", null);
        } else {
            if (i16 != 2033) {
                return;
            }
            dVar.getClass();
            m2.j("FinderFluentShopWindowDirector", "switchInLiveRoom switch view success. #1", null);
            this.f432719e.invoke(Boolean.FALSE);
            di5.a aVar = dVar.f432721e;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
