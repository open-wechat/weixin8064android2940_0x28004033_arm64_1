package yc2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import sf2.j5;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class b0 {
    public b0(kotlin.jvm.internal.i iVar) {
    }

    public final h65.c a(j5 rvFeed) {
        int integer;
        kotlin.jvm.internal.o.g(rvFeed, "rvFeed");
        boolean z16 = true;
        if (rvFeed instanceof BaseFinderFeed) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) rvFeed;
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            j = liveInfo != null ? liveInfo.getLong(0) : 0L;
            jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
            integer = liveInfo2 != null ? liveInfo2.getInteger(1) : 0;
        } else {
            if (rvFeed instanceof sf2.h1) {
                FinderObject finderObject = ((sf2.h1) rvFeed).f355383d;
                jp1 liveInfo3 = finderObject.getLiveInfo();
                j = liveInfo3 != null ? liveInfo3.getLong(0) : 0L;
                jp1 liveInfo4 = finderObject.getLiveInfo();
                integer = liveInfo4 != null ? liveInfo4.getInteger(1) : 0;
                return h65.j.d(Long.valueOf(j), Integer.valueOf(integer), Boolean.valueOf(z16));
            }
            integer = -1;
        }
        z16 = false;
        return h65.j.d(Long.valueOf(j), Integer.valueOf(integer), Boolean.valueOf(z16));
    }

    public final String b(j5 rvFeed) {
        String nickname;
        kotlin.jvm.internal.o.g(rvFeed, "rvFeed");
        return rvFeed instanceof BaseFinderFeed ? ((BaseFinderFeed) rvFeed).getFeedObject().getNickName() : (!(rvFeed instanceof sf2.h1) || (nickname = ((sf2.h1) rvFeed).f355383d.getNickname()) == null) ? "" : nickname;
    }
}
