package z6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class c {
    public static final Drawable a(Context context, int i16) {
        o.g(context, "<this>");
        Drawable drawableA = h0.a.a(context, i16);
        if (drawableA != null) {
            return drawableA;
        }
        throw new IllegalStateException(o.m("Invalid resource ID: ", Integer.valueOf(i16)).toString());
    }
}
