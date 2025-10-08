package yv2;

import android.view.View;
import com.tencent.mm.plugin.game.model.GameTabData;
import com.tencent.mm.plugin.game.ui.tab.GameTabWidget;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameTabWidget f440027d;

    public m(GameTabWidget gameTabWidget) {
        this.f440027d = gameTabWidget;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/tab/GameTabWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            GameTabWidget.c(this.f440027d.f133319d, (GameTabData.TabItem) view.getTag(), false, false, false);
        } catch (Exception e16) {
            m2.e("MicroMsg.GameTabWidget", "selectTab err:%s", e16.getMessage());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/tab/GameTabWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
