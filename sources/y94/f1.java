package y94;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ma6;

/* loaded from: classes14.dex */
public class f1 extends z {
    public View W;

    /* renamed from: l1, reason: collision with root package name */
    public ImageView f433288l1;

    /* renamed from: p0, reason: collision with root package name */
    public View f433289p0;

    /* renamed from: p1, reason: collision with root package name */
    public TextView f433290p1;

    /* renamed from: q1, reason: collision with root package name */
    public View f433291q1;

    /* renamed from: r1, reason: collision with root package name */
    public ImageView f433292r1;

    /* renamed from: s1, reason: collision with root package name */
    public TextView f433293s1;

    /* renamed from: t1, reason: collision with root package name */
    public View f433294t1;

    /* renamed from: x0, reason: collision with root package name */
    public View f433295x0;

    /* renamed from: y0, reason: collision with root package name */
    public View f433296y0;

    @Override // y94.z, x94.g
    public k1 b(ma6 ma6Var) {
        float fB = is4.a.B(a3.f181960a);
        float fK = is4.a.k(a3.f181960a) - is4.a.b(a3.f181960a, 64);
        float f16 = fB / fK;
        float f17 = ma6Var.f404807i / ma6Var.f404808m;
        m2.j("MicroMsg.TopStory.TopStoryVerticalFSVideoContainer", "getScaleType playAreaRatio %.2f videoRatio %.2f playAreaWidth %.2f playAreaHeight %.2f", Float.valueOf(f16), Float.valueOf(f17), Float.valueOf(fB), Float.valueOf(fK));
        return f16 <= f17 ? k1.CONTAIN : k1.COVER;
    }

    @Override // y94.z, x94.g
    public void d() {
        super.d();
        this.W = findViewById(R.id.msx);
        this.f433289p0 = findViewById(R.id.jrb);
        this.f433295x0 = findViewById(R.id.jqz);
        this.f433296y0 = findViewById(R.id.poj);
        this.f433288l1 = (ImageView) findViewById(R.id.poi);
        this.f433290p1 = (TextView) findViewById(R.id.poh);
        this.f433291q1 = findViewById(R.id.ne9);
        this.f433292r1 = (ImageView) findViewById(R.id.ne8);
        this.f433293s1 = (TextView) findViewById(R.id.nec);
        this.f433294t1 = findViewById(R.id.ne7);
        this.f433289p0.setOnClickListener(this.I);
        this.f433296y0.setOnClickListener(this.K);
        this.f433291q1.setOnClickListener(this.M);
        this.W.setOnClickListener(this.f433340J);
    }

    @Override // y94.z, x94.g
    public int getLayoutId() {
        return R.layout.d1m;
    }

    @Override // y94.z, x94.g
    public void r() {
        super.r();
        k1 k1VarB = b(this.E);
        ViewGroup.LayoutParams layoutParams = this.f421651g.getLayoutParams();
        if (k1VarB == k1.CONTAIN) {
            int iB = is4.a.B(a3.f181960a);
            layoutParams.width = iB;
            ma6 ma6Var = this.E;
            layoutParams.height = (int) (iB / (ma6Var.f404807i / ma6Var.f404808m));
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        this.f421651g.setLayoutParams(layoutParams);
        View view = this.f433294t1;
        if (view != null && this.f433293s1 != null && this.f433292r1 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f433293s1.setVisibility(8);
            this.f433292r1.setVisibility(8);
            if (!x8.K0(this.E.f404816t)) {
                this.f433293s1.setText(this.E.f404816t);
                this.f433293s1.setVisibility(0);
                if (x94.z0.f(this.E)) {
                    View view2 = this.f433294t1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (x8.K0(this.E.C)) {
                    this.f433292r1.setImageResource(R.drawable.bhm);
                } else {
                    vu0.a.b().h(this.E.C, this.f433292r1, o94.u.f317452a);
                }
                this.f433292r1.setVisibility(0);
            }
        }
        if (this.A.G4()) {
            View view3 = this.f433295x0;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f433289p0;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = this.f433295x0;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f433289p0;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        u();
    }

    @Override // y94.z
    public void t() {
        this.H = new x94.h0(getContext(), this, new e1(this));
    }

    @Override // y94.z
    public void u() {
        if ((this.E.L & 128) <= 0) {
            View view = this.f433296y0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateWowUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateWowUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f433296y0;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateWowUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryVerticalFSVideoContainer", "updateWowUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.E.R) {
            this.f433288l1.setImageResource(R.raw.top_story_wow_selected);
            this.f433290p1.setTextColor(getResources().getColor(R.color.a9b));
        } else {
            this.f433288l1.setImageResource(R.raw.top_story_wow_unselected);
            this.f433290p1.setTextColor(getResources().getColor(R.color.f36366ab0));
        }
        this.f433290p1.setText(o94.u.p(this.E.X));
    }
}
