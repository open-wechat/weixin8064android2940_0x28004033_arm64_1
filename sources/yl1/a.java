package yl1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new MMCarLicensePlateInfo(parcel.createStringArrayList(), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MMCarLicensePlateInfo[i16];
    }
}
