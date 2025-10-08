package yf3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f435737d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(q0 q0Var) {
        super(1);
        this.f435737d = q0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.icons_outlined_more))) {
            return "";
        }
        String string = this.f435737d.getContext().getResources().getString(R.string.h2f);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
