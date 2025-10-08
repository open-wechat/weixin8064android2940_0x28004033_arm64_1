package zh1;

import da3.s0;
import java.util.Iterator;
import zb0.b1;
import zb0.v1;
import zb0.y1;
import zr.c5;

/* loaded from: classes5.dex */
public class g implements Iterator {

    /* renamed from: d */
    public int f444799d = 0;

    public g(h hVar, f fVar) {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f444799d < 17;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f444799d;
        this.f444799d = i16 + 1;
        switch (i16) {
            case 0:
                return mw.k.INSTANCE;
            case 1:
                return s0.INSTANCE;
            case 2:
                return r.h.INSTANCE;
            case 3:
                return q03.k.INSTANCE;
            case 4:
                return nl4.h.INSTANCE;
            case 5:
                return y1.INSTANCE;
            case 6:
                return c5.INSTANCE;
            case 7:
                return com.tencent.mm.plugin.webview.ui.tools.floatball.i.INSTANCE;
            case 8:
                return v1.INSTANCE;
            case 9:
                return ua3.l.INSTANCE;
            case 10:
                return ya0.t.INSTANCE;
            case 11:
                return ax2.q.INSTANCE;
            case 12:
                return b1.INSTANCE;
            case 13:
                return us1.d.INSTANCE;
            case 14:
                return l52.z.INSTANCE;
            case 15:
                return o74.t.INSTANCE;
            case 16:
                return wx4.p.INSTANCE;
            default:
                throw new IndexOutOfBoundsException("No more elements, total count: 17");
        }
    }
}
