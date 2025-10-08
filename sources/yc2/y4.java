package yc2;

import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.FinderLivePlayErrorStruct;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes13.dex */
public final class y4 {

    /* renamed from: a */
    public static final y4 f434721a = new y4();

    /* renamed from: b */
    public static final oh5.g f434722b = oh5.h.a(x4.f434697d);

    /* renamed from: c */
    public static final Set f434723c = ph5.z.y0(new Integer[]{Integer.valueOf(TXLiveConstants.PLAY_ERR_NET_DISCONNECT), Integer.valueOf(TXLiveConstants.PLAY_ERR_GET_RTMP_ACC_URL_FAIL), Integer.valueOf(TXLiveConstants.PLAY_ERR_FILE_NOT_FOUND), -2304, Integer.valueOf(TXLiveConstants.PLAY_ERR_HLS_KEY), Integer.valueOf(TXLiveConstants.PLAY_ERR_GET_PLAYINFO_FAIL), Integer.valueOf(TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL)});

    /* renamed from: d */
    public static final Set f434724d = ph5.z.y0(new Integer[]{2101, 2102, Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT), Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECV_DATA_LAG), 2105, 2106, Integer.valueOf(TXLiveConstants.PLAY_WARNING_VIDEO_DISCONTINUITY), 2108, 3001, 3002, 3003, 3005});

    /* renamed from: e */
    public static final oh5.g f434725e = oh5.h.a(v4.f434641d);

    /* renamed from: f */
    public static final oh5.g f434726f = oh5.h.a(w4.f434668d);

    /* renamed from: g */
    public static final oh5.g f434727g = oh5.h.a(u4.f434633d);

    public final void a(long j16, String nickname, int i16) {
        kotlin.jvm.internal.o.g(nickname, "nickname");
        StringBuilder sb6 = new StringBuilder("onDisconnect_");
        int i17 = s4.f434507a;
        sb6.append(i16);
        e(sb6.toString(), j16, nickname);
        c5.f433796a.b(false, j16, nickname, i16);
    }

    public final void b(long j16, String nickname, int i16) {
        kotlin.jvm.internal.o.g(nickname, "nickname");
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorPlayReporter", "firstFrameCallback source:" + i16 + ", liveRoom size:" + ((HashMap) ((oh5.n) f434725e).getValue()).size() + ",nearby size:" + ((HashMap) ((oh5.n) f434726f).getValue()).size() + ",liveFeed size:" + ((HashMap) ((oh5.n) f434727g).getValue()).size() + '!', null);
        }
        e("onFirstFrame_" + i16, j16, nickname);
        c5.f433796a.b(true, j16, nickname, i16);
        d(j16, i16, 2);
    }

    public final int c(long j16, int i16) {
        if (i16 == 1) {
            Integer num = (Integer) ((HashMap) ((oh5.n) f434725e).getValue()).get(Long.valueOf(j16));
            return (num != null ? num : -1).intValue();
        }
        if (i16 == 2) {
            Integer num2 = (Integer) ((HashMap) ((oh5.n) f434726f).getValue()).get(Long.valueOf(j16));
            return (num2 != null ? num2 : -1).intValue();
        }
        if (i16 != 3) {
            return -1;
        }
        Integer num3 = (Integer) ((HashMap) ((oh5.n) f434727g).getValue()).get(Long.valueOf(j16));
        return (num3 != null ? num3 : -1).intValue();
    }

    public final void d(long j16, int i16, int i17) {
        oh5.g gVar = f434727g;
        oh5.g gVar2 = f434726f;
        oh5.g gVar3 = f434725e;
        if (i16 == 1) {
            ((HashMap) ((oh5.n) gVar3).getValue()).put(Long.valueOf(j16), Integer.valueOf(i17));
        } else if (i16 == 2) {
            ((HashMap) ((oh5.n) gVar2).getValue()).put(Long.valueOf(j16), Integer.valueOf(i17));
        } else if (i16 == 3) {
            ((HashMap) ((oh5.n) gVar).getValue()).put(Long.valueOf(j16), Integer.valueOf(i17));
        }
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorPlayReporter", "recordStage liveRoom size:" + ((HashMap) ((oh5.n) gVar3).getValue()).size() + ",nearby size:" + ((HashMap) ((oh5.n) gVar2).getValue()).size() + ",liveFeed size:" + ((HashMap) ((oh5.n) gVar).getValue()).size() + '!', null);
        }
    }

    public final void e(String scene, long j16, String nickname) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        FinderLivePlayErrorStruct finderLivePlayErrorStruct = new FinderLivePlayErrorStruct();
        finderLivePlayErrorStruct.f54450i = 4L;
        finderLivePlayErrorStruct.f54445d = finderLivePlayErrorStruct.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, scene, true);
        finderLivePlayErrorStruct.f54446e = 0;
        finderLivePlayErrorStruct.f54448g = finderLivePlayErrorStruct.b("liveId", ah0.v.t(j16), true);
        finderLivePlayErrorStruct.f54449h = finderLivePlayErrorStruct.b("nickname", nickname, true);
        finderLivePlayErrorStruct.k();
    }

    public final void f(int i16, Bundle bundle, long j16, String nickname, int i17) {
        String str;
        String string;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        int iC = c(j16, i17);
        boolean zContains = f434723c.contains(Integer.valueOf(i16));
        if (zContains || f434724d.contains(Integer.valueOf(i16))) {
            int i18 = com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
            String str2 = ((bundle == null || (string = bundle.getString(TXLiveConstants.EVT_DESCRIPTION)) == null) ? null : wk5.i0.r(string, ",", ";", false)) + ";netType:" + i18;
            if (zContains) {
                str = "onPlayError_stage" + iC + '_' + i17;
            } else {
                str = "onPlayWarning_stage" + iC + '_' + i17;
            }
            FinderLivePlayErrorStruct finderLivePlayErrorStruct = new FinderLivePlayErrorStruct();
            finderLivePlayErrorStruct.f54450i = 4L;
            finderLivePlayErrorStruct.f54445d = finderLivePlayErrorStruct.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str, true);
            finderLivePlayErrorStruct.f54446e = i16;
            finderLivePlayErrorStruct.f54447f = finderLivePlayErrorStruct.b("errMsg", str2, true);
            finderLivePlayErrorStruct.f54448g = finderLivePlayErrorStruct.b("liveId", ah0.v.t(j16), true);
            finderLivePlayErrorStruct.f54449h = finderLivePlayErrorStruct.b("nickname", nickname, true);
            finderLivePlayErrorStruct.k();
        }
    }

    public final void g(String msg, long j16, String nickname, int i16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        d(j16, i16, 1);
        StringBuilder sb6 = new StringBuilder(msg + ";netType:" + com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a));
        if (((Boolean) ((oh5.n) f434722b).getValue()).booleanValue()) {
            sb6.append(";supportWidevine");
        }
        FinderLivePlayErrorStruct finderLivePlayErrorStruct = new FinderLivePlayErrorStruct();
        finderLivePlayErrorStruct.f54450i = 4L;
        finderLivePlayErrorStruct.f54445d = finderLivePlayErrorStruct.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "pluginStartPlay_" + i16, true);
        finderLivePlayErrorStruct.f54446e = 0;
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderLivePlayErrorStruct.f54447f = finderLivePlayErrorStruct.b("errMsg", wk5.i0.r(string, ",", "_", false), true);
        finderLivePlayErrorStruct.f54448g = finderLivePlayErrorStruct.b("liveId", ah0.v.t(j16), true);
        finderLivePlayErrorStruct.f54449h = finderLivePlayErrorStruct.b("nickname", nickname, true);
        finderLivePlayErrorStruct.k();
    }
}
