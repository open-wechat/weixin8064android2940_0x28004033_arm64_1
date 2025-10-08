package yr1;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.datareport.sample.ViewLayoutSampleUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a0 extends GestureDetector.SimpleOnGestureListener {
    public a0(ViewLayoutSampleUI viewLayoutSampleUI) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        m2.e("ViewLayoutSampleUI", "[onContextClick]", null);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        m2.e("ViewLayoutSampleUI", "[onDoubleTap]", null);
        ie0.a.i(false, this, "com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        m2.e("ViewLayoutSampleUI", "[onLongPress]", null);
        ie0.a.h(this, "com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        m2.e("ViewLayoutSampleUI", "[onSingleTapUp]", null);
        ie0.a.i(false, this, "com/tencent/mm/plugin/datareport/sample/ViewLayoutSampleUI$2", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
