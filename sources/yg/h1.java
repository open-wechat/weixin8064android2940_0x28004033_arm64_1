package yg;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.matrix.batterycanary.monitor.feature.CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat;

/* loaded from: classes10.dex */
public class h1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CpuStatFeature$UidCpuStateSnapshot$IpcCpuStat$RemoteStat[i16];
    }
}
