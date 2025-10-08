package y94;

import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.ArrayList;
import java.util.Collections;
import wq4.da6;

/* loaded from: classes14.dex */
public class h implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f433301a;

    public h(i iVar) {
        this.f433301a = iVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            i iVar = this.f433301a;
            z zVar = iVar.f433305d;
            int i16 = z.V;
            h94.d0.i(zVar.A.v0(), iVar.f433305d.E, 2);
            j11.w0 w0Var = new j11.w0();
            da6 da6Var = iVar.f433305d.E.Y.f398080n;
            w0Var.f275952b = da6Var.f397258i;
            w0Var.f275960f = da6Var.f397255f;
            w0Var.f275967k = a51.e.CTRL_INDEX;
            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(iVar.f433305d.getContext(), w0Var);
            View view = iVar.f433305d.P;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$11$1", "onDialogClick", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$11$1", "onDialogClick", "(ZLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
