package ym2;

import android.view.View;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImgFeedMusicTag f437843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(FinderImgFeedMusicTag finderImgFeedMusicTag) {
        super(1);
        this.f437843d = finderImgFeedMusicTag;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zB;
        View musicViewInManager = (View) obj;
        kotlin.jvm.internal.o.g(musicViewInManager, "musicViewInManager");
        FinderImgFeedMusicTag finderImgFeedMusicTag = this.f437843d;
        if (finderImgFeedMusicTag != null) {
            m2.j("FinderImgFeedMusicPlayer", "focusView:" + finderImgFeedMusicTag.getId() + ",other:" + musicViewInManager.getId(), null);
            zB = kotlin.jvm.internal.o.b(finderImgFeedMusicTag, musicViewInManager);
        } else {
            zB = false;
        }
        return Boolean.valueOf(zB);
    }
}
