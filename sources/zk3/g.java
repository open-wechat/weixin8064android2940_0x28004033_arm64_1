package zk3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecvInfo$DelayOptionParcel;

/* loaded from: classes10.dex */
public class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NetSceneMobileRemitGetRecvInfo$DelayOptionParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetSceneMobileRemitGetRecvInfo$DelayOptionParcel[i16];
    }
}
