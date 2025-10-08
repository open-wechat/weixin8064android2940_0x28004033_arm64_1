package z94;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import wq4.da6;
import wq4.ea6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class z extends x94.g {
    public static final /* synthetic */ int T = 0;
    public c0 G;
    public x94.h0 H;
    public View.OnClickListener I;

    /* renamed from: J */
    public boolean f442962J;
    public View K;
    public TextView L;
    public View M;
    public TextView N;
    public TextView P;
    public ImageView Q;
    public ImageView R;
    public final h1 S;

    public z(Context context, x94.b bVar, x94.a aVar) {
        super(context, bVar, aVar);
        this.S = new x(this);
    }

    @Override // x94.g
    public void a() {
        View view = this.M;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "closePointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "closePointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // x94.g
    public k1 b(ma6 ma6Var) {
        return k1.CONTAIN;
    }

    @Override // x94.g
    public void c() {
        c0 c0Var = this.G;
        if (c0Var != null) {
            c0Var.z();
        }
    }

    @Override // x94.g
    public void d() {
        super.d();
        this.K = findViewById(R.id.iqc);
        this.L = (TextView) findViewById(R.id.iq3);
        this.M = findViewById(R.id.kz7);
        this.N = (TextView) findViewById(R.id.kz8);
        this.P = (TextView) findViewById(R.id.kz5);
        this.Q = (ImageView) findViewById(R.id.kz6);
        this.R = (ImageView) findViewById(R.id.kz4);
        this.I = new n(this);
        this.f421656o.setOnClickListener(new o(this));
        this.f421654m.setOnClickListener(new p(this));
        this.f421655n.setOnClickListener(new q(this));
        this.f421660s.setOnClickListener(new r(this));
        this.K.setOnClickListener(new s(this));
        View view = this.M;
        if (view != null) {
            view.setOnClickListener(new u(this));
        }
        ImageView imageView = this.R;
        if (imageView != null) {
            imageView.setOnClickListener(new v(this));
        }
        this.H = new x94.h0(getContext(), this, new y(this));
        c0 c0Var = new c0(getContext());
        this.G = c0Var;
        c0Var.z();
        this.G.setFullScreenBtnClickListener(this.I);
        this.G.setOnUpdateProgressLenListener(new k(this));
        this.G.setIplaySeekCallback(new l(this));
        this.G.setOnPlayButtonClickListener(new m(this));
    }

    @Override // x94.g
    public boolean e() {
        return this.M.getVisibility() == 0;
    }

    @Override // x94.g
    public void g() {
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421651g.setVisibility(0);
        this.f421649e.setVisibility(8);
        this.f421648d.setVisibility(8);
        this.f421664w.setVisibility(8);
    }

    @Override // x94.g
    public int getLayoutId() {
        return R.layout.d20;
    }

    public a getListItemUIComponent() {
        return (a) this.f421667z;
    }

    public b getListVideoUIComponent() {
        return (b) this.A;
    }

    public String getSessionId() {
        return this.D;
    }

    public ma6 getVideoInfo() {
        return this.E;
    }

    @Override // x94.g
    public h1 getVideoViewCallback() {
        return this.S;
    }

    @Override // x94.g
    public void h() {
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421651g.setVisibility(0);
        this.f421649e.setVisibility(8);
        this.f421648d.setVisibility(8);
        this.f421664w.setVisibility(8);
        View view2 = this.f421662u;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f421661t;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421654m.setVisibility(0);
        this.f421655n.setVisibility(8);
        this.f421658q.setVisibility(8);
    }

    @Override // x94.g
    public void k() {
        super.k();
    }

    @Override // x94.g
    public void o() {
        da6 da6Var;
        ea6 ea6Var = this.E.Y;
        if (ea6Var == null || (da6Var = ea6Var.f398080n) == null) {
            View view = this.M;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.N.setText(da6Var.f397253d);
        this.P.setText(this.E.Y.f398080n.f397254e);
        vu0.a.b().h(this.E.Y.f398080n.f397259m, this.Q, x94.g.F);
        View view2 = this.M;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h94.d0.i(this.A.v0(), this.E, 1);
        if (getControlBar().getVisibility() == 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
            layoutParams.bottomMargin = is4.a.f(getContext(), R.dimen.df);
            this.M.setLayoutParams(layoutParams);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
            layoutParams2.bottomMargin = is4.a.f(getContext(), R.dimen.dv);
            this.M.setLayoutParams(layoutParams2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        x94.h0 h0Var = this.H;
        if (h0Var == null) {
            return true;
        }
        h0Var.a(motionEvent);
        return true;
    }

    @Override // x94.g
    public boolean p(boolean z16, boolean z17) {
        boolean zP = super.p(z16, z17);
        ((TopStoryBaseVideoUI) getListVideoUIComponent()).K.l(((TopStoryBaseVideoUI) getListVideoUIComponent()).f165154p.f402236x);
        return zP;
    }

    @Override // x94.g
    public void q() {
        e4 e4Var = this.G.F;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // x94.g
    public void r() {
        super.r();
        c0 c0Var = this.G;
        if (c0Var != null) {
            c0Var.setVideoTotalTime(this.E.f404805g);
        }
        if (getListItemUIComponent() != null && ((x94.m) getListItemUIComponent()).u() != ((TopStoryBaseVideoUI) getListVideoUIComponent()).f165154p.f402234v) {
            if (((TopStoryBaseVideoUI) getListVideoUIComponent()).H.b()) {
                l();
            } else {
                m(getNoNetTip(), getContext().getString(R.string.k80));
            }
        }
        if (this.E.V == null) {
            View view = this.K;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.K;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.L;
        long j16 = this.E.V.f404805g;
        textView.setText(j16 <= 0 ? "00:00" : j16 < 60 ? String.format(Locale.getDefault(), "00:%02d", Long.valueOf(j16 % 60)) : j16 < 3600 ? String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf(j16 / 60), Long.valueOf(j16 % 60)) : String.format(Locale.getDefault(), "%02d:%02d:%02d", Long.valueOf(j16 / 3600), Long.valueOf((j16 % 3600) / 60), Long.valueOf(j16 % 60)));
    }

    @Override // x94.g
    public c0 getControlBar() {
        return this.G;
    }
}
