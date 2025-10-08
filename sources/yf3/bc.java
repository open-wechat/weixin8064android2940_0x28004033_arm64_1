package yf3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;
import di5.a;

/* loaded from: classes.dex */
public final class bc extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f435428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(SayHiPictureUI sayHiPictureUI) {
        super(0);
        this.f435428d = sayHiPictureUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f435428d.findViewById(R.id.tun);
    }
}
