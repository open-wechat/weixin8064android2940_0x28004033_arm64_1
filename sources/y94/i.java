package y94;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f433305d;

    public i(z zVar) {
        this.f433305d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r1 r1Var = new r1(a3.f181960a);
        z zVar = this.f433305d;
        r1Var.g(zVar.getContext().getString(R.string.k0e, zVar.E.Y.f398080n.f397257h));
        r1Var.a(true);
        r1Var.m(R.string.i4);
        r1Var.b(new h(this));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoContainer$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
