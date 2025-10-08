package yb4;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ui3.z f433622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ui3.z zVar) {
        super(1);
        this.f433622d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        KeyEvent.Callback callback = (View) obj;
        if (callback instanceof jk3.s) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_DELETE_VIEW_TYPE_INT", ((jk3.s) callback).getType().ordinal());
            this.f433622d.l(ui3.y.f373254w1, bundle);
        }
        return oh5.f0.f319900a;
    }
}
