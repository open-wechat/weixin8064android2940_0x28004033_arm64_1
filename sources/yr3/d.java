package yr3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import av3.h;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.v;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cr3.k;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;
import mt3.a1;
import n04.g;
import pw3.x0;
import qu3.l1;
import qu3.z1;
import vr3.p;
import vr3.r;
import vr3.s;
import wq4.q84;

/* loaded from: classes4.dex */
public final class d extends com.tencent.mm.plugin.sns.ad.improve.base.item.c implements n04.d, x4 {
    public final String C;
    public final xr3.c D;
    public SnsInfo E;
    public int F;
    public int G;
    public e H;
    public final s I;

    /* renamed from: J */
    public l1 f438995J;
    public v K;
    public AdLivingStreamContainer L;
    public k M;
    public final boolean N;
    public CommonShakeLogic P;
    public final View.OnClickListener Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, r baseDataProvider, p baseActionProvider, s baseLayoutProvider) {
        super(context, baseDataProvider, baseActionProvider, baseLayoutProvider);
        o.g(context, "context");
        o.g(baseDataProvider, "baseDataProvider");
        o.g(baseActionProvider, "baseActionProvider");
        o.g(baseLayoutProvider, "baseLayoutProvider");
        this.C = "AdImproveVideoTimelineItem";
        this.D = new xr3.c("AdImproveVideoTimelineItem");
        this.I = new as3.a(context);
        SnsMethodCalculate.markStartTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
        boolean z16 = false;
        try {
            boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_sns_ad_common_shake_enable, -1) != 0;
            SnsMethodCalculate.markEndTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
            z16 = z17;
        } catch (Exception e16) {
            m2.e("CommonShakeLogic", "isExpEnabled, exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("isExpEnabled", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$Companion");
        }
        this.N = z16;
        this.Q = new b(this);
    }

    @Override // com.tencent.mm.plugin.sns.ad.improve.base.item.a
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        return this.C;
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        String str;
        String str2;
        String str3;
        String str4;
        e eVar;
        String str5;
        FrameLayout frameLayoutB;
        a1 a1VarF;
        ImageView imageView;
        h hVar;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        String str6 = this.C;
        m2.j(str6, "play, pos=" + i16, null);
        SnsMethodCalculate.markStartTimeMs("doStartPlay", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        boolean zA = v.f153980e.a(this.E);
        xr3.c cVar = this.D;
        if (!zA) {
            SnsInfo snsInfo = this.E;
            if (snsInfo != null) {
                cVar.a("playOnlineVideo");
                TimeLineObject timeLine = snsInfo.getTimeLine();
                o.f(timeLine, "getTimeLine(...)");
                SnsMethodCalculate.markStartTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                try {
                    eVar = this.H;
                } catch (Exception e16) {
                    e = e16;
                    str = AssetExtension.SCENE_PLAY;
                    str2 = "doStartPlay";
                    str3 = "playOnlineVideo";
                }
                if (eVar != null) {
                    try {
                        frameLayoutB = eVar.b();
                    } catch (Exception e17) {
                        e = e17;
                        str = AssetExtension.SCENE_PLAY;
                        str2 = "doStartPlay";
                        str5 = "playOnlineVideo";
                    }
                    if (frameLayoutB == null) {
                        str = AssetExtension.SCENE_PLAY;
                        str2 = "doStartPlay";
                        str3 = "playOnlineVideo";
                        try {
                            SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                        } catch (Exception e18) {
                            e = e18;
                            m2.e(str6, "playOnlineVideo, exp=" + e, null);
                            SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                            cVar.b(str3);
                            str4 = str2;
                            SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                        }
                        cVar.b(str3);
                        str4 = str2;
                    } else {
                        q84 q84VarB = z1.b(timeLine);
                        if (q84VarB == null || (a1VarF = ((ur3.b) getBaseDataProvider()).f()) == null) {
                            SnsMethodCalculate.markEndTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                            str = AssetExtension.SCENE_PLAY;
                            str2 = "doStartPlay";
                            str3 = "playOnlineVideo";
                            cVar.b(str3);
                            str4 = str2;
                        } else {
                            String str7 = timeLine.Id;
                            String localid = snsInfo.getLocalid();
                            cVar.a("pause");
                            g.a().d();
                            str = AssetExtension.SCENE_PLAY;
                            try {
                                SnsMethodCalculate.markStartTimeMs("hidePauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                str2 = "doStartPlay";
                                try {
                                    e eVar2 = this.H;
                                    if (eVar2 != null) {
                                        str5 = "playOnlineVideo";
                                        try {
                                            SnsMethodCalculate.markStartTimeMs("getStatusIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
                                            imageView = eVar2.f439000e;
                                            SnsMethodCalculate.markEndTimeMs("getStatusIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
                                        } catch (Exception e19) {
                                            e = e19;
                                            str3 = str5;
                                            m2.e(str6, "playOnlineVideo, exp=" + e, null);
                                            SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                            cVar.b(str3);
                                            str4 = str2;
                                            SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                        }
                                    } else {
                                        str5 = "playOnlineVideo";
                                        imageView = null;
                                    }
                                    if (imageView != null) {
                                        imageView.setVisibility(4);
                                    }
                                    SnsMethodCalculate.markEndTimeMs("hidePauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                    cVar.c("pause");
                                    cVar.a("builder-init");
                                    hVar = new h(str6);
                                    hVar.a(frameLayoutB);
                                    hVar.b(q84VarB);
                                    hVar.c(snsInfo);
                                    hVar.d(localid);
                                    hVar.g(str7);
                                    cVar.c("builder-init");
                                    cVar.a("start-play");
                                    hVar.f(a1VarF);
                                } catch (Exception e26) {
                                    e = e26;
                                    str5 = "playOnlineVideo";
                                    str3 = str5;
                                    m2.e(str6, "playOnlineVideo, exp=" + e, null);
                                    SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                    cVar.b(str3);
                                    str4 = str2;
                                    SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                    SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                }
                            } catch (Exception e27) {
                                e = e27;
                                str2 = "doStartPlay";
                            }
                            try {
                                hVar.e(1, new c(this));
                                cVar.c("start-play");
                                str3 = str5;
                            } catch (Exception e28) {
                                e = e28;
                                str3 = str5;
                                m2.e(str6, "playOnlineVideo, exp=" + e, null);
                                SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                cVar.b(str3);
                                str4 = str2;
                                SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                            }
                            SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                            cVar.b(str3);
                            str4 = str2;
                        }
                    }
                } else {
                    str = AssetExtension.SCENE_PLAY;
                    str2 = "doStartPlay";
                    str3 = "playOnlineVideo";
                    SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
                    cVar.b(str3);
                    str4 = str2;
                }
            }
            SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        }
        cVar.a("startAdStreamPlayer");
        if (this.K != null) {
            n04.e0.d().k();
            g.a().e(this);
            v vVar = this.K;
            if (vVar != null) {
                vVar.i();
            }
        }
        cVar.b("startAdStreamPlayer");
        str = AssetExtension.SCENE_PLAY;
        str4 = "doStartPlay";
        SnsMethodCalculate.markEndTimeMs(str4, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        CommonShakeLogic commonShakeLogic = this.P;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        m2.j(this.C, "onUIPause", null);
        h(v.f153980e.a(this.E));
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ad.improve.base.item.d
    public void g(long j16) {
        v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        m2.j("LifeCycleAdItem", "onAdRemoved, id=" + x0.t0(j16) + ", lastState=" + this.f152996s, null);
        this.f152996s = 1;
        if (j16 != this.f152997t) {
            m2.e("LifeCycleAdItem", "onAdRemoved, diff snsId, onAdAdded Id=" + x0.t0(this.f152997t), null);
            g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_GET_METADATA, 9);
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.base.item.LifeCycleAdItem");
        m2.j(this.C, "onAdRemoved, snsId=" + x0.t0(j16), null);
        xr3.c cVar = this.D;
        cVar.a("onAdRemoved");
        if (this.K != null && v.f153980e.a(this.E) && (vVar = this.K) != null) {
            vVar.b();
        }
        cVar.b("onAdRemoved");
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        View viewA;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        e eVar = this.H;
        if (eVar == null || (viewA = eVar.a()) == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            return null;
        }
        int[] iArr = new int[2];
        viewA.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, viewA.getMeasuredWidth() + i16, viewA.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        return rect;
    }

    public final void h(boolean z16) {
        a1 a1VarF;
        SnsMethodCalculate.markStartTimeMs("doPausePlay", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        if (z16) {
            v vVar = this.K;
            if (vVar != null) {
                vVar.g();
            }
        } else {
            SnsInfo snsInfo = this.E;
            SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
            if (snsInfo != null && (a1VarF = ((ur3.b) getBaseDataProvider()).f()) != null) {
                a1VarF.s(snsInfo.field_snsId);
            }
            SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        }
        SnsMethodCalculate.markEndTimeMs("doPausePlay", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x0491  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.tencent.mm.plugin.sns.storage.SnsInfo r17, wq4.q84 r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 1249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yr3.d.i(com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, int, int):void");
    }

    public final void j(View view, FrameLayout frameLayout, View view2) {
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        if (view == null || frameLayout == null || view2 == null) {
            m2.e(this.C, "initCommonShakeLogic, params err", null);
        } else {
            Context context = getContext();
            o.f(context, "getContext(...)");
            this.P = new CommonShakeLogic(context, frameLayout, view2, 0, new a(view));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    public final void k() {
        SnsMethodCalculate.markStartTimeMs("showPauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        e eVar = this.H;
        if (eVar != null) {
            SnsMethodCalculate.markStartTimeMs("getStatusIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
            ImageView imageView = eVar.f439000e;
            SnsMethodCalculate.markEndTimeMs("getStatusIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
            if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(is4.a.i(imageView.getContext(), R.raw.shortvideo_play_btn));
            }
        }
        SnsMethodCalculate.markEndTimeMs("showPauseIcon", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        m2.j(this.C, "pause", null);
        boolean zA = v.f153980e.a(this.E);
        if (!zA) {
            k();
        }
        h(zA);
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }

    @Override // n04.d
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdImproveVideoTimelineItem");
    }
}
