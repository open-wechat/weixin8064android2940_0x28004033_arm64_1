package zx;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.ecs.jsapi.SelectContactEcsActionHandler$IPCUserTicket;

/* loaded from: classes.dex */
public final class g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new SelectContactEcsActionHandler$IPCUserTicket(parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SelectContactEcsActionHandler$IPCUserTicket[i16];
    }
}
