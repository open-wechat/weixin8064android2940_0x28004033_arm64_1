package yv2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.game.ui.tab.RichGameTabWidget$OpenUrlData;

/* loaded from: classes6.dex */
public class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new RichGameTabWidget$OpenUrlData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new RichGameTabWidget$OpenUrlData[i16];
    }
}
