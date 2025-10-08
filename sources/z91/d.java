package z91;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;

/* loaded from: classes12.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RecordParam(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RecordParam[0];
    }
}
