package yo4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelgeo.Addr;
import com.tencent.mm.pluginsdk.location.LocationIntent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        LocationIntent locationIntent = new LocationIntent();
        locationIntent.f178522d = parcel.readDouble();
        locationIntent.f178523e = parcel.readDouble();
        locationIntent.f178524f = parcel.readInt();
        locationIntent.f178525g = parcel.readString();
        String string = parcel.readString();
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        locationIntent.f178526h = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            string2 = "";
        }
        locationIntent.f178527i = string2;
        String string3 = parcel.readString();
        if (string3 == null) {
            string3 = "";
        }
        locationIntent.f178528m = string3;
        locationIntent.f178529n = parcel.readInt();
        locationIntent.f178530o = (Addr) parcel.readParcelable(Addr.class.getClassLoader());
        String string4 = parcel.readString();
        if (string4 == null) {
            string4 = "";
        }
        locationIntent.f178531p = string4;
        locationIntent.f178532q = parcel.readInt() == 1;
        locationIntent.f178533r = parcel.readString();
        locationIntent.f178534s = parcel.readString();
        locationIntent.f178535t = parcel.readString();
        locationIntent.f178536u = parcel.readFloat();
        locationIntent.f178537v = parcel.readString();
        String string5 = parcel.readString();
        if (string5 == null) {
            string5 = "";
        }
        locationIntent.f178538w = string5;
        String string6 = parcel.readString();
        locationIntent.f178539x = string6 != null ? string6 : "";
        return locationIntent;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocationIntent[i16];
    }
}
