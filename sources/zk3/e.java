package zk3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecord$HisRcvrParcel;

/* loaded from: classes10.dex */
public class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NetSceneMobileRemitGetRecord$HisRcvrParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetSceneMobileRemitGetRecord$HisRcvrParcel[i16];
    }
}
