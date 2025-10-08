package zf3;

import android.view.View;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final d f444606d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.findViewById(R.id.nxq).getVisibility() == 0);
    }
}
