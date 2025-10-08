package ya3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import ph5.n0;
import qb3.o;
import qb3.p;

/* loaded from: classes4.dex */
public final class d implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvFlexLiveList f433463d;

    public d(MusicMvFlexLiveList musicMvFlexLiveList) {
        this.f433463d = musicMvFlexLiveList;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((o) obj).f335231a == p.f335235f) {
            MusicMvFlexLiveList musicMvFlexLiveList = this.f433463d;
            musicMvFlexLiveList.A.g(n0.O0(musicMvFlexLiveList.f143239o));
        }
    }
}
