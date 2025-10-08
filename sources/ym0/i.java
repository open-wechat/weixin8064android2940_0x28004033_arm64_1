package ym0;

import android.util.Size;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final class i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((Size) obj2).getWidth()), Integer.valueOf(((Size) obj).getWidth()));
    }
}
