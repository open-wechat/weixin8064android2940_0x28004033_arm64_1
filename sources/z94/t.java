package z94;

import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.ui.widget.dialog.t1;
import j11.w0;
import java.util.ArrayList;
import java.util.Collections;
import wq4.da6;
import wq4.ea6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class t implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f442955a;

    public t(u uVar) {
        this.f442955a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        ea6 ea6Var;
        if (z16) {
            u uVar = this.f442955a;
            z zVar = uVar.f442956d;
            int i16 = z.T;
            ma6 ma6Var = zVar.E;
            if (ma6Var == null || (ea6Var = ma6Var.Y) == null || ea6Var.f398080n == null) {
                return;
            }
            h94.d0.i(zVar.A.v0(), uVar.f442956d.E, 2);
            w0 w0Var = new w0();
            da6 da6Var = uVar.f442956d.E.Y.f398080n;
            w0Var.f275952b = da6Var.f397258i;
            w0Var.f275960f = da6Var.f397255f;
            w0Var.f275967k = a51.e.CTRL_INDEX;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(uVar.f442956d.getContext(), w0Var);
            View view = uVar.f442956d.M;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$7$1", "onDialogClick", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoContainer$7$1", "onDialogClick", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
