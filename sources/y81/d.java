package y81;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.keylogger.base.IKeyStepAnalyser$StepLogInfo;

/* loaded from: classes8.dex */
public class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new IKeyStepAnalyser$StepLogInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IKeyStepAnalyser$StepLogInfo[i16];
    }
}
