package zx;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserInfo;

/* loaded from: classes.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new SelectContactEcsActionHandler$IPCUserInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SelectContactEcsActionHandler$IPCUserInfo[i16];
    }
}
