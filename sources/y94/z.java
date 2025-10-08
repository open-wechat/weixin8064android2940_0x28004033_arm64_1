package y94;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.h1;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import mh4.l2;
import wq4.da6;
import wq4.ea6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class z extends x94.g {
    public static final /* synthetic */ int V = 0;
    public c0 G;
    public x94.h0 H;
    public View.OnClickListener I;

    /* renamed from: J */
    public View.OnClickListener f433340J;
    public View.OnClickListener K;
    public View.OnClickListener L;
    public View.OnClickListener M;
    public boolean N;
    public View P;
    public TextView Q;
    public TextView R;
    public ImageView S;
    public ImageView T;
    public final h1 U;

    public z(Context context, x94.b bVar, x94.a aVar) {
        super(context, bVar, aVar);
        this.U = new l(this);
        if (this.A.j6()) {
            this.f421651g.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }

    @Override // x94.g
    public void a() {
        if (this instanceof f1) {
            return;
        }
        View view = this.P;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "closePointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "closePointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        boolean z16 = this instanceof f1;
        if (!z16) {
            this.P = findViewById(R.id.kz7);
            this.Q = (TextView) findViewById(R.id.kz8);
            this.R = (TextView) findViewById(R.id.kz5);
            this.S = (ImageView) findViewById(R.id.kz6);
            this.T = (ImageView) findViewById(R.id.kz4);
        }
        this.I = new q(this);
        this.f433340J = new r(this);
        this.K = new s(this);
        this.L = new t(this);
        this.M = new u(this);
        this.f421656o.setOnClickListener(new v(this));
        this.f421654m.setOnClickListener(new w(this));
        this.f421655n.setOnClickListener(new x(this));
        this.f421660s.setOnClickListener(new g(this));
        if (!z16) {
            this.P.setOnClickListener(new i(this));
            this.T.setOnClickListener(new j(this));
        }
        t();
        if (getFSVideoUIComponent().j6()) {
            this.G = new g1(getContext());
        } else {
            this.G = new c0(getContext());
            if (oj.u(getContext(), false)) {
                this.G.I.setPadding(is4.a.b(getContext(), 24), 0, is4.a.b(getContext(), 24), 0);
            }
        }
        this.G.setOnlyFS(z16);
        this.G.z();
        this.G.setShareBtnClickListener(this.f433340J);
        this.G.setWowBtnClickListener(this.K);
        this.G.setTagBtnClickListener(this.L);
        this.G.setSourceItemClickListener(this.M);
        if (1 >= m2.g()) {
            this.G.setTitleClickListener(new m(this));
        }
        this.G.setOnUpdateProgressLenListener(new n(this));
        this.G.setIplaySeekCallback(new o(this));
        this.G.setOnPlayButtonClickListener(new p(this));
    }

    @Override // x94.g
    public boolean e() {
        View view = this.P;
        return view != null && view.getVisibility() == 0;
    }

    @Override // x94.g
    public void g() {
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f421659r;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollPlayContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421651g.setVisibility(0);
        this.f421649e.setVisibility(8);
        this.f421648d.setVisibility(8);
        this.f421664w.setVisibility(8);
    }

    public a getFSItemUIComponent() {
        return (a) this.f421667z;
    }

    public x94.b getFSVideoUIComponent() {
        return this.A;
    }

    @Override // x94.g
    public int getLayoutId() {
        return R.layout.d1o;
    }

    public String getSessionId() {
        return this.D;
    }

    public ma6 getVideoInfo() {
        return this.E;
    }

    @Override // x94.g
    public h1 getVideoViewCallback() {
        return this.U;
    }

    @Override // x94.g
    public void h() {
        View view = this.f421660s;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!(getFSVideoUIComponent().u1().f421708c == 2) || l2.k()) {
            View view2 = this.f421659r;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f421659r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f421651g.setVisibility(0);
        this.f421649e.setVisibility(8);
        this.f421648d.setVisibility(8);
        this.f421664w.setVisibility(8);
        View view4 = this.f421662u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f421661t;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "setListScrollStopContainerStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f421654m.setVisibility(0);
        this.f421655n.setVisibility(8);
        this.f421658q.setVisibility(8);
    }

    @Override // x94.g
    public void k() {
        super.k();
    }

    @Override // x94.g
    public void n() {
        c0 c0Var = this.G;
        if (c0Var != null) {
            c0Var.A();
        }
    }

    @Override // x94.g
    public void o() {
        da6 da6Var;
        if (this instanceof f1) {
            return;
        }
        ea6 ea6Var = this.E.Y;
        if (ea6Var == null || (da6Var = ea6Var.f398080n) == null) {
            View view = this.P;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.Q.setText(da6Var.f397253d);
        this.R.setText(this.E.Y.f398080n.f397254e);
        vu0.a.b().h(this.E.Y.f398080n.f397259m, this.S, x94.g.F);
        View view2 = this.P;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer", "showPointVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h94.d0.i(this.A.v0(), this.E, 1);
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
    public void q() {
        e4 e4Var = this.G.f433274x0;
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
            this.G.D(this.E);
        }
        if (getFSItemUIComponent() != null && ((d0) getFSItemUIComponent()).getAdapterPosition() != getFSVideoUIComponent().S2()) {
            if (getFSVideoUIComponent().u1().b()) {
                l();
            } else {
                m(getNoNetTip(), getContext().getString(R.string.k80));
            }
        }
        TextView textView = this.f421653i;
        if (textView != null) {
            textView.setText(this.E.f404802d);
            oj.o0(this.f421653i.getPaint(), 0.8f);
        }
    }

    public void t() {
        this.H = new x94.h0(getContext(), this, new y(this));
    }

    public void u() {
        this.G.E(this.E);
    }

    @Override // x94.g
    public c0 getControlBar() {
        return this.G;
    }
}
