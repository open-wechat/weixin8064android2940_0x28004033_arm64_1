package yq0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJBeautyAdjustmentDesc f438557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc) {
        super(1);
        this.f438557d = mJBeautyAdjustmentDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f438557d.setSmileFoldReduction(((Number) obj).floatValue());
        return oh5.f0.f319900a;
    }
}
