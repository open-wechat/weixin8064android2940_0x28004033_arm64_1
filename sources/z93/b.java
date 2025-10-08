package z93;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.music.cache.ipc.IPCAudioParamResponse;

/* loaded from: classes6.dex */
public class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IPCAudioParamResponse(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCAudioParamResponse[i16];
    }
}
