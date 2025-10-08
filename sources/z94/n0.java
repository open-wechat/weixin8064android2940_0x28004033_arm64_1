package z94;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.topstory.ui.video.list.TopStoryListVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class n0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryListVideoUI f442944d;

    public n0(TopStoryListVideoUI topStoryListVideoUI) {
        this.f442944d = topStoryListVideoUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        TopStoryListVideoUI topStoryListVideoUI = this.f442944d;
        if (topStoryListVideoUI.f165193v1.getVisibility() == 0) {
            if (TopStoryListVideoUI.b7(topStoryListVideoUI, topStoryListVideoUI.f165198y1, motionEvent.getX(), motionEvent.getY())) {
                m2.j("MicroMsg.TopStory.TopStoryListVideoUI", "touch in mContentViewNotFull", null);
                ie0.a.i(false, this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
            View view2 = topStoryListVideoUI.f165193v1;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$4", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$4", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/topstory/ui/video/list/TopStoryListVideoUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
