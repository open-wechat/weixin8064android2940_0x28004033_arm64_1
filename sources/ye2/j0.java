package ye2;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.autogen.events.FinderLongVideoShowLastExitFeedHintEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import n53.g1;
import urgen.ur_54A4.UR_6075;

/* loaded from: classes2.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLongVideoShowLastExitFeedHintEvent f435154e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f435155f;

    public j0(p0 p0Var, FinderLongVideoShowLastExitFeedHintEvent finderLongVideoShowLastExitFeedHintEvent, FinderObject finderObject) {
        this.f435153d = p0Var;
        this.f435154e = finderLongVideoShowLastExitFeedHintEvent;
        this.f435155f = finderObject;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoPresenter$showLastExitFeedHintEventListener$1$callback$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p0 p0Var = this.f435153d;
        String str = p0Var.f435182c;
        StringBuilder sb6 = new StringBuilder("click last exit feed, id:");
        FinderLongVideoShowLastExitFeedHintEvent finderLongVideoShowLastExitFeedHintEvent = this.f435154e;
        sb6.append(finderLongVideoShowLastExitFeedHintEvent.f51648g.f213022a);
        sb6.append(", feed:");
        FinderObjectDesc objectDesc = this.f435155f.getObjectDesc();
        sb6.append(objectDesc != null ? objectDesc.getDescription() : null);
        m2.j(str, sb6.toString(), null);
        p0 p0Var2 = this.f435153d;
        Activity activity = p0Var2.f435180a;
        o30 o30Var = FinderItem.Companion;
        FinderObject finderObject = finderLongVideoShowLastExitFeedHintEvent.f51648g.f213023b;
        kotlin.jvm.internal.o.f(finderObject, "finderObject");
        FinderItem finderItemA = o30Var.a(finderObject, 0);
        int i16 = g1.f308956d;
        p0Var2.n(4, activity, null, finderItemA, 0, UR_6075.UR_BC6E(), p0Var.h());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/contract/MegaVideoPresenter$showLastExitFeedHintEventListener$1$callback$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
