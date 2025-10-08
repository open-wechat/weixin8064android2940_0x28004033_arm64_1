package zo;

import android.content.Context;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f446456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(String str) {
        super(0);
        this.f446456d = str;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextB = w1.f97146a.b();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(contextB);
        b4Var.f198353c = this.f446456d;
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
