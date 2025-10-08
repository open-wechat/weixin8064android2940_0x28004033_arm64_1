package z6;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import coil.target.ImageViewTarget;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class h {
    public static final q6.g a(v6.j jVar, Object data) {
        o.g(jVar, "<this>");
        o.g(data, "data");
        oh5.l lVar = jVar.f379187h;
        if (lVar == null) {
            return null;
        }
        q6.g gVar = (q6.g) lVar.f319907d;
        if (((Class) lVar.f319908e).isAssignableFrom(data.getClass())) {
            return gVar;
        }
        throw new IllegalStateException((((Object) gVar.getClass().getName()) + " cannot handle data with type " + ((Object) data.getClass().getName()) + '.').toString());
    }

    public static final boolean b(v6.j jVar) {
        o.g(jVar, "<this>");
        int iOrdinal = jVar.f379197r.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal == 1) {
            return true;
        }
        if (iOrdinal != 2) {
            throw new oh5.j();
        }
        x6.b bVar = jVar.f379182c;
        boolean z16 = bVar instanceof x6.c;
        w6.h hVar = jVar.f379193n;
        if (z16 && (((ImageViewTarget) ((x6.c) bVar)).f25616d instanceof ImageView) && (hVar instanceof w6.l) && ((w6.f) ((w6.l) hVar)).f389097c == ((ImageViewTarget) ((x6.c) bVar)).f25616d) {
            return true;
        }
        return jVar.G.f379137b == null && (hVar instanceof w6.a);
    }

    public static final Drawable c(v6.j jVar, Drawable drawable, Integer num, Drawable drawable2) {
        o.g(jVar, "<this>");
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return c.a(jVar.f379180a, num.intValue());
    }
}
