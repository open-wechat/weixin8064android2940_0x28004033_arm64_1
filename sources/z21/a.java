package z21;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new StartActivityFromAppBrandEvent((Intent) parcel.readParcelable(StartActivityFromAppBrandEvent.class.getClassLoader()), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new StartActivityFromAppBrandEvent[i16];
    }
}
