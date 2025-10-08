package yx4;

import android.util.Pair;
import java.util.ArrayList;
import oh5.f0;

/* loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f440318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f440319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(di5.l lVar, ArrayList arrayList) {
        super(1);
        this.f440318d = lVar;
        this.f440319e = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object first = ((Pair) this.f440319e.get(((Number) obj).intValue())).first;
        kotlin.jvm.internal.o.f(first, "first");
        this.f440318d.invoke(first);
        return f0.f319900a;
    }
}
