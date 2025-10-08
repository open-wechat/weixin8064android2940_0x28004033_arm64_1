package zx4;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class x0 {

    /* renamed from: a */
    public static final x0 f448147a = new x0();

    /* renamed from: b */
    public static final HashMap f448148b = new HashMap();

    /* renamed from: c */
    public static final HashMap f448149c = new HashMap();

    /* renamed from: d */
    public static final HashMap f448150d = new HashMap();

    public static final void c() {
        HashMap map = f448150d;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ValueAnimator valueAnimator = (ValueAnimator) ((Map.Entry) it.next()).getValue();
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
        }
        map.clear();
        f448148b.clear();
        f448149c.clear();
    }

    public final void a(View view, boolean z16) throws Resources.NotFoundException {
        Boolean bool = (Boolean) f448149c.get(Integer.valueOf(view.hashCode()));
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            f448148b.put(Integer.valueOf(view.hashCode()), Integer.valueOf(z16 ? 1 : 0));
        } else {
            b(view, z16);
        }
    }

    public final void b(View view, boolean z16) throws Resources.NotFoundException {
        f448149c.put(Integer.valueOf(view.hashCode()), Boolean.TRUE);
        float f16 = z16 ? 0.0f : 1.0f;
        float f17 = z16 ? 1.0f : 0.0f;
        HashMap map = f448150d;
        ValueAnimator valueAnimator = (ValueAnimator) map.get(Integer.valueOf(view.hashCode()));
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
            map.put(Integer.valueOf(view.hashCode()), valueAnimator);
        }
        view.getResources().getResourceEntryName(view.getId());
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.setFloatValues(f16, f17);
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(150L);
        valueAnimator.addUpdateListener(new v0(view));
        valueAnimator.addListener(new w0(view, z16));
        valueAnimator.start();
    }
}
