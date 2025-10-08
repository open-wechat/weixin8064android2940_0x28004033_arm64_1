package y94;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.gt5;
import wq4.ma6;

/* loaded from: classes14.dex */
public class c0 extends x94.h {
    public View E;
    public View F;
    public ImageView G;
    public TextView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f433270J;
    public View K;
    public View L;
    public View M;
    public View N;
    public View P;
    public TextView Q;
    public TextView R;
    public ImageView S;
    public ImageView T;
    public ImageView U;
    public TextView V;
    public View W;

    /* renamed from: l1, reason: collision with root package name */
    public b0 f433271l1;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f433272p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f433273p1;

    /* renamed from: x0, reason: collision with root package name */
    public e4 f433274x0;

    /* renamed from: y0, reason: collision with root package name */
    public ma6 f433275y0;

    @Override // x94.h
    public void A() {
        setVisibility(0);
        this.f152724i.setVisibility(0);
        if (this.f433274x0 == null) {
            this.f433274x0 = new e4(new a0(this), false);
        }
        this.f433274x0.d();
        this.f433274x0.c(2000L, 2000L);
    }

    public void B() {
        e4 e4Var = this.f433274x0;
        if (e4Var != null) {
            e4Var.d();
            this.f433274x0.c(2000L, 2000L);
        }
    }

    public void C() {
        e4 e4Var = this.f433274x0;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    public void D(ma6 ma6Var) {
        this.f433275y0 = ma6Var;
        View view = this.E;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.a1u);
        this.f152725m.setTextSize(0, dimensionPixelSize);
        this.f152726n.setTextSize(0, dimensionPixelSize);
        ViewGroup.LayoutParams layoutParams = this.K.getLayoutParams();
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.a1t);
        this.K.setLayoutParams(layoutParams);
        if (ma6Var.D.size() > 0) {
            View view2 = this.L;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.M;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LinkedList linkedList = ma6Var.D;
            gt5 gt5Var = (gt5) linkedList.get(0);
            this.N.setTag(gt5Var);
            this.Q.setText(gt5Var.f400286e);
            this.Q.setVisibility(0);
            View view4 = this.N;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.S.setVisibility(8);
            if (!x8.K0(gt5Var.f400292n)) {
                vu0.a.b().h(gt5Var.f400292n, this.S, o94.u.f317453b);
                this.S.setVisibility(0);
            }
            if (linkedList.size() > 1) {
                gt5 gt5Var2 = (gt5) linkedList.get(1);
                this.P.setTag(gt5Var2);
                this.R.setText(gt5Var2.f400286e);
                this.R.setVisibility(0);
                View view5 = this.P;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.T.setVisibility(8);
                if (!x8.K0(gt5Var2.f400292n)) {
                    vu0.a.b().h(gt5Var2.f400292n, this.T, o94.u.f317453b);
                    this.T.setVisibility(0);
                }
            } else {
                View view6 = this.P;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.R.setVisibility(8);
            }
        } else {
            View view7 = this.L;
            if (view7 != null) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view8 = this.M;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        E(ma6Var);
        if (this.f433273p1) {
            View view9 = this.M;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view10 = this.W;
        if (view10 != null && this.V != null && this.U != null) {
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.V.setVisibility(8);
            this.U.setVisibility(8);
            if (!x8.K0(ma6Var.f404816t)) {
                this.V.setText(ma6Var.f404816t);
                this.V.setVisibility(0);
                if (x94.z0.f(ma6Var)) {
                    View view11 = this.W;
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.add(0);
                    Collections.reverse(arrayList11);
                    ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                    ie0.a.f(view11, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (x8.K0(ma6Var.C)) {
                    this.U.setImageResource(R.drawable.bhm);
                } else {
                    vu0.a.b().h(ma6Var.C, this.U, o94.u.f317452a);
                }
                this.U.setVisibility(0);
            }
        }
        TextView textView = this.f433272p0;
        if (textView != null) {
            textView.setText(ma6Var.f404802d);
        }
    }

    public void E(ma6 ma6Var) {
        if ((ma6Var.L & 128) <= 0) {
            View view = this.F;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateWowUI", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateWowUI", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.F;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateWowUI", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "updateWowUI", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (ma6Var.R) {
            this.G.setImageResource(R.raw.top_story_wow_selected);
            this.H.setTextColor(getResources().getColor(R.color.a9b));
        } else {
            this.G.setImageResource(R.raw.top_story_wow_unselected);
            this.H.setTextColor(getResources().getColor(R.color.f36366ab0));
        }
        this.H.setText(o94.u.p(ma6Var.X));
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getBarPointWidth() {
        return this.f152723h.getWidth();
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public int getLayoutId() {
        return R.layout.d1p;
    }

    public View getWowView() {
        return this.F;
    }

    @Override // x94.h, com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void m() {
        super.m();
        this.I = this.f152720e.findViewById(R.id.cgt);
        this.E = this.f152720e.findViewById(R.id.msx);
        this.F = this.f152720e.findViewById(R.id.poj);
        this.G = (ImageView) this.f152720e.findViewById(R.id.poi);
        this.H = (TextView) this.f152720e.findViewById(R.id.poh);
        this.f433270J = this.f152720e.findViewById(R.id.f42774lc1);
        this.K = this.f152720e.findViewById(R.id.f42773lc0);
        this.L = this.f152720e.findViewById(R.id.nwl);
        this.M = this.f152720e.findViewById(R.id.avu);
        this.N = this.f152720e.findViewById(R.id.nvx);
        this.P = this.f152720e.findViewById(R.id.f43401nw1);
        this.Q = (TextView) this.f152720e.findViewById(R.id.nvy);
        this.R = (TextView) this.f152720e.findViewById(R.id.f43402nw2);
        this.S = (ImageView) this.f152720e.findViewById(R.id.nvw);
        this.T = (ImageView) this.f152720e.findViewById(R.id.f43400nw0);
        this.U = (ImageView) this.f152720e.findViewById(R.id.ne8);
        this.V = (TextView) this.f152720e.findViewById(R.id.nec);
        this.W = this.f152720e.findViewById(R.id.ne7);
        this.f433272p0 = (TextView) this.f152720e.findViewById(R.id.odf);
    }

    @Override // com.tencent.mm.plugin.websearch.widget.WebSearchVideoPlayerSeekBar, com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar
    public void o() {
        ma6 ma6Var;
        super.o();
        b0 b0Var = this.f433271l1;
        if (b0Var == null || (ma6Var = this.f433275y0) == null) {
            return;
        }
        int i16 = this.f152728p;
        int videoTotalTime = getVideoTotalTime();
        z zVar = ((n) b0Var).f433317a;
        int width = videoTotalTime > 0 ? (zVar.f421666y.getWidth() * i16) / videoTotalTime : 0;
        j94.d dVar = zVar.getFSVideoUIComponent().q4().f421618f;
        if (dVar != null && dVar.f278703d < zVar.getFSVideoUIComponent().B2().c()) {
            dVar.f278703d = zVar.getFSVideoUIComponent().B2().c();
        }
        x94.b bVar = zVar.A;
        if (bVar.B2().d()) {
            int iC = bVar.B2().c() / 1000;
            if (((o94.p) bv4.n0.c(o94.p.class)).f317442f.containsKey(ma6Var.f404806h)) {
                ((o94.p) bv4.n0.c(o94.p.class)).f317442f.put(ma6Var.f404806h, Integer.valueOf(iC));
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.f421665x.getLayoutParams();
        layoutParams.width = width;
        zVar.f421665x.setLayoutParams(layoutParams);
        zVar.f421665x.requestLayout();
        if (!(zVar.G.getVisibility() == 0)) {
            zVar.G.z();
        }
        if ((ma6Var.L & 256) <= 0) {
            bVar.C5(ma6Var, zVar, i16, videoTotalTime);
        }
        bVar.O0(ma6Var, zVar, i16, videoTotalTime);
    }

    public void setOnUpdateProgressLenListener(b0 b0Var) {
        this.f433271l1 = b0Var;
    }

    public void setOnlyFS(boolean z16) {
        this.f433273p1 = z16;
    }

    public void setShareBtnClickListener(View.OnClickListener onClickListener) {
        this.E.setOnClickListener(onClickListener);
    }

    public void setSourceItemClickListener(View.OnClickListener onClickListener) {
        TextView textView = this.V;
        if (textView != null) {
            textView.setOnClickListener(onClickListener);
        }
        ImageView imageView = this.U;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
        View view = this.W;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setTagBtnClickListener(View.OnClickListener onClickListener) {
        this.N.setOnClickListener(onClickListener);
        this.P.setOnClickListener(onClickListener);
    }

    public void setTitleClickListener(View.OnClickListener onClickListener) {
        this.f433272p0.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        b0 b0Var;
        super.setVisibility(i16);
        if (i16 != 8 && i16 != 4) {
            if (i16 != 0 || (b0Var = this.f433271l1) == null) {
                return;
            }
            ((n) b0Var).f433317a.f421664w.setVisibility(8);
            return;
        }
        b0 b0Var2 = this.f433271l1;
        if (b0Var2 != null) {
            z zVar = ((n) b0Var2).f433317a;
            if (zVar.getFSVideoUIComponent().B2().f421715e && (zVar.getFSVideoUIComponent().B2().d() || zVar.getFSVideoUIComponent().B2().f421716f)) {
                zVar.f421664w.setVisibility(0);
            } else {
                zVar.f421664w.setVisibility(8);
            }
        }
    }

    public void setWowBtnClickListener(View.OnClickListener onClickListener) {
        View view = this.F;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "setWowBtnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoControlBar", "setWowBtnClickListener", "(Landroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.F.setOnClickListener(onClickListener);
    }

    @Override // x94.h
    public void z() {
        setVisibility(8);
    }
}
