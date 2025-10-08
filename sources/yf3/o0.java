package yf3;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f435784d = new o0();

    public o0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMSwitchBtn mMSwitchBtn;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ViewGroup viewGroup = it instanceof ViewGroup ? (ViewGroup) it : null;
        return Boolean.valueOf((viewGroup == null || (mMSwitchBtn = (MMSwitchBtn) viewGroup.findViewById(R.id.btf)) == null) ? false : mMSwitchBtn.f197967x);
    }
}
