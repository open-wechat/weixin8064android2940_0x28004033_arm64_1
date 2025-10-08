package ze2;

import ah0.b0;
import ah0.v;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.v30;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.g0;
import n53.f1;
import n53.g1;
import n53.r1;
import n53.t1;
import ph5.c1;
import urgen.ur_54A4.UR_5769;
import urgen.ur_54A4.UR_6075;
import we2.u0;
import wq4.cf2;
import wq4.q04;
import xm2.m4;
import xm2.o9;
import xm2.p9;
import ye2.p0;

/* loaded from: classes2.dex */
public final class d implements p9 {

    /* renamed from: d */
    public final /* synthetic */ FinderVideoLayout f444415d;

    /* renamed from: e */
    public final /* synthetic */ m f444416e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f444417f;

    /* renamed from: g */
    public final /* synthetic */ q04 f444418g;

    /* renamed from: h */
    public final /* synthetic */ s0 f444419h;

    /* renamed from: i */
    public final /* synthetic */ g0 f444420i;

    /* renamed from: m */
    public final /* synthetic */ g0 f444421m;

    /* renamed from: n */
    public final /* synthetic */ c0 f444422n;

    public d(FinderVideoLayout finderVideoLayout, m mVar, BaseFinderFeed baseFinderFeed, q04 q04Var, s0 s0Var, g0 g0Var, g0 g0Var2, c0 c0Var) {
        this.f444415d = finderVideoLayout;
        this.f444416e = mVar;
        this.f444417f = baseFinderFeed;
        this.f444418g = q04Var;
        this.f444419h = s0Var;
        this.f444420i = g0Var;
        this.f444421m = g0Var2;
        this.f444422n = c0Var;
    }

    @Override // xm2.p9
    public void onVideoPause() {
        BaseFinderFeed baseFinderFeed;
        Object obj;
        long j16;
        long j17;
        long j18;
        c0 c0Var;
        g0 g0Var;
        String str;
        Object obj2;
        g0 g0Var2 = this.f444420i;
        if (g0Var2.f292780d > 0) {
            FinderVideoLayout finderVideoLayout = this.f444415d;
            long videoDurationMs = finderVideoLayout.getVideoDurationMs();
            long currentPosMs = finderVideoLayout.getCurrentPosMs();
            long jCurrentTimeMillis = System.currentTimeMillis() - g0Var2.f292780d;
            Long lValueOf = Long.valueOf(videoDurationMs);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            g0 g0Var3 = this.f444421m;
            Object objValueOf = lValueOf != null ? Float.valueOf((g0Var3.f292780d / lValueOf.longValue()) * 100) : 0;
            Long lValueOf2 = Long.valueOf(videoDurationMs);
            if (!(lValueOf2.longValue() > 0)) {
                lValueOf2 = null;
            }
            Number numberValueOf = lValueOf2 != null ? Float.valueOf((currentPosMs / lValueOf2.longValue()) * 100) : 0;
            c0 c0Var2 = this.f444422n;
            boolean z16 = c0Var2.f292771d;
            m mVar = this.f444416e;
            BaseFinderFeed baseFinderFeed2 = this.f444417f;
            if (z16) {
                com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = mVar.f444441e;
                if (eVar == null || (str = ((p0) eVar).f435181b) == null) {
                    str = "";
                }
                String strT = v.t(baseFinderFeed2.getItemId());
                c0Var = c0Var2;
                String sessionBuffer = baseFinderFeed2.getFeedObject().getFeedObject().getSessionBuffer();
                g0Var = g0Var3;
                j17 = currentPosMs;
                if (baseFinderFeed2 instanceof af2.a) {
                    String sessionId = ((af2.a) baseFinderFeed2).f2892i;
                    if (sessionId.length() == 0) {
                        int i16 = g1.f308956d;
                        sessionId = UR_6075.UR_BC6E();
                    }
                    int i17 = t1.f309003d;
                    BaseObjectDef baseObjectDefUR_1332 = UR_5769.UR_1332();
                    kotlin.jvm.internal.o.e(baseObjectDefUR_1332, "null cannot be cast to non-null type com.tencent.mm.plugin.mega_video.ur.ReportService");
                    kotlin.jvm.internal.o.g(sessionId, "sessionId");
                    j16 = videoDurationMs;
                    f1 f1Var = (f1) UR_5769.UR_0C6B(((t1) ((r1) baseObjectDefUR_1332)).getCppPointer(), sessionId);
                    v30 v30Var = new v30();
                    v30Var.f245217e = str;
                    boolean[] zArr = v30Var.A;
                    zArr[2] = true;
                    v30Var.f245218f = 281;
                    zArr[3] = true;
                    v30Var.f245219g = strT;
                    zArr[4] = true;
                    v30Var.f245222m = (int) jCurrentTimeMillis;
                    zArr[7] = true;
                    baseFinderFeed = baseFinderFeed2;
                    obj2 = objValueOf;
                    v30Var.f245223n = (int) (System.currentTimeMillis() - g0Var2.f292780d);
                    zArr[8] = true;
                    v30Var.f245221i = numberValueOf.intValue();
                    zArr[6] = true;
                    v30Var.f245224o = finderVideoLayout.getMaxPlayPercent();
                    zArr[9] = true;
                    v30Var.f245220h = sessionBuffer;
                    zArr[5] = true;
                    v30Var.f245226q = 1;
                    zArr[11] = true;
                    if (f1Var != null) {
                        byte[] byteArray = v30Var.toByteArray();
                        long cppPointer = ((g1) f1Var).getCppPointer();
                        kotlin.jvm.internal.o.d(byteArray);
                        UR_6075.UR_70DC(cppPointer, byteArray);
                    }
                } else {
                    baseFinderFeed = baseFinderFeed2;
                    obj2 = objValueOf;
                    j16 = videoDurationMs;
                }
                j18 = jCurrentTimeMillis;
                obj = obj2;
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb("exit_autoplay", null, c1.j(new oh5.l("view_id", "long_video_card"), new oh5.l("finder_context_id", str), new oh5.l("comment_scene", 281), new oh5.l("feed_id", strT), new oh5.l("session_buffer", sessionBuffer), new oh5.l("autoplay_duration", Long.valueOf(jCurrentTimeMillis)), new oh5.l("curr_progress", numberValueOf), new oh5.l("start_progress", obj2), new oh5.l("autoplay_start_ts", Long.valueOf(g0Var2.f292780d)), new oh5.l("autoplay_end_ts", Long.valueOf(System.currentTimeMillis()))), 1, false);
            } else {
                baseFinderFeed = baseFinderFeed2;
                obj = objValueOf;
                j16 = videoDurationMs;
                j17 = currentPosMs;
                j18 = jCurrentTimeMillis;
                c0Var = c0Var2;
                g0Var = g0Var3;
            }
            g0Var2.f292780d = 0L;
            mVar.getClass();
            m2.j("Finder.MegaVideoCardConvert", "onVideoPause " + v.t(baseFinderFeed.getItemId()) + " totalMs=" + j16 + ",curPosMs=" + j17 + "(%" + numberValueOf + "),startProgress=" + g0Var.f292780d + "(%" + obj + "),duration=" + j18 + ",durationExceed1S=" + c0Var.f292771d + '!', null);
        }
    }

    @Override // xm2.p9
    public void onVideoPlay() {
        u0 u0Var = u0.f391426a;
        boolean zH = u0Var.h();
        FinderVideoLayout finderVideoLayout = this.f444415d;
        finderVideoLayout.setMute(zH);
        o9 videoView = finderVideoLayout.getVideoView();
        if (videoView != null) {
            videoView.setMute(u0Var.h());
        }
        m mVar = this.f444416e;
        int iO = mVar.o();
        oh5.g gVar = mVar.f444445i;
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        BaseFinderFeed baseFinderFeed = this.f444417f;
        if (baseFinderFeed instanceof af2.a) {
            af2.a aVar = (af2.a) baseFinderFeed;
            int i16 = g1.f308956d;
            String strUR_BC6E = UR_6075.UR_BC6E();
            aVar.getClass();
            kotlin.jvm.internal.o.g(strUR_BC6E, "<set-?>");
            aVar.f2892i = strUR_BC6E;
        }
        m4 scalingInfoWrapper = finderVideoLayout.getScalingInfoWrapper();
        cf2 cf2Var = scalingInfoWrapper != null ? scalingInfoWrapper.f425055a : null;
        q04 q04Var = this.f444418g;
        if (q04Var != null && cf2Var != null) {
            float f16 = q04Var.getFloat(4);
            float f17 = q04Var.getFloat(5);
            if (cf2Var.getBoolean(1) && cf2Var.getFloat(4) > cf2Var.getFloat(3)) {
                float f18 = f17 * (cf2Var.getFloat(4) - cf2Var.getFloat(3));
                float f19 = f18 / f16;
                if (f19 >= 0.5625f) {
                    iO = (int) (iIntValue * (f16 / f18));
                } else {
                    iIntValue = (int) (iO * f19);
                }
            }
        }
        Object videoView2 = finderVideoLayout.getVideoView();
        View view = videoView2 instanceof View ? (View) videoView2 : null;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            boolean z16 = (layoutParams2.width == iO && layoutParams2.height == iIntValue) ? false : true;
            layoutParams2.width = iO;
            layoutParams2.height = iIntValue;
            layoutParams2.gravity = 17;
            if (z16) {
                view.requestLayout();
            }
        }
        View viewN = this.f444419h.n(R.id.hqu);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$convertMedia$5", "onVideoPlay", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$convertMedia$5", "onVideoPlay", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        g0 g0Var = this.f444420i;
        g0Var.f292780d = jCurrentTimeMillis;
        long currentPosMs = finderVideoLayout.getCurrentPosMs();
        g0 g0Var2 = this.f444421m;
        g0Var2.f292780d = currentPosMs;
        this.f444422n.f292771d = false;
        StringBuilder sb6 = new StringBuilder("onVideoPlay ");
        sb6.append(v.t(baseFinderFeed.getItemId()));
        sb6.append(" startPlay=");
        sb6.append(g0Var.f292780d);
        sb6.append(",startProgress=");
        sb6.append(g0Var2.f292780d);
        sb6.append(",displayW=");
        sb6.append(mVar.o());
        sb6.append(" displayH=");
        sb6.append(((Number) ((oh5.n) gVar).getValue()).intValue());
        sb6.append(", videoW=");
        sb6.append(q04Var != null ? Float.valueOf(q04Var.getFloat(4)) : null);
        sb6.append(" H=");
        sb6.append(q04Var != null ? Float.valueOf(q04Var.getFloat(5)) : null);
        sb6.append(",containerW=");
        ViewGroup.LayoutParams layoutParams3 = finderVideoLayout.getLayoutParams();
        sb6.append(layoutParams3 != null ? Integer.valueOf(layoutParams3.width) : null);
        sb6.append(" H=");
        ViewGroup.LayoutParams layoutParams4 = finderVideoLayout.getLayoutParams();
        sb6.append(layoutParams4 != null ? Integer.valueOf(layoutParams4.height) : null);
        sb6.append("! \n scalingInfo=");
        Object obj = q04Var != null ? (cf2) q04Var.getCustom(45) : null;
        if (obj == null) {
            obj = "";
        }
        sb6.append(b0.g(obj));
        sb6.append('!');
        m2.j("Finder.MegaVideoCardConvert", sb6.toString(), null);
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
        String string;
        if (j17 > 0) {
            if (j16 - this.f444421m.f292780d >= 1000) {
                this.f444422n.f292771d = true;
            }
            s0 s0Var = this.f444419h;
            SeekBar seekBar = (SeekBar) s0Var.n(R.id.oy0);
            if (seekBar != null) {
                seekBar.setVisibility(0);
            }
            SeekBar seekBar2 = (SeekBar) s0Var.n(R.id.oy0);
            if (seekBar2 != null) {
                seekBar2.setProgress(fi5.d.b((j16 * 1000.0f) / j17));
            }
            long j18 = (int) ((j17 - j16) / 1000);
            long j19 = j18 / 60;
            long j26 = j18 % 60;
            if (j26 < 10) {
                string = j19 + ":0" + j26;
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(j19);
                sb6.append(':');
                sb6.append(j26);
                string = sb6.toString();
            }
            ((TextView) s0Var.n(R.id.d55)).setText(string);
        }
    }
}
