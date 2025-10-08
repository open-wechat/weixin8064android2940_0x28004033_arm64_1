package yq0;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;

/* loaded from: classes6.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BeautyView f438499d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(BeautyView beautyView) {
        super(0);
        this.f438499d = beautyView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f438499d.findViewById(R.id.rdj);
    }
}
