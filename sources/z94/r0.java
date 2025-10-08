package z94;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class r0 implements View.OnTouchListener {
    public r0(TopStoryListVideoUI topStoryListVideoUI) {
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ie0.a.i(true, this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
