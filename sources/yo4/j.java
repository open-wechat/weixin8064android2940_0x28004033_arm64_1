package yo4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.location.Location;

/* loaded from: classes.dex */
public class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new Location(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new Location[i16];
    }
}
