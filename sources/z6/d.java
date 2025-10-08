package z6;

import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import coil.target.ImageViewTarget;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import pl5.h0;
import pl5.i0;
import t6.b0;
import t6.c0;
import wk5.n0;

/* loaded from: classes12.dex */
public abstract class d {

    /* renamed from: a */
    public static final i0 f442014a = new i0(new h0());

    public static final String a(MimeTypeMap mimeTypeMap, String str) {
        o.g(mimeTypeMap, "<this>");
        if (str == null || n0.K(str)) {
            return null;
        }
        String strP0 = n0.p0(n0.p0(str, '#', null, 2, null), '?', null, 2, null);
        return mimeTypeMap.getMimeTypeFromExtension(n0.k0(n0.k0(strP0, '/', strP0), '.', ""));
    }

    public static final c0 b(View view) {
        o.g(view, "<this>");
        Object tag = view.getTag(R.id.c11);
        c0 c0Var = tag instanceof c0 ? (c0) tag : null;
        if (c0Var == null) {
            synchronized (view) {
                Object tag2 = view.getTag(R.id.c11);
                c0 c0Var2 = tag2 instanceof c0 ? (c0) tag2 : null;
                if (c0Var2 == null) {
                    c0Var = new c0();
                    view.addOnAttachStateChangeListener(c0Var);
                    view.setTag(R.id.c11, c0Var);
                } else {
                    c0Var = c0Var2;
                }
            }
        }
        return c0Var;
    }

    public static final w6.g c(ImageView imageView) {
        o.g(imageView, "<this>");
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i16 = scaleType == null ? -1 : e.f442016a[scaleType.ordinal()];
        return (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) ? w6.g.FIT : w6.g.FILL;
    }

    public static final void d(b0 b0Var, v6.k kVar) {
        o.g(b0Var, "<this>");
        x6.b bVarC = b0Var.c();
        x6.c cVar = bVarC instanceof x6.c ? (x6.c) bVarC : null;
        ImageView imageView = cVar != null ? ((ImageViewTarget) cVar).f25616d : null;
        if (imageView == null) {
            return;
        }
        b(imageView);
    }
}
