package zj0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.maas_api.MovieComposingOption;

/* loaded from: classes.dex */
public final class v0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new MovieComposingOption(parcel.readInt() != 0, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MovieComposingOption[i16];
    }
}
