package z9;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.StateSet;
import x3.b;

/* loaded from: classes12.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f442857a = {R.attr.state_pressed};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f442858b = {R.attr.state_selected, R.attr.state_pressed};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f442859c = {R.attr.state_selected};

    public static ColorStateList a(ColorStateList colorStateList) {
        return new ColorStateList(new int[][]{f442859c, StateSet.NOTHING}, new int[]{b(colorStateList, f442858b), b(colorStateList, f442857a)});
    }

    public static int b(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return b.i(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }
}
