package yh;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes4.dex */
public final /* synthetic */ class q$$e implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return -((Long) ((Map.Entry) obj).getValue()).compareTo((Long) ((Map.Entry) obj2).getValue());
    }
}
