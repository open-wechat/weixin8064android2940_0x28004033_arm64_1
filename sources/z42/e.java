package z42;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.lite.s;
import y42.l0;
import y42.o;

/* loaded from: classes2.dex */
public final class e extends o {
    @Override // y42.o
    public void v(s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        Context context = holder.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        s sVar = new s();
        sVar.f135536d = new g(activity);
        infoEx.R = sVar;
        super.v(holder, jumpView, infoEx);
    }
}
