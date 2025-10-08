package y94;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.fs.TopStoryFSVideoUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryFSVideoUI f433335d;

    public v0(TopStoryFSVideoUI topStoryFSVideoUI) {
        this.f433335d = topStoryFSVideoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TopStoryFSVideoUI.U;
        TopStoryFSVideoUI topStoryFSVideoUI = this.f433335d;
        topStoryFSVideoUI.getClass();
        i1 i1Var = new i1((Context) topStoryFSVideoUI.getContext(), 1, false);
        i1Var.f198461i = new w0(topStoryFSVideoUI);
        i1Var.f198469q = new e0(topStoryFSVideoUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
