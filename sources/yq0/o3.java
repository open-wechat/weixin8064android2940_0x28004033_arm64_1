package yq0;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.SeekBarWithValueView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeekBarWithValueView f438592d;

    public o3(SeekBarWithValueView seekBarWithValueView) {
        this.f438592d = seekBarWithValueView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        view.performClick();
        Rect rect = new Rect();
        SeekBarWithValueView seekBarWithValueView = this.f438592d;
        seekBarWithValueView.getBar().getHitRect(rect);
        float fHeight = rect.top + (rect.height() / 2.0f);
        float x16 = motionEvent.getX() - rect.left;
        boolean zOnTouchEvent = seekBarWithValueView.getBar().onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x16 < 0.0f ? 0.0f : x16 > ((float) rect.width()) ? rect.width() : x16, fHeight, motionEvent.getMetaState()));
        ie0.a.i(zOnTouchEvent, this, "com/tencent/mm/mj_publisher/finder/shoot_composing/beautify/SeekBarWithValueView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouchEvent;
    }
}
