package zq0;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CropView f446951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(CropView cropView) {
        super(0);
        this.f446951d = cropView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f446951d.findViewById(R.id.grq);
    }
}
