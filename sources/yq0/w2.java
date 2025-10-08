package yq0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.LegacyBeautyPartDescWrapper;

/* loaded from: classes6.dex */
public final class w2 implements Parcelable.Creator {
    public w2(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new LegacyBeautyPartDescWrapper(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LegacyBeautyPartDescWrapper[i16];
    }
}
