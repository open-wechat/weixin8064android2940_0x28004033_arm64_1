package zk4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f445930d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        o.g(it, "it");
        Object parent = it.getParent().getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        return ((TextView) ((View) parent).findViewById(R.id.cx5)).getText().toString();
    }
}
