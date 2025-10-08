package yx4;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f440282d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar) {
        super(1);
        this.f440282d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        Iterator it5 = it.iterator();
        while (it5.hasNext()) {
            sb6.append((String) ((Pair) it5.next()).first);
            sb6.append("#");
        }
        m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "report sugText: " + ((Object) sb6), null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f440282d.c(string);
        return f0.f319900a;
    }
}
