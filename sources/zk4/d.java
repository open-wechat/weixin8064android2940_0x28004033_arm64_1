package zk4;

import android.view.View;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f445928d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object tag = it.getTag();
        return Boolean.valueOf(!((tag instanceof Boolean ? (Boolean) tag : null) != null ? r2.booleanValue() : true));
    }
}
