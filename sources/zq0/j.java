package zq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropDrawView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.crop.CropView;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CropView f446950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(CropView cropView) {
        super(0);
        this.f446950d = cropView;
    }

    @Override // di5.a
    public Object invoke() {
        return (CropDrawView) this.f446950d.findViewById(R.id.grp);
    }
}
