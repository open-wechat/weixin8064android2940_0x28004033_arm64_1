package zl4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class o implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f446224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f446225e;

    public o(int i16, int i17) {
        this.f446224d = i16;
        this.f446225e = i17;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$bindItem$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = this.f446224d + 1;
        ul4.u uVarH = ul4.u.h();
        int i17 = this.f446225e;
        uVarH.y(i17, i16, i17, i16);
        ul4.u.h().w();
        ie0.a.i(true, this, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder$bindItem$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
