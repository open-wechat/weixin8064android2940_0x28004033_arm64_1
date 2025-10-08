package yv2;

import android.view.View;
import com.tencent.mm.plugin.game.ui.tab.RichGameTabWidget$OpenUrlData;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f440028d;

    public n(u uVar) {
        this.f440028d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/tab/RichGameTabWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new RichGameTabWidget$OpenUrlData(this.f440028d.f440040h.f132716h.f386504h), r.class, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/tab/RichGameTabWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
