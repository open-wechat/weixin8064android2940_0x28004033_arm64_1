package y62;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.autogen.mmdata.rpt.LiveRoomPlayStatusStruct;

/* loaded from: classes13.dex */
public abstract class zm {
    public static final void a(LiveRoomPlayStatusStruct liveRoomPlayStatusStruct, long j16, int i16, String curPlayUrl, long j17, String liveId, String anchorName) {
        kotlin.jvm.internal.o.g(liveRoomPlayStatusStruct, "<this>");
        kotlin.jvm.internal.o.g(curPlayUrl, "curPlayUrl");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(anchorName, "anchorName");
        liveRoomPlayStatusStruct.f55826d = System.currentTimeMillis();
        liveRoomPlayStatusStruct.f55827e = i16;
        liveRoomPlayStatusStruct.f55828f = j17 / 1000;
        liveRoomPlayStatusStruct.f55829g = j16;
        liveRoomPlayStatusStruct.f55833k = liveRoomPlayStatusStruct.b(V2TXJSAdapterConstants.PLAYER_KEY_PLAY_URL, wk5.i0.r(curPlayUrl, ",", "_", false), true);
        liveRoomPlayStatusStruct.f55830h = liveRoomPlayStatusStruct.b("streamId", vi0.g0.f381988a.d(curPlayUrl), true);
        liveRoomPlayStatusStruct.f55831i = liveRoomPlayStatusStruct.b("liveid", liveId, true);
        liveRoomPlayStatusStruct.f55832j = liveRoomPlayStatusStruct.b("anchorNickname", anchorName, true);
        liveRoomPlayStatusStruct.k();
        ((fk2.f3) ((pp2.j9) bv4.n0.c(pp2.j9.class))).Dg(liveRoomPlayStatusStruct);
    }
}
