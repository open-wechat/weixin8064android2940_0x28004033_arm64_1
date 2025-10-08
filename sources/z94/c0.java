package z94;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ma6;

/* loaded from: classes14.dex */
public class c0 extends x94.h {
    public final View E;
    public e4 F;
    public b0 G;

    public c0(Context context) {
        super(context);
        this.E = this.f152720e.findViewById(R.id.f41582gh5);
    }

    @Override // x94.h
    public void A() {
        setVisibility(0);
        this.f152724i.setVisibility(0);
        if (this.F == null) {
            this.F = new e4(new a0(this), false);
        }
        this.F.d();
        this.F.c(2000L, 2000L);
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getBarPointWidth() {
        return this.f152723h.getWidth();
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.f45568d21;
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void o() {
        super.o();
        b0 b0Var = this.G;
        if (b0Var != null) {
            int i16 = this.f152728p;
            int videoTotalTime = getVideoTotalTime();
            z zVar = ((k) b0Var).f442937a;
            int width = videoTotalTime > 0 ? (zVar.f421666y.getWidth() * i16) / videoTotalTime : 0;
            j94.d dVar = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).I.f421618f;
            if (dVar != null && dVar.f278703d < ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.c()) {
                dVar.f278703d = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.c();
            }
            if (((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.d()) {
                int iC = ((TopStoryBaseVideoUI) zVar.getListVideoUIComponent()).K.c() / 1000;
                if (((o94.p) bv4.n0.c(o94.p.class)).f317442f.containsKey(zVar.E.f404806h)) {
                    ((o94.p) bv4.n0.c(o94.p.class)).f317442f.put(zVar.E.f404806h, Integer.valueOf(iC));
                }
            }
            if (!(zVar.G.getVisibility() == 0)) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.f421665x.getLayoutParams();
                layoutParams.width = width;
                zVar.f421665x.setLayoutParams(layoutParams);
                zVar.f421665x.requestLayout();
                zVar.f421664w.setVisibility(0);
            }
            ma6 ma6Var = zVar.E;
            int i17 = ma6Var.L & 256;
            x94.b bVar = zVar.A;
            if (i17 <= 0) {
                bVar.C5(ma6Var, zVar, i16, videoTotalTime);
            }
            bVar.O0(zVar.E, zVar, i16, videoTotalTime);
        }
    }

    public void setFullScreenBtnClickListener(View.OnClickListener onClickListener) {
        this.E.setOnClickListener(onClickListener);
    }

    public void setOnUpdateProgressLenListener(b0 b0Var) {
        this.G = b0Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        b0 b0Var;
        super.setVisibility(i16);
        if (i16 != 8 && i16 != 4) {
            if (i16 != 0 || (b0Var = this.G) == null) {
                return;
            }
            z zVar = ((k) b0Var).f442937a;
            zVar.f421664w.setVisibility(8);
            if (zVar.E.V != null) {
                View view = zVar.K;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$10", "onControlBarVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$10", "onControlBarVisible", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) zVar.K.getLayoutParams();
                layoutParams.bottomMargin = is4.a.f(zVar.getContext(), R.dimen.f36535df);
                zVar.K.setLayoutParams(layoutParams);
            }
            if (zVar.M.getVisibility() == 0) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) zVar.M.getLayoutParams();
                layoutParams2.bottomMargin = is4.a.f(zVar.getContext(), R.dimen.f36535df);
                zVar.M.setLayoutParams(layoutParams2);
                return;
            }
            return;
        }
        b0 b0Var2 = this.G;
        if (b0Var2 != null) {
            z zVar2 = ((k) b0Var2).f442937a;
            if (zVar2.E.V != null) {
                m2.j("MicroMsg.TopStory.TopStoryListVideoContainer", "longVideoInfo onControlBarGone", null);
                View view2 = zVar2.K;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$10", "onControlBarGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$10", "onControlBarGone", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (((TopStoryBaseVideoUI) zVar2.getListVideoUIComponent()).K.f421715e && (((TopStoryBaseVideoUI) zVar2.getListVideoUIComponent()).K.d() || ((TopStoryBaseVideoUI) zVar2.getListVideoUIComponent()).K.f421716f)) {
                zVar2.f421664w.setVisibility(0);
            } else {
                zVar2.f421664w.setVisibility(8);
            }
            if (zVar2.M.getVisibility() == 0) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) zVar2.M.getLayoutParams();
                layoutParams3.bottomMargin = is4.a.f(zVar2.getContext(), R.dimen.f36550dv);
                zVar2.M.setLayoutParams(layoutParams3);
            }
        }
    }

    @Override // x94.h
    public void z() {
        setVisibility(8);
    }
}
