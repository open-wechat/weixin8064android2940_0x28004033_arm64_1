package ya3;

import com.tencent.mm.R;
import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.c0;
import ph5.g0;
import ph5.n0;

/* loaded from: classes4.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f433464d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList it = (ArrayList) obj;
        o.g(it, "it");
        g0.s(it);
        if (it.size() == 1) {
            c cVar = (c) n0.X(it);
            if (cVar != null) {
                cVar.f433462n = R.drawable.ard;
            }
        } else if (it.size() > 1) {
            int i16 = 0;
            for (Object obj2 : it) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                c cVar2 = (c) obj2;
                if (i16 == 0) {
                    cVar2.f433462n = R.drawable.arb;
                } else if (i16 == it.size() - 1) {
                    cVar2.f433462n = R.drawable.ara;
                } else {
                    cVar2.f433462n = R.drawable.arc;
                }
                i16 = i17;
            }
        }
        return f0.f319900a;
    }
}
