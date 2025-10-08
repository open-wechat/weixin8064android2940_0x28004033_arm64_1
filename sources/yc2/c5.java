package yc2;

import com.tencent.mm.autogen.mmdata.rpt.FinderLivePlayErrorStruct;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class c5 {

    /* renamed from: a, reason: collision with root package name */
    public static final c5 f433796a = new c5();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f433797b = oh5.h.a(a5.f433756d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f433798c = oh5.h.a(b5.f433762d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f433799d = oh5.h.a(z4.f434739d);

    public final void a(long j16, int i16) {
        if (i16 == 1) {
            oh5.g gVar = f433797b;
            HashMap map = (HashMap) ((oh5.n) gVar).getValue();
            Long lValueOf = Long.valueOf(j16);
            Integer num = (Integer) ((HashMap) ((oh5.n) gVar).getValue()).get(Long.valueOf(j16));
            map.put(lValueOf, Integer.valueOf((num != null ? num : 0).intValue() + 1));
        } else if (i16 == 2) {
            oh5.g gVar2 = f433798c;
            HashMap map2 = (HashMap) ((oh5.n) gVar2).getValue();
            Long lValueOf2 = Long.valueOf(j16);
            Integer num2 = (Integer) ((HashMap) ((oh5.n) gVar2).getValue()).get(Long.valueOf(j16));
            map2.put(lValueOf2, Integer.valueOf((num2 != null ? num2 : 0).intValue() + 1));
        } else if (i16 == 3) {
            oh5.g gVar3 = f433799d;
            HashMap map3 = (HashMap) ((oh5.n) gVar3).getValue();
            Long lValueOf3 = Long.valueOf(j16);
            Integer num3 = (Integer) ((HashMap) ((oh5.n) gVar3).getValue()).get(Long.valueOf(j16));
            map3.put(lValueOf3, Integer.valueOf((num3 != null ? num3 : 0).intValue() + 1));
        }
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveVisitorUnknowHostReporter", "recordUnknowHostErrMsg liveId:" + j16 + ",source:" + i16, null);
        }
    }

    public final void b(boolean z16, long j16, String nickname, int i16) {
        String str;
        String string;
        kotlin.jvm.internal.o.g(nickname, "nickname");
        Integer num = i16 != 1 ? i16 != 2 ? i16 != 3 ? 0 : (Integer) ((HashMap) ((oh5.n) f433799d).getValue()).remove(Long.valueOf(j16)) : (Integer) ((HashMap) ((oh5.n) f433798c).getValue()).remove(Long.valueOf(j16)) : (Integer) ((HashMap) ((oh5.n) f433797b).getValue()).remove(Long.valueOf(j16));
        if (num == null || num.intValue() <= 0) {
            return;
        }
        int iC = y4.f434721a.c(j16, i16);
        if (iC == 1 || iC == 2) {
            if (z16) {
                str = "fixUnknowHost_stage" + iC + '_' + i16;
            } else {
                str = "fixUnknowHostFail_stage" + iC + '_' + i16;
            }
            if (z16) {
                string = num.toString();
            } else {
                string = num + ";netType:" + com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
            FinderLivePlayErrorStruct finderLivePlayErrorStruct = new FinderLivePlayErrorStruct();
            finderLivePlayErrorStruct.f54450i = 4L;
            finderLivePlayErrorStruct.f54445d = finderLivePlayErrorStruct.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str, true);
            finderLivePlayErrorStruct.f54446e = 0;
            finderLivePlayErrorStruct.f54447f = finderLivePlayErrorStruct.b("errMsg", string, true);
            finderLivePlayErrorStruct.f54448g = finderLivePlayErrorStruct.b("liveId", ah0.v.t(j16), true);
            finderLivePlayErrorStruct.f54449h = finderLivePlayErrorStruct.b("nickname", nickname, true);
            finderLivePlayErrorStruct.k();
        }
    }
}
