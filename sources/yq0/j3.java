package yq0;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;

/* loaded from: classes6.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MakeupView f438546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(MakeupView makeupView) {
        super(0);
        this.f438546d = makeupView;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f438546d.findViewById(R.id.rw_);
    }
}
